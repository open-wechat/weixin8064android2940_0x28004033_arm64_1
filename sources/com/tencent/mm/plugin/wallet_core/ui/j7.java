package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes7.dex */
public class j7 implements z95.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v7 f170328a;

    public j7(v7 v7Var) {
        this.f170328a = v7Var;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        if (z16) {
            this.f170328a.e();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 0, 0, 0, 0, 0, 0);
        }
    }
}
