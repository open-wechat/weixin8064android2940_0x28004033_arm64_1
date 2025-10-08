package com.tencent.mm.plugin.wallet.pwd.ui;

import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletDigitalCertUI f169084d;

    public w(WalletDigitalCertUI walletDigitalCertUI) {
        this.f169084d = walletDigitalCertUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletDigitalCertUI walletDigitalCertUI = this.f169084d;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) walletDigitalCertUI.f168846o.getLayoutParams();
        layoutParams.topMargin = walletDigitalCertUI.f168848q.getLineHeight() / 2;
        walletDigitalCertUI.f168846o.setLayoutParams(layoutParams);
    }
}
