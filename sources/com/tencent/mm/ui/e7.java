package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class e7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f195429d;

    public e7(f7 f7Var) {
        this.f195429d = f7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        f7 f7Var = this.f195429d;
        f7Var.f195464e.setText("");
        f7Var.f195465f.dismiss();
    }
}
