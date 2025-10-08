package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class i implements p {

    /* renamed from: b */
    public static final h f75570b = new h(null);

    /* renamed from: c */
    public static volatile p f75571c = new i(n.f75582f);

    /* renamed from: a */
    public final q f75572a;

    public i(q clientFactory) {
        kotlin.jvm.internal.o.g(clientFactory, "clientFactory");
        this.f75572a = clientFactory;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.p
    public s a(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        s sVarC = c(runtime);
        if (sVarC != null) {
            return sVarC;
        }
        s sVarA = this.f75572a.a(runtime);
        runtime.l(sVarA);
        return sVarA;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.p
    public void b(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        s sVarC = c(runtime);
        if (sVarC != null) {
            runtime.F(sVarC);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.p
    public s c(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        return (s) runtime.Y(s.class);
    }
}
