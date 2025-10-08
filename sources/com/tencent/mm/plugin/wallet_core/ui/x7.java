package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class x7 implements z95.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n8 f170763a;

    public x7(n8 n8Var) {
        this.f170763a = n8Var;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        if (z16) {
            this.f170763a.e();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 0, 0, 0, 0, 0, 0);
        }
    }
}
