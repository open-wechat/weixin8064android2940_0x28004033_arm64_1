package com.tencent.mm.plugin.wallet.bind.ui;

/* loaded from: classes10.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletBindUI f168632d;

    public z(WalletBindUI walletBindUI) {
        this.f168632d = walletBindUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletBindUI walletBindUI = this.f168632d;
        if (walletBindUI.f168563p) {
            return;
        }
        walletBindUI.M6();
        if (walletBindUI.f168563p) {
            return;
        }
        walletBindUI.f168563p = true;
    }
}
