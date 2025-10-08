package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class j3 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ l3 f68498d;

    public j3(l3 l3Var) {
        this.f68498d = l3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        l3 l3Var = this.f68498d;
        Dialog dialog = l3Var.f68519d.f68341v1;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        l3Var.f68519d.f68341v1.dismiss();
    }
}
