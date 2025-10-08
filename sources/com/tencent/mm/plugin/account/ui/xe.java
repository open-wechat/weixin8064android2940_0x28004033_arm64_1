package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class xe implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69955d;

    public xe(RegByMobileSendSmsUI regByMobileSendSmsUI) {
        this.f69955d = regByMobileSendSmsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = RegByMobileSendSmsUI.A;
        RegByMobileSendSmsUI regByMobileSendSmsUI = this.f69955d;
        regByMobileSendSmsUI.N6();
        regByMobileSendSmsUI.finish();
    }
}
