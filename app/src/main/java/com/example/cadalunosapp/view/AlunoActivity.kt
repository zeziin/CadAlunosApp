package com.example.cadalunosapp.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cadalunosapp.R
import com.example.cadalunosapp.model.Aluno
import com.google.android.material.floatingactionbutton.FloatingActionButton

class AlunoActivity : AppCompatActivity(R.layout.activity_aluno) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txvNomeAluno = findViewById<TextView>(R.id.txv_nome)
        val txvRaAluno = findViewById<TextView>(R.id.txv_ra)
        val btnGeraCodigo = findViewById<Button>(R.id.btn_gera_codigo)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_voltar)

        txvNomeAluno.text = intent.getStringExtra("nomeAluno")

        btnGeraCodigo.setOnClickListener {
             = gerarCodigoNumerico(6)
            alertaSucesso()
        }

        fabVolta.setOnClickListener {
            finish()
        }
    }

    fun alertaSucesso(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Sucesso")
        builder.setMessage("Aluno Cadastrado")
        val alert = builder.create()
        alert.show()
    }

    fun gerarCodigoNumerico(tamanho: Int): String {
        return List(tamanho) { ('0'..'9').random() }.joinToString("")
    }
}