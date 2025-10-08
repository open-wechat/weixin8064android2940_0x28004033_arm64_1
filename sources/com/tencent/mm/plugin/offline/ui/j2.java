package com.tencent.mm.plugin.offline.ui;

/* loaded from: classes10.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143843d;

    public j2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143843d = walletOfflineCoinPurseUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        int i16 = WalletOfflineCoinPurseUI.f143701v2;
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143843d;
        walletOfflineCoinPurseUI.getClass();
        if (com.tencent.mm.wallet_core.b.a().b()) {
            walletOfflineCoinPurseUI.f143745u2.alive();
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            pd3.l.x(walletOfflineCoinPurseUI, 20000, -1, walletOfflineCoinPurseUI.getInput());
        } else {
            pd3.l.w(walletOfflineCoinPurseUI.J1.f143781a, 20000, -1);
        }
        walletOfflineCoinPurseUI.f143727p = true;
    }
}
