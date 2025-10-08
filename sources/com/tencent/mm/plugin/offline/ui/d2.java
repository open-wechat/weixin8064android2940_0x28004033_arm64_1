package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class d2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143803d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        pd3.l.a();
        com.tencent.mm.plugin.offline.c0.da().Ba(196648, "0");
        int i16 = WalletOfflineCoinPurseUI.f143701v2;
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143803d;
        tw4.e1.J(walletOfflineCoinPurseUI, false, walletOfflineCoinPurseUI.getString(R.string.l19), "", walletOfflineCoinPurseUI.getString(R.string.l1g), walletOfflineCoinPurseUI.getString(R.string.f46319sg), new b2(walletOfflineCoinPurseUI), new c2(walletOfflineCoinPurseUI));
    }
}
