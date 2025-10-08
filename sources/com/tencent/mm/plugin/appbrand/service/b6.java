package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.plugin.appbrand.t8;
import fk.q0$$a;
import vj.z6;

/* loaded from: classes8.dex */
public final class b6 implements n5 {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f83469g = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(b6.class, "jsRuntime", "getJsRuntime()Lcom/tencent/mm/plugin/appbrand/jsruntime/AppBrandJsRuntime;", 0))};

    /* renamed from: a, reason: collision with root package name */
    public final t8 f83470a;

    /* renamed from: b, reason: collision with root package name */
    public final int f83471b;

    /* renamed from: c, reason: collision with root package name */
    public final gi5.d f83472c = new gi5.a();

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f83473d = oh5.h.a(new y5(this));

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f83474e = oh5.h.a(new z5(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f83475f = oh5.h.a(new x5(this));

    public b6(t8 t8Var, int i16) {
        this.f83470a = t8Var;
        this.f83471b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.n5
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime) {
        kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsLogicImpl", "workerId(" + this.f83471b + ") onJsRuntimeCreate", null);
        gi5.d dVar = this.f83472c;
        ki5.v property = f83469g[0];
        gi5.a aVar = (gi5.a) dVar;
        aVar.getClass();
        kotlin.jvm.internal.o.g(property, "property");
        aVar.f247279a = jsRuntime;
        if (f() == null || e() == null) {
            return;
        }
        z6 z6VarF = f();
        kotlin.jvm.internal.o.d(z6VarF);
        u5 u5VarE = e();
        kotlin.jvm.internal.o.d(u5VarE);
        ((es1.k) z6VarF).da(u5VarE);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.n5
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsLogicImpl", "postJsRuntimeCreate", null);
        if (f() == null || g() == null || e() == null) {
            return;
        }
        fk.q0.f230069j = true;
        gi5.d dVar = this.f83472c;
        ki5.v[] vVarArr = f83469g;
        com.tencent.mm.plugin.appbrand.jsruntime.w wVar = (com.tencent.mm.plugin.appbrand.jsruntime.w) ((com.tencent.mm.plugin.appbrand.jsruntime.t) ((gi5.a) dVar).a(this, vVarArr[0])).r0(com.tencent.mm.plugin.appbrand.jsruntime.w.class);
        if (wVar != null) {
            fk.q0 q0VarX0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVar).x0();
            q0VarX0.getClass();
            ((fk.a) q0VarX0.f230072b).h(new q0$$a(q0VarX0, "console"), false);
        }
        if (c6.f83486b) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsLogicImpl", "onJsRuntimeCreate, waitForDebugger", null);
            com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) ((com.tencent.mm.plugin.appbrand.jsruntime.t) ((gi5.a) dVar).a(this, vVarArr[0])).r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class);
            if (f0Var != null) {
                f0Var.v0(new a6(this, wVar));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.n5
    public void c(String str) {
        if (f() == null || e() == null) {
            return;
        }
        z6 z6VarF = f();
        kotlin.jvm.internal.o.d(z6VarF);
        ((es1.k) z6VarF).ga(e(), str);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.n5
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaServiceDevToolsLogicImpl", "beforeWxaServiceCleanup", null);
        if (f() == null || e() == null) {
            return;
        }
        z6 z6VarF = f();
        kotlin.jvm.internal.o.d(z6VarF);
        u5 u5VarE = e();
        kotlin.jvm.internal.o.d(u5VarE);
        ((es1.k) z6VarF).fa(u5VarE);
    }

    public final u5 e() {
        return (u5) ((oh5.n) this.f83475f).getValue();
    }

    public final z6 f() {
        return (z6) ((oh5.n) this.f83473d).getValue();
    }

    public final AppBrandCommonBindingJni g() {
        return (AppBrandCommonBindingJni) ((oh5.n) this.f83474e).getValue();
    }
}
