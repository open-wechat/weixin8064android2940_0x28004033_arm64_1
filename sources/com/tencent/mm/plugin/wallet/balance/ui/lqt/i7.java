package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class i7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168193d;

    public i7(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168193d = walletLqtSaveFetchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168193d;
        if (walletLqtSaveFetchUI.H1 == 2 && walletLqtSaveFetchUI.isHandleAutoShowNormalStWcKb()) {
            walletLqtSaveFetchUI.showNormalStWcKb();
        }
    }
}
