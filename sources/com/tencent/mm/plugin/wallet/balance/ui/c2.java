package com.tencent.mm.plugin.wallet.balance.ui;

/* loaded from: classes10.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceSaveUI f167847d;

    public c2(WalletBalanceSaveUI walletBalanceSaveUI) {
        this.f167847d = walletBalanceSaveUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f167847d.showNormalStWcKb();
    }
}
