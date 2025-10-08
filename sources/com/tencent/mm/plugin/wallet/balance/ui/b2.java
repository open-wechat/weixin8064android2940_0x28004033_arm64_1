package com.tencent.mm.plugin.wallet.balance.ui;

/* loaded from: classes10.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f167840d;

    public b2(WalletBalanceSaveUI walletBalanceSaveUI) {
        this.f167840d = walletBalanceSaveUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletBalanceSaveUI walletBalanceSaveUI = this.f167840d;
        if (walletBalanceSaveUI.f167819x == 2 && walletBalanceSaveUI.isHandleAutoShowNormalStWcKb()) {
            walletBalanceSaveUI.showNormalStWcKb();
        }
    }
}
