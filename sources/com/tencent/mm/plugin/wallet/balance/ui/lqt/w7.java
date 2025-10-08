package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;

/* loaded from: classes10.dex */
public class w7 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168411a;

    public w7(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168411a = walletLqtSaveFetchUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 33, 0);
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168411a;
        walletLqtSaveFetchUI.f168032i.setText(com.tencent.mm.wallet_core.ui.r1.o(walletLqtSaveFetchUI.S.H2));
        walletLqtSaveFetchUI.f168032i.getContentEt().requestFocus();
        walletLqtSaveFetchUI.showNormalStWcKb();
    }
}
