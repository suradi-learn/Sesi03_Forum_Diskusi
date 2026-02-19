package com

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen() {

    var username by rememberSaveable { mutableStateOf(value = "") }
    var password by rememberSaveable { mutableStateOf(value = "") }

    var passwordVisible by rememberSaveable { mutableStateOf(value = false) }
    var attemptedSubmit by rememberSaveable { mutableStateOf(false) }
    var showDialog by rememberSaveable { mutableStateOf(value = false) }

    val usernameError = attemptedSubmit && username.isBlank()
    val passwordError = attemptedSubmit && password.isBlank()

    val formValid = username.isNotBlank() && password.isNotBlank()

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {

        // Login Screen
        Text(
            text = "Login Screen",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(16.dp))

        // username
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text(text = "Username") },
            isError = usernameError,
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            supportingText = {
                if (usernameError) {
                    Text(
                        text = "* Username tidak boleh kosong",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        )

        Spacer(Modifier.height(12.dp))

        // Password
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            singleLine = true,
            isError = passwordError,
            visualTransformation =
                if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation() // password jadi titik/bintang
                },

            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible)
                            Icons.Default.Visibility
                        else Icons.Default.VisibilityOff,
                        contentDescription = "Toggle Password"
                    )
                }
            },
            modifier = Modifier.fillMaxWidth(),
            supportingText = {
                if (passwordError) {
                    Text(
                        text = "* Password tidak boleh kosong",
                        color = Color.Red
                    )
                }
            }
        )

        Spacer(Modifier.height(16.dp))

        // Login Button
        Button(
            onClick = {
                attemptedSubmit = true
                if (formValid) showDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Login")
        }

        Spacer(Modifier.height(18.dp))
    }

    if (showDialog)
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Login Berhasil") },
            text = { Text("Username: $username") },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("OK")
                }
            }
        )
    }


    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun LoginScreenPreview() {
        LoginScreen()
    }
