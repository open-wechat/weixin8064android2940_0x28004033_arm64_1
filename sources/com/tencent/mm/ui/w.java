package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class w implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertActivity f197793d;

    public w(AlertActivity alertActivity) {
        this.f197793d = alertActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        kk.c("MicroMsg.AlertActivity", "mTipsBuilder onDismiss", new Object[0]);
        AlertActivity alertActivity = this.f197793d;
        DialogInterface.OnDismissListener onDismissListener = alertActivity.f184971e;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        alertActivity.finish();
    }
}
