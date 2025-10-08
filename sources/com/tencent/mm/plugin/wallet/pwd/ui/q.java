package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes4.dex */
public class q extends com.tencent.mm.wallet_core.ui.x {

    /* renamed from: d */
    public final /* synthetic */ WalletDigitalCertUI f169043d;

    public q(WalletDigitalCertUI walletDigitalCertUI) {
        this.f169043d = walletDigitalCertUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.x, android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        Intent intent = new Intent();
        WalletDigitalCertUI walletDigitalCertUI = this.f169043d;
        intent.setClass(walletDigitalCertUI, WalletIdCardCheckUI.class);
        walletDigitalCertUI.startActivityForResult(intent, 1);
    }
}
