package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class j7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168211d;

    public j7(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168211d = walletLqtSaveFetchUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f168211d.showNormalStWcKb();
    }
}
