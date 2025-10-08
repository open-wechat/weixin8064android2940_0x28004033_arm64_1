package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class i3 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ LoginByMobileSendSmsUI f69597d;

    public i3(LoginByMobileSendSmsUI loginByMobileSendSmsUI) {
        this.f69597d = loginByMobileSendSmsUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f69597d.f69057q = null;
    }
}
