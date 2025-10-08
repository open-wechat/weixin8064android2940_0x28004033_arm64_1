package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.os.Handler;

/* loaded from: classes14.dex */
public class d0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ AlertActivity f195377d;

    public d0(AlertActivity alertActivity) {
        this.f195377d = alertActivity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f195377d.f184972f;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
        new Handler().postDelayed(new c0(this), 200L);
    }
}
