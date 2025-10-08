package com.tencent.mm.plugin.offline.ui;

import android.content.Context;
import android.view.View;

/* loaded from: classes10.dex */
public class n1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143880d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(false);
        this.f143880d = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = WalletOfflineCoinPurseUI.f143701v2;
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143880d;
        walletOfflineCoinPurseUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) walletOfflineCoinPurseUI.getContext(), 1, false);
        i1Var.f198461i = new v1(walletOfflineCoinPurseUI);
        i1Var.f198469q = new w1(walletOfflineCoinPurseUI);
        i1Var.u();
    }
}
