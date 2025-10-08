package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class b6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68393d;

    public b6(PaylistAAUI paylistAAUI) {
        this.f68393d = paylistAAUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        PaylistAAUI paylistAAUI = this.f68393d;
        Dialog dialog = paylistAAUI.f68358o;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        paylistAAUI.f68358o.dismiss();
    }
}
