package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;

/* loaded from: classes8.dex */
public final class n6 {

    /* renamed from: a, reason: collision with root package name */
    public final IPkgInfo f79930a;

    /* renamed from: b, reason: collision with root package name */
    public final q6 f79931b;

    public n6(IPkgInfo pkgInfo, q6 source) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(source, "source");
        this.f79930a = pkgInfo;
        this.f79931b = source;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6)) {
            return false;
        }
        n6 n6Var = (n6) obj;
        return kotlin.jvm.internal.o.b(this.f79930a, n6Var.f79930a) && kotlin.jvm.internal.o.b(this.f79931b, n6Var.f79931b);
    }

    public int hashCode() {
        return (this.f79930a.hashCode() * 31) + this.f79931b.hashCode();
    }

    public String toString() {
        return "Response(pkgInfo=" + this.f79930a + ", source=" + this.f79931b + ')';
    }
}
