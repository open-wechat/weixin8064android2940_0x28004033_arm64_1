package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes8.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final p0 f85274a = new p0();

    public static final r2 a(com.tencent.mm.plugin.appbrand.jsapi.l component) {
        r2 r4Var;
        kotlin.jvm.internal.o.g(component, "component");
        synchronized (f85274a) {
            r4Var = (r2) component.m(r2.class);
            if (r4Var == null) {
                r4Var = new r4();
                component.o(r4Var);
            }
        }
        return r4Var;
    }
}
