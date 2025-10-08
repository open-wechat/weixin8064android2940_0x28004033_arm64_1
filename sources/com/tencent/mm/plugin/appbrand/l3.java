package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class l3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79349a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h3 f79350b;

    public l3(h3 h3Var, String str) {
        this.f79350b = h3Var;
        this.f79349a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.appbrand.page.fd fdVar = new com.tencent.mm.plugin.appbrand.page.fd(this.f79349a);
        fdVar.c0(this.f79350b.f73817b.l2(false));
        com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadBeforeRuntimeInit;
        fdVar.X1(m0Var);
        try {
            com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f79350b.f73817b.f70470m, true).E = m0Var;
        } catch (Exception unused) {
            this.f79350b.g("doAheadPreloadPageView DONE but get NULL session", new Object[0]);
        }
        return fdVar;
    }
}
