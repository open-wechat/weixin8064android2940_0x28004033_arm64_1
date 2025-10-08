package com.tencent.mm.plugin.wallet.balance.ui;

/* loaded from: classes10.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167858d;

    public f(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f167858d = walletBalanceFetchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f167858d.showNormalStWcKb();
    }
}
