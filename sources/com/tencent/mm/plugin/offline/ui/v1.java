package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class v1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143937d;

    public v1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143937d = walletOfflineCoinPurseUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143937d;
        g4Var.f(0, walletOfflineCoinPurseUI.getString(R.string.f49367l23));
        g4Var.d(1, walletOfflineCoinPurseUI.getResources().getColor(R.color.f35373ac), walletOfflineCoinPurseUI.getString(R.string.l1h));
    }
}
