package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes10.dex */
public class v2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143938d;

    public v2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143938d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143938d;
        if (!walletOfflineCoinPurseUI.f143738s1) {
            walletOfflineCoinPurseUI.i7(0, false);
            walletOfflineCoinPurseUI.Q6(true);
        }
        e4 e4Var = walletOfflineCoinPurseUI.f143736r2;
        long j16 = walletOfflineCoinPurseUI.f143733q2;
        e4Var.c(j16, j16);
        return false;
    }
}
