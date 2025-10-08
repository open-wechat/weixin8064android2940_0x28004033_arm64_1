package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class l8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final DialogInterface.OnCancelListener f170378d;

    public l8(DialogInterface.OnCancelListener onCancelListener, x7 x7Var) {
        this.f170378d = null;
        this.f170378d = onCancelListener;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.t(false);
        DialogInterface.OnCancelListener onCancelListener = this.f170378d;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
