package com.tencent.mm.plugin.offline.ui;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes10.dex */
public class p1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143893d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143893d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143893d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "click change_bankcard_layout() card\uff1a%s", walletOfflineCoinPurseUI.f143740t);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14515, 1);
        walletOfflineCoinPurseUI.Z1 = true;
        walletOfflineCoinPurseUI.a7(false);
    }
}
