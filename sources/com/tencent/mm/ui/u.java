package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class u implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertActivity f197696d;

    public u(AlertActivity alertActivity) {
        this.f197696d = alertActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        AlertActivity alertActivity = this.f197696d;
        DialogInterface.OnDismissListener onDismissListener = alertActivity.f184971e;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        alertActivity.finish();
    }
}
