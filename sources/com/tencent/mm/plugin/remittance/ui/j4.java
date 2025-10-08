package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class j4 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.g1 f148453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148454e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.g1 g1Var) {
        super(false);
        this.f148454e = remittanceDetailUI;
        this.f148453d = g1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.remittance.model.g1 g1Var = this.f148453d;
        RemittanceDetailUI.N6(this.f148454e, g1Var.f147533w.f147724f, g1Var, 11);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28399, RemittanceDetailUI.V6(g1Var.f147533w.f147724f), 1, 0, 1);
    }
}
