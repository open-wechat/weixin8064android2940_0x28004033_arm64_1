package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class w5 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148692a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.m0 f148693b;

    /* renamed from: c */
    public final /* synthetic */ RemittanceDetailUI f148694c;

    public w5(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, com.tencent.mm.plugin.remittance.model.m0 m0Var) {
        this.f148694c = remittanceDetailUI;
        this.f148692a = o3Var;
        this.f148693b = m0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f148692a.z();
        t5 t5Var = new t5(this);
        v5 v5Var = new v5(this);
        RemittanceDetailUI remittanceDetailUI = this.f148694c;
        com.tencent.mm.plugin.remittance.model.m0 m0Var = this.f148693b;
        com.tencent.mm.plugin.remittance.model.v0 v0Var = m0Var.f147588e.f147502b;
        int i16 = RemittanceDetailUI.f148028j2;
        remittanceDetailUI.Z6(v0Var, 0, "", 0, t5Var, v5Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28399, RemittanceDetailUI.W6(m0Var), 1, 0, 1, 2);
    }
}
