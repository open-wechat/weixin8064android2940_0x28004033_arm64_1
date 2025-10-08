package xd;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f422538a = oh5.h.a(f.f422537d);

    public final void a(com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime, com.tencent.mm.plugin.appbrand.jsapi.c0 service) {
        kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
        kotlin.jvm.internal.o.g(service, "service");
        com.tencent.mm.plugin.appbrand.jsruntime.u uVarR0 = jsRuntime.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class);
        kotlin.jvm.internal.o.f(uVarR0, "getAddon(...)");
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) uVarR0;
        f0Var.v0(new a(jsRuntime, service, this));
        service.getRuntime().M.a(new c(f0Var, this));
    }
}
