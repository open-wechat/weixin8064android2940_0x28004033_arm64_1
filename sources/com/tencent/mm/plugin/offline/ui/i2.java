package com.tencent.mm.plugin.offline.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class i2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143836d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "do click fqf text link", null);
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143836d;
        walletOfflineCoinPurseUI.T1 = true;
        walletOfflineCoinPurseUI.R1 = 1;
        walletOfflineCoinPurseUI.S1 = "weixin://wcpay/fqf/opentinyapp";
    }
}
