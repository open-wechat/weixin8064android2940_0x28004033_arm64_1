package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import wq4.pb0;

/* loaded from: classes6.dex */
public class r7 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pb0 f168341a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168342b;

    public r7(WalletLqtSaveFetchUI walletLqtSaveFetchUI, pb0 pb0Var) {
        this.f168342b = walletLqtSaveFetchUI;
        this.f168341a = pb0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.wallet_core.ui.r1.a0(this.f168342b.getContext(), this.f168341a.f407257f, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 7);
    }
}
