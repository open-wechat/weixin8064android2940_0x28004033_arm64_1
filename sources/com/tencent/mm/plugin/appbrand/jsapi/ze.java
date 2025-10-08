package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public final class ze implements com.tencent.mm.plugin.appbrand.task.b0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.task.v0 f79043a;

    /* renamed from: b */
    public final /* synthetic */ int f79044b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f79045c;

    /* renamed from: d */
    public final /* synthetic */ int f79046d;

    /* renamed from: e */
    public final /* synthetic */ af f79047e;

    public ze(com.tencent.mm.plugin.appbrand.task.v0 v0Var, int i16, com.tencent.mm.plugin.appbrand.y yVar, int i17, af afVar) {
        this.f79043a = v0Var;
        this.f79044b = i16;
        this.f79045c = yVar;
        this.f79046d = i17;
        this.f79047e = afVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.task.b0
    public final void onReady() {
        boolean z16 = com.tencent.mm.plugin.appbrand.task.q.h(this.f79043a) != null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrivateJSApiPreloadMiniProgramEnv", "onReady, preloaded[" + z16 + ']', null);
        af afVar = this.f79047e;
        int i16 = this.f79046d;
        com.tencent.mm.plugin.appbrand.y yVar = this.f79045c;
        if (!z16) {
            yVar.a(i16, afVar.o("fail"));
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        com.tencent.mm.plugin.appbrand.service.q5 q5Var = com.tencent.mm.plugin.appbrand.service.r5.f83585f;
        g0Var.y(this.f79044b, 40);
        yVar.a(i16, afVar.o("ok"));
    }
}
