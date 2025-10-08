package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public final class v2 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a */
    public final /* synthetic */ f3 f148676a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148677b;

    public v2(f3 f3Var, com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        this.f148676a = f3Var;
        this.f148677b = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) {
        i2 i2Var = this.f148676a.f148397g;
        if (i2Var != null) {
            com.tencent.mm.plugin.remittance.model.z0 z0Var = this.f148677b;
            com.tencent.mm.plugin.remittance.model.v0 v0Var = z0Var.f147758i.f147502b;
            RemittanceDetailUI remittanceDetailUI = ((o5) i2Var).f148548a;
            int i16 = RemittanceDetailUI.f148028j2;
            remittanceDetailUI.Z6(v0Var, 0, "", 0, null, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27731, 3, Integer.valueOf(z0Var.f147750a));
        }
    }
}
