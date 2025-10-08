package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class x5 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94177d;

    public x5(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94177d = exdeviceRankInfoUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94177d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = exdeviceRankInfoUI.f93800s;
        if (r3Var != null) {
            r3Var.dismiss();
            exdeviceRankInfoUI.f93800s = null;
        }
        exdeviceRankInfoUI.finish();
    }
}
