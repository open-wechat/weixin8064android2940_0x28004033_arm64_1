package com.tencent.mm.plugin.wallet.balance.ui.lqt;

/* loaded from: classes10.dex */
public class m6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d7 f168256d;

    public m6(d7 d7Var) {
        this.f168256d = d7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletLqtArriveTimeLayout walletLqtArriveTimeLayout = this.f168256d.f168132a.H;
        walletLqtArriveTimeLayout.setMinimumHeight(walletLqtArriveTimeLayout.getHeight());
    }
}
