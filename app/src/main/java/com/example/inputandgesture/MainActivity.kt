package com.example.inputandgesture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import com.example.inputandgesture.ui.theme.InputAndGestureTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InputAndGestureTheme {
                Surface(Modifier.fillMaxSize()){
                    InputDemo()
                }
            }
        }


    }
}


@Composable
fun InputDemo(onSubmit : (String, String) -> Unit = {_, _ ->} ) {
    var name by remember {mutableStateOf("")}
    var email by remember {mutableStateOf("")}
    var nameError by remember {mutableStateOf<String?>(null)}
    var emailError by remember { mutableStateOf<String?>(null)}

    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    fun validate() : Boolean{
        nameError = if (name.isBlank()) "Name is required" else null
        emailError = if (email.contains("@")) "Enter a valid email" else null
        return nameError == null && emailError == null
    }
    Column {
        OutlinedTextField(
            value = name,
            onValueChange = {name = it; if (nameError != null) validate()}
        )
        OutlinedTextField(
            value = email,
            onValueChange = {email = it; if (emailError != null) validate()}
        )
        Row {
            OutlinedButton(
                onClick = {name = ""; email = ""; nameError = null; emailError = null}
            ) {
                Text("Clear")
            }
            Button(onClick =  {
                if (validate()) onSubmit(name.trim(), email.trim())
            }) {
                Text("Submit")
            }
        }
    }
}




@Preview(showBackground = true)
@Composable
fun InputDemoPreview() {
    InputAndGestureTheme {
        InputDemo()
    }
}