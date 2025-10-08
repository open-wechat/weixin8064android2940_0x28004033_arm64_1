package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;

/* loaded from: classes10.dex */
public class j5 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f168208a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168209b;

    public j5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, int i16) {
        this.f168209b = walletLqtSaveFetchUI;
        this.f168208a = i16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168209b;
        walletLqtSaveFetchUI.f168032i.setText(com.tencent.mm.wallet_core.ui.r1.o(walletLqtSaveFetchUI.T6(this.f168208a + "", "100", 2)));
        walletLqtSaveFetchUI.f168032i.getContentEt().requestFocus();
        walletLqtSaveFetchUI.showWcKb();
    }
}
