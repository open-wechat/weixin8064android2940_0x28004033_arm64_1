package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import wq4.nm4;

/* loaded from: classes10.dex */
public class u1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nm4 f143931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143932e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, nm4 nm4Var) {
        super(false);
        this.f143932e = walletOfflineCoinPurseUI;
        this.f143931d = nm4Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143932e;
        walletOfflineCoinPurseUI.D1 = true;
        WalletOfflineCoinPurseUI.W6(5);
        nm4 nm4Var = this.f143931d;
        int i16 = nm4Var.f405789s;
        if (i16 != 1) {
            if (i16 == 2) {
                com.tencent.mm.wallet_core.ui.r1.Y(walletOfflineCoinPurseUI.getContext(), nm4Var.f405790t, false);
            } else if (i16 != 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "unknown entrance type", null);
            } else {
                com.tencent.mm.wallet_core.ui.r1.e0(nm4Var.f405791u, nm4Var.f405792v, 0, 1137, new t1(this));
            }
        }
    }
}
