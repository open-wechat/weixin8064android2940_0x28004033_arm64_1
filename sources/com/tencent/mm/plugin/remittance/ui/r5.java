package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class r5 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.m0 f148617a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148618b;

    public r5(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.m0 m0Var) {
        this.f148618b = remittanceDetailUI;
        this.f148617a = m0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        com.tencent.mm.plugin.remittance.model.m0 m0Var = this.f148617a;
        g0Var.c(28399, RemittanceDetailUI.W6(m0Var), 1, 0, 1, 3);
        this.f148618b.Z6(m0Var.f147586c.f147502b, 0, "", 0, null, null);
    }
}
