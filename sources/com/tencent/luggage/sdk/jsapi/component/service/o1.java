package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes8.dex */
public class o1 implements com.tencent.mm.plugin.appbrand.jsapi.i {

    /* renamed from: a, reason: collision with root package name */
    public final n f29014a;

    public o1(n logic) {
        kotlin.jvm.internal.o.g(logic, "logic");
        this.f29014a = logic;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.i
    public boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        if (!this.f29014a.f28986r.f28972b || !kotlin.jvm.internal.o.b("onSubPackageReady", str)) {
            return false;
        }
        x xVar = (x) this.f29014a.F();
        return (xVar != null ? xVar.I0() : null) != null;
    }
}
