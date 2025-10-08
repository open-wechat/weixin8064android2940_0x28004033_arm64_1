package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import wq4.pb0;

/* loaded from: classes6.dex */
public class q7 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pb0 f168325a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f168326b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168327c;

    public q7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, pb0 pb0Var, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f168327c = walletLqtSaveFetchUI;
        this.f168325a = pb0Var;
        this.f168326b = o3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.wallet_core.ui.r1.Z(this.f168327c.getContext(), this.f168325a.f407257f, true, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 7);
        this.f168326b.z();
    }
}
