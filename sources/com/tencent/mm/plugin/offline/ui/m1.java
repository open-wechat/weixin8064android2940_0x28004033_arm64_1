package com.tencent.mm.plugin.offline.ui;

import android.view.ViewGroup;

/* loaded from: classes10.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143867d;

    public m1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143867d = walletOfflineCoinPurseUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143867d;
        ViewGroup.LayoutParams layoutParams = walletOfflineCoinPurseUI.C.getLayoutParams();
        if (layoutParams != null) {
            walletOfflineCoinPurseUI.C.setMinimumHeight(layoutParams.height);
        }
    }
}
