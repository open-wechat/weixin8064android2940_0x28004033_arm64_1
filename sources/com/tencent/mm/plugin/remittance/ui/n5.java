package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class n5 implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f148530a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148531b;

    public n5(RemittanceDetailUI remittanceDetailUI, f3 f3Var) {
        this.f148531b = remittanceDetailUI;
        this.f148530a = f3Var;
    }

    public void a(int i16, com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        this.f148531b.N1 = z0Var.f147750a;
        f3 f3Var = this.f148530a;
        f3Var.notifyItemRangeChanged(0, f3Var.getItemCount(), Boolean.TRUE);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27731, 2, Integer.valueOf(z0Var.f147750a));
    }
}
