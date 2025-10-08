package com.tencent.mm.plugin.offline.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class h2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143830d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143830d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        pd3.l.a();
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143830d;
        pd3.l.b(walletOfflineCoinPurseUI, walletOfflineCoinPurseUI.f143715i);
        walletOfflineCoinPurseUI.getWindow().getDecorView().postDelayed(new g2(this), 300L);
    }
}
