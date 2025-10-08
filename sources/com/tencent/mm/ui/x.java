package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class x implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertActivity f199129d;

    public x(AlertActivity alertActivity) {
        this.f199129d = alertActivity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        AlertActivity alertActivity = this.f199129d;
        DialogInterface.OnCancelListener onCancelListener = alertActivity.f184972f;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
        alertActivity.finish();
    }
}
