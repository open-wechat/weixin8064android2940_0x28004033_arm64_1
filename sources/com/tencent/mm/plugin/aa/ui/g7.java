package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g7 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i7 f68474d;

    public g7(i7 i7Var) {
        this.f68474d = i7Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        i7 i7Var = this.f68474d;
        Dialog dialog = i7Var.f68494d.f68503c.f68358o;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        i7Var.f68494d.f68503c.f68358o.dismiss();
    }
}
