package com.tencent.mm.plugin.appbrand.screenshot;

/* loaded from: classes8.dex */
public final class x implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final h0 f83437a;

    /* renamed from: b, reason: collision with root package name */
    public final String f83438b;

    public x(h0 resolver, String defaultEnterPath) {
        kotlin.jvm.internal.o.g(resolver, "resolver");
        kotlin.jvm.internal.o.g(defaultEnterPath, "defaultEnterPath");
        this.f83437a = resolver;
        this.f83438b = defaultEnterPath;
    }

    @Override // com.tencent.mm.plugin.appbrand.screenshot.h0
    public void a(String enterPath) {
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        this.f83437a.a(enterPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(x.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.screenshot.EnterPathResolverWrapper");
        return kotlin.jvm.internal.o.b(this.f83437a, ((x) obj).f83437a);
    }

    public int hashCode() {
        return this.f83437a.hashCode();
    }
}
