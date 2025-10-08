package com.tencent.mm.plugin.offline.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class f2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143815d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143815d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "do get token, %s", Integer.valueOf(com.tencent.mm.plugin.offline.c0.da().ya().d(true)));
        int iD = com.tencent.mm.plugin.offline.c0.da().ya().d(true);
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143815d;
        if (iD > 0) {
            int i16 = WalletOfflineCoinPurseUI.f143701v2;
            walletOfflineCoinPurseUI.V6(true, true);
        } else {
            walletOfflineCoinPurseUI.doSceneForceProgress(new nd3.l("" + ((int) (System.currentTimeMillis() / 1000)), 10, 10));
        }
    }
}
