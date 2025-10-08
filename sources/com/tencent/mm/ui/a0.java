package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class a0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertActivity f185521d;

    public a0(AlertActivity alertActivity) {
        this.f185521d = alertActivity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kk.c("MicroMsg.AlertActivity", "mTipsBuilder onDismiss", new Object[0]);
        AlertActivity alertActivity = this.f185521d;
        DialogInterface.OnDismissListener onDismissListener = alertActivity.f184971e;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        alertActivity.finish();
    }
}
