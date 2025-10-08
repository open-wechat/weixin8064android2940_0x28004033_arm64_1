package com.tencent.mm.plugin.offline.ui;

import android.content.res.Resources;

/* loaded from: classes10.dex */
public class k2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143853d;

    public k2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143853d = walletOfflineCoinPurseUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = WalletOfflineCoinPurseUI.f143701v2;
        this.f143853d.a7(false);
    }
}
