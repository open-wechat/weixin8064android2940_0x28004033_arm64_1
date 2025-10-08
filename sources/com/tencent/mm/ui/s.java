package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.os.Handler;

/* loaded from: classes14.dex */
public class s implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ AlertActivity f196562d;

    public s(AlertActivity alertActivity) {
        this.f196562d = alertActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = this.f196562d.f184971e;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        new Handler().postDelayed(new r(this), 200L);
    }
}
