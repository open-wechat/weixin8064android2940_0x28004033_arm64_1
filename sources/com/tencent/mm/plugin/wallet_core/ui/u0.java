package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes7.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBankCardSelectUI f170597d;

    public u0(WalletBankCardSelectUI walletBankCardSelectUI) {
        this.f170597d = walletBankCardSelectUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletBankCardSelectUI walletBankCardSelectUI = this.f170597d;
        walletBankCardSelectUI.mBankCardSelectSortView.e(walletBankCardSelectUI.origBankcardList);
    }
}
