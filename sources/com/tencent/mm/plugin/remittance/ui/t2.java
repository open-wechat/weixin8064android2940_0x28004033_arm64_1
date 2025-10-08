package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public final class t2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ f3 f148648d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148649e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(f3 f3Var, com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        super(false);
        this.f148648d = f3Var;
        this.f148649e = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        f3 f3Var = this.f148648d;
        com.tencent.mm.plugin.remittance.model.z0 z0Var = this.f148649e;
        f3Var.x(z0Var, true);
        f3Var.H(z0Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "onclick selectType" + f3Var.f148399i, null);
        h2 h2Var = f3Var.f148396f;
        if (h2Var != null) {
            ((n5) h2Var).a(f3Var.f148399i, z0Var);
        }
    }
}
