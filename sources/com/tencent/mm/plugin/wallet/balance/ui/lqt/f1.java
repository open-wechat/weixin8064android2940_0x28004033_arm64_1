package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.gy4;

/* loaded from: classes10.dex */
public class f1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gy4 f168150a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168151b;

    public f1(WalletLqtDetailUI walletLqtDetailUI, gy4 gy4Var) {
        this.f168151b = walletLqtDetailUI;
        this.f168150a = gy4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        WalletLqtDetailUI walletLqtDetailUI = this.f168151b;
        walletLqtDetailUI.I1 = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 5);
        WalletLqtDetailUI.N6(walletLqtDetailUI, walletLqtDetailUI.G1, this.f168150a.f400381i);
    }
}
