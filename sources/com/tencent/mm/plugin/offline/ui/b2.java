package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class b2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143793d;

    public b2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143793d = walletOfflineCoinPurseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        boolean z16;
        dialogInterface.dismiss();
        int i17 = WalletOfflineCoinPurseUI.f143701v2;
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143793d;
        walletOfflineCoinPurseUI.getClass();
        if (com.tencent.mm.wallet_core.b.a().b()) {
            walletOfflineCoinPurseUI.f143745u2.alive();
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            pd3.l.x(walletOfflineCoinPurseUI, 0, walletOfflineCoinPurseUI.f143715i, walletOfflineCoinPurseUI.getInput());
        } else {
            pd3.l.w(walletOfflineCoinPurseUI, 0, walletOfflineCoinPurseUI.f143715i);
        }
        walletOfflineCoinPurseUI.f143727p = true;
    }
}
