package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import wq4.gy4;

/* loaded from: classes10.dex */
public class c7 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gy4 f168104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.g0 f168105f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.g0 f168106g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168107h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, gy4 gy4Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var2) {
        super(false);
        this.f168107h = walletLqtSaveFetchUI;
        this.f168103d = o3Var;
        this.f168104e = gy4Var;
        this.f168105f = g0Var;
        this.f168106g = g0Var2;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f168103d.z();
        if (this.f168104e.f400378f == 2) {
            int i16 = WalletLqtSaveFetchUI.L1;
            WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168107h;
            com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var = this.f168105f;
            com.tencent.mm.ui.widget.dialog.o3 o3VarF7 = walletLqtSaveFetchUI.f7(null, g0Var, this.f168106g);
            walletLqtSaveFetchUI.S6(o3VarF7, g0Var);
            o3VarF7.A();
        }
    }
}
