package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.gy4;

/* loaded from: classes10.dex */
public class x6 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168421a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gy4 f168422b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.g0 f168423c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f168424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168425e;

    public x6(WalletLqtSaveFetchUI walletLqtSaveFetchUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, gy4 gy4Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var, long j16) {
        this.f168425e = walletLqtSaveFetchUI;
        this.f168421a = o3Var;
        this.f168422b = gy4Var;
        this.f168423c = g0Var;
        this.f168424d = j16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168425e;
        walletLqtSaveFetchUI.f168043r1 = false;
        gy4 gy4Var = this.f168422b;
        WalletLqtSaveFetchUI.N6(walletLqtSaveFetchUI, this.f168421a, gy4Var.f400380h);
        if (this.f168423c.f167610b == 100) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 31, Long.valueOf(this.f168424d));
        }
        WalletLqtSaveFetchUI.O6(walletLqtSaveFetchUI, gy4Var, 1, gy4Var.f400380h);
    }
}
