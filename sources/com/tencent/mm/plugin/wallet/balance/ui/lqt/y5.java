package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;

/* loaded from: classes10.dex */
public class y5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        super(false);
        this.f168436d = walletLqtSaveFetchUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16;
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168436d;
        walletLqtSaveFetchUI.hideTenpayKB();
        if (walletLqtSaveFetchUI.T == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 28);
            i16 = 2;
        } else {
            i16 = -1;
        }
        if (walletLqtSaveFetchUI.T == 2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 3);
        }
        walletLqtSaveFetchUI.d7(null, i16);
        if (walletLqtSaveFetchUI.G) {
            walletLqtSaveFetchUI.f168030g.f167594e.b(1, 0);
        }
    }
}
