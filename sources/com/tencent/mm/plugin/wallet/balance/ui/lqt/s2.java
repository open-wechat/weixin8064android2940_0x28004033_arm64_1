package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168346d;

    public s2(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168346d = walletLqtPlanAddUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168346d;
        walletLqtPlanAddUI.f167959f.scrollTo(0, walletLqtPlanAddUI.f167964n.getTop());
    }
}
