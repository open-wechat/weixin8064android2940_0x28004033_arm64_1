package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;

/* loaded from: classes8.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f83119d;

    public i0(j0 j0Var) {
        this.f83119d = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f83119d;
        k6 k6VarT1 = j0Var.f83122a.T1();
        if (k6VarT1 != null) {
            f1 f1Var = k6VarT1.F2;
            b1 b1Var = f1Var == null ? null : f1Var.f83107d;
            if (b1Var != null) {
                h7 page = j0Var.f83122a;
                kotlin.jvm.internal.o.g(page, "page");
                if (!b1Var.f83068b || b1Var.c(page)) {
                    return;
                }
                b1Var.b(page, h0.f83116f, b1Var.f83072f);
            }
        }
    }
}
