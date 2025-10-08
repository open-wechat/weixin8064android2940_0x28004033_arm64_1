package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import wq4.fo;
import wq4.gy4;

/* loaded from: classes10.dex */
public class w6 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gy4 f168408a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168409b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168410c;

    public w6(WalletLqtSaveFetchUI walletLqtSaveFetchUI, gy4 gy4Var, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f168410c = walletLqtSaveFetchUI;
        this.f168408a = gy4Var;
        this.f168409b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168410c;
        walletLqtSaveFetchUI.f168043r1 = false;
        gy4 gy4Var = this.f168408a;
        fo foVar = gy4Var.f400380h;
        if (foVar == null) {
            foVar = gy4Var.f400381i;
        }
        WalletLqtSaveFetchUI.N6(walletLqtSaveFetchUI, this.f168409b, foVar);
        WalletLqtSaveFetchUI.O6(walletLqtSaveFetchUI, gy4Var, 1, foVar);
    }
}
