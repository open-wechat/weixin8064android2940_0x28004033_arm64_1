package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import wq4.x30;

/* loaded from: classes10.dex */
public class m5 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x30 f168254a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168255b;

    public m5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, x30 x30Var) {
        this.f168255b = walletLqtSaveFetchUI;
        this.f168254a = x30Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 26);
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168255b;
        walletLqtSaveFetchUI.f168030g.f167594e.b(1, 0);
        x30 x30Var = this.f168254a;
        int i16 = x30Var.f413969f;
        if (i16 == 1) {
            walletLqtSaveFetchUI.d7(null, 1);
        } else if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(walletLqtSaveFetchUI.getContext(), x30Var.f413970g, true);
        } else {
            if (i16 != 3) {
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.d0(x30Var.f413971h, x30Var.f413970g, 0, 1000);
        }
    }
}
