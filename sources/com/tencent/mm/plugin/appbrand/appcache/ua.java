package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes.dex */
public final class ua {

    /* renamed from: a, reason: collision with root package name */
    public final String f71595a;

    public ua(String provider) {
        kotlin.jvm.internal.o.g(provider, "provider");
        this.f71595a = provider;
    }

    public boolean equals(Object obj) {
        ua uaVar = obj instanceof ua ? (ua) obj : null;
        return kotlin.jvm.internal.o.b(uaVar != null ? uaVar.f71595a : null, this.f71595a);
    }

    public int hashCode() {
        return this.f71595a.hashCode();
    }

    public String toString() {
        return "PLUGIN(provider=" + this.f71595a + ')';
    }
}
