package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q7 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ s7 f196383d;

    public q7(s7 s7Var) {
        this.f196383d = s7Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        s7 s7Var = this.f196383d;
        if (s7Var.f196586c.isFinishing()) {
            return;
        }
        s7Var.f196586c.finish();
    }
}
