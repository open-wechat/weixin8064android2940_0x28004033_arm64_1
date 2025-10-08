package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class k4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79145a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f79146b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h3 f79147c;

    public k4(h3 h3Var, String str, String str2) {
        this.f79147c = h3Var;
        this.f79145a = str;
        this.f79146b = str2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        final e65.b bVarC = e65.u.c();
        rd5.u0 u0Var = rd5.t0.f344539d;
        final String str = this.f79145a;
        final String str2 = this.f79146b;
        ((rd5.t0) u0Var).a(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k4$$a
            @Override // java.lang.Runnable
            public final void run() {
                k4 k4Var = this.f79148d;
                k4Var.getClass();
                com.tencent.mm.plugin.appbrand.service.o5 o5Var = new com.tencent.mm.plugin.appbrand.service.o5(str, str2);
                if (!com.tencent.mm.plugin.appbrand.service.c6.f83485a) {
                    o5Var.c0(k4Var.f79147c.f73817b.l2(false));
                    o5Var.K0(com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadBeforeRuntimeInit);
                }
                bVarC.c(o5Var);
            }
        });
        return null;
    }
}
