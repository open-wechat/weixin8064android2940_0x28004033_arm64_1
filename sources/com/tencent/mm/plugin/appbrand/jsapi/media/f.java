package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class f implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public static final f f76949d = new f();

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f76950e = oh5.h.a(e.f76929d);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.s1
    public r1 V(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        r1 r1Var = (r1) runtime.Y(r1.class);
        if (r1Var != null) {
            return r1Var;
        }
        d dVar = new d();
        runtime.l(dVar);
        return dVar;
    }
}
