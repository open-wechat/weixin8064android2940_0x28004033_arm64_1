package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class o implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f170511d;

    public o(l lVar) {
        this.f170511d = lVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        l lVar = this.f170511d;
        Dialog dialog = lVar.f170356i;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        lVar.f170356i.dismiss();
    }
}
