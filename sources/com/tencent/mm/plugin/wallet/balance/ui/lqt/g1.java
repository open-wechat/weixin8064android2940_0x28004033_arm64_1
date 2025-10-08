package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.gy4;

/* loaded from: classes10.dex */
public class g1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gy4 f168160a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168161b;

    public g1(WalletLqtDetailUI walletLqtDetailUI, gy4 gy4Var) {
        this.f168161b = walletLqtDetailUI;
        this.f168160a = gy4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        WalletLqtDetailUI walletLqtDetailUI = this.f168161b;
        walletLqtDetailUI.I1 = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 4);
        WalletLqtDetailUI.N6(walletLqtDetailUI, walletLqtDetailUI.G1, this.f168160a.f400380h);
    }
}
