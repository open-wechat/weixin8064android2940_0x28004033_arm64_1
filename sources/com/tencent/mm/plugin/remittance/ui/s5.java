package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class s5 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148638a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.m0 f148639b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148640c;

    public s5(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, com.tencent.mm.plugin.remittance.model.m0 m0Var) {
        this.f148640c = remittanceDetailUI;
        this.f148638a = o3Var;
        this.f148639b = m0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f148638a.z();
        com.tencent.mm.plugin.remittance.model.m0 m0Var = this.f148639b;
        com.tencent.mm.plugin.remittance.model.v0 v0Var = m0Var.f147587d.f147502b;
        RemittanceDetailUI remittanceDetailUI = this.f148640c;
        int i16 = RemittanceDetailUI.f148028j2;
        remittanceDetailUI.Z6(v0Var, 0, "", 0, null, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28399, RemittanceDetailUI.W6(m0Var), 1, 0, 1, 1);
    }
}
