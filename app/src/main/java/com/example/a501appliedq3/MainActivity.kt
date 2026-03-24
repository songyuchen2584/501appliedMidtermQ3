package com.example.a501appliedq3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a501appliedq3.ui.theme._501appliedQ3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                StudentListScreen()
            }
        }
    }
}

val students = listOf(
    "Alice", "Bob", "Charlie", "Dana", "Eric",
    "Fatima", "Grace", "Hiro", "Isabel", "Jack",
    "Karen", "Luis", "Maya", "Nate", "Olivia",
    "Priya", "Quinn", "Ravi", "Sara", "Tom"
)

@Composable
fun StudentListScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(students) { student ->
            Card(
                modifier = Modifier
                    .padding(8.dp)
            ) {
                Text(
                    text = student,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}