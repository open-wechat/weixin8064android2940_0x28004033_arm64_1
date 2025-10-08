package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class r1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143906d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Throwable {
        WalletOfflineCoinPurseUI.W6(2);
        String str = (view.getTag() == null || !(view.getTag() instanceof String)) ? "" : (String) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "mOfflineGuideButtonTv click! bindSerial:%s", str);
        if (x8.K0(str)) {
            return;
        }
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143906d;
        walletOfflineCoinPurseUI.f143755y1 = false;
        walletOfflineCoinPurseUI.f143703a2 = true;
        walletOfflineCoinPurseUI.S6(((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().e(str), false, null);
    }
}
