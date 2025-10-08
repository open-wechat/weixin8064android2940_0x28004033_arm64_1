package com.tencent.mm.plugin.wallet.balance.ui;

/* loaded from: classes10.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167887d;

    public l0(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f167887d = walletBalanceFetchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletBalanceFetchUI walletBalanceFetchUI = this.f167887d;
        if (walletBalanceFetchUI.S == 2 && walletBalanceFetchUI.isHandleAutoShowNormalStWcKb()) {
            walletBalanceFetchUI.showNormalStWcKb();
        }
    }
}
