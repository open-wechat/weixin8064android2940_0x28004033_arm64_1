package com.tencent.mm.wallet_core.model;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g1 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ h1 f200545d;

    public g1(h1 h1Var) {
        this.f200545d = h1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        h1 h1Var = this.f200545d;
        Dialog dialog = h1Var.f200550p;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        h1Var.f200550p.dismiss();
    }
}
