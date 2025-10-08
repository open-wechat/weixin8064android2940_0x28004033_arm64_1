package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;
import android.widget.EditText;

/* loaded from: classes10.dex */
public class u implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f148657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f148658e;

    public u(a0 a0Var, EditText editText) {
        this.f148658e = a0Var;
        this.f148657d = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        EditText editText = this.f148657d;
        if (editText.length() > 0) {
            a0 a0Var = this.f148658e;
            if (a0Var.f148305b != null) {
                dialogInterface.dismiss();
                a0Var.f148305b.onINputName(editText.getText().toString());
            }
        }
    }
}
