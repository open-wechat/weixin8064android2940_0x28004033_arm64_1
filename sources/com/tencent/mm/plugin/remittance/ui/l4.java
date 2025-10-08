package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class l4 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.g1 f148496a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.e1 f148497b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.p1 f148498c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148499d;

    public l4(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.g1 g1Var, com.tencent.mm.plugin.remittance.model.e1 e1Var, com.tencent.mm.plugin.remittance.model.p1 p1Var) {
        this.f148499d = remittanceDetailUI;
        this.f148496a = g1Var;
        this.f148497b = e1Var;
        this.f148498c = p1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.plugin.remittance.model.e1 e1Var = this.f148497b;
        RemittanceDetailUI remittanceDetailUI = this.f148499d;
        com.tencent.mm.plugin.remittance.model.g1 g1Var = this.f148496a;
        if (g1Var != null) {
            RemittanceDetailUI.N6(remittanceDetailUI, e1Var.f147502b, g1Var, 12);
            return;
        }
        com.tencent.mm.plugin.remittance.model.v0 v0Var = e1Var.f147502b;
        int i16 = RemittanceDetailUI.f148028j2;
        remittanceDetailUI.getClass();
        remittanceDetailUI.Z6(v0Var, this.f148498c.f147645r.f411990f, remittanceDetailUI.f148066x0, 12, null, null);
    }
}
