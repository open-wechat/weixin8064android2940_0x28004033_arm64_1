package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;
import android.widget.EditText;

/* loaded from: classes10.dex */
public class y implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f148712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f148713e;

    public y(a0 a0Var, EditText editText) {
        this.f148713e = a0Var;
        this.f148712d = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        EditText editText = this.f148712d;
        if (editText.length() > 0) {
            a0 a0Var = this.f148713e;
            if (a0Var.f148305b != null) {
                dialogInterface.dismiss();
                a0Var.f148305b.onINputName(editText.getText().toString());
            }
        }
    }
}
