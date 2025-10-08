package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final t f80679a;

    /* renamed from: b, reason: collision with root package name */
    public w f80680b;

    public d(t runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f80679a = runtime;
    }

    public final void a(x component, int i16, String data) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(data, "data");
        w wVar = this.f80680b;
        if (wVar != null) {
            wVar.c(component, i16, data);
        } else {
            kotlin.jvm.internal.o.o("invokeProcess");
            throw null;
        }
    }
}
