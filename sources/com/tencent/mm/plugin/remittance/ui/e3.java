package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public final class e3 implements com.tencent.mm.wallet_core.ui.o1 {

    /* renamed from: a */
    public final /* synthetic */ f3 f148378a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148379b;

    public e3(f3 f3Var, com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        this.f148378a = f3Var;
        this.f148379b = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.o1
    public final void a() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(this.f148378a.f148399i);
        com.tencent.mm.plugin.remittance.model.z0 z0Var = this.f148379b;
        g0Var.c(27731, 4, numValueOf, Integer.valueOf(z0Var.f147750a), Integer.valueOf(z0Var.f147756g));
    }
}
