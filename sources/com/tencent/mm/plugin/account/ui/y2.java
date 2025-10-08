package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class y2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginByMobileSendSmsUI f69966d;

    public y2(LoginByMobileSendSmsUI loginByMobileSendSmsUI) {
        this.f69966d = loginByMobileSendSmsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = LoginByMobileSendSmsUI.E;
        LoginByMobileSendSmsUI loginByMobileSendSmsUI = this.f69966d;
        loginByMobileSendSmsUI.L6();
        loginByMobileSendSmsUI.finish();
    }
}
