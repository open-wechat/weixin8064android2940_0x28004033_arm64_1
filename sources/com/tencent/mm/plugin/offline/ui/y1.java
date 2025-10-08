package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class y1 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143958d;

    public y1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143958d = walletOfflineCoinPurseUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143958d;
        if (walletOfflineCoinPurseUI.f143749w1) {
            walletOfflineCoinPurseUI.f143738s1 = false;
            walletOfflineCoinPurseUI.f143749w1 = false;
            walletOfflineCoinPurseUI.i7(0, false);
            walletOfflineCoinPurseUI.Q6(true);
        }
    }
}
