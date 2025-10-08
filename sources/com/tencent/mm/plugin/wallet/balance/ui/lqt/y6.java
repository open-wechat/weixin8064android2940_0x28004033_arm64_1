package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.fo;
import wq4.gy4;

/* loaded from: classes10.dex */
public class y6 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168437a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gy4 f168438b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.g0 f168439c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f168440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168441e;

    public y6(WalletLqtSaveFetchUI walletLqtSaveFetchUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, gy4 gy4Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var, long j16) {
        this.f168441e = walletLqtSaveFetchUI;
        this.f168437a = o3Var;
        this.f168438b = gy4Var;
        this.f168439c = g0Var;
        this.f168440d = j16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168441e;
        walletLqtSaveFetchUI.f168043r1 = false;
        gy4 gy4Var = this.f168438b;
        fo foVar = gy4Var.f400381i;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f168437a;
        WalletLqtSaveFetchUI.N6(walletLqtSaveFetchUI, o3Var, foVar);
        if (this.f168439c.f167610b == 100) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 32, Long.valueOf(this.f168440d));
            walletLqtSaveFetchUI.f168039p1 = true;
            walletLqtSaveFetchUI.W = true;
            o3Var.z();
        }
        WalletLqtSaveFetchUI.O6(walletLqtSaveFetchUI, gy4Var, 2, gy4Var.f400381i);
    }
}
