package com.tencent.mm.plugin.wallet.pwd.ui;

import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletDigitalCertUI f169075d;

    public v(WalletDigitalCertUI walletDigitalCertUI) {
        this.f169075d = walletDigitalCertUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletDigitalCertUI walletDigitalCertUI = this.f169075d;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) walletDigitalCertUI.f168845n.getLayoutParams();
        layoutParams.topMargin = walletDigitalCertUI.f168847p.getLineHeight() / 2;
        walletDigitalCertUI.f168845n.setLayoutParams(layoutParams);
    }
}
