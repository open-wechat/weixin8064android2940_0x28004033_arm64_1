package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.gy4;

/* loaded from: classes10.dex */
public class d1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gy4 f168113a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168114b;

    public d1(WalletLqtDetailUI walletLqtDetailUI, gy4 gy4Var) {
        this.f168114b = walletLqtDetailUI;
        this.f168113a = gy4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        WalletLqtDetailUI walletLqtDetailUI = this.f168114b;
        walletLqtDetailUI.I1 = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16807, 4);
        WalletLqtDetailUI.N6(walletLqtDetailUI, walletLqtDetailUI.G1, this.f168113a.f400380h);
    }
}
