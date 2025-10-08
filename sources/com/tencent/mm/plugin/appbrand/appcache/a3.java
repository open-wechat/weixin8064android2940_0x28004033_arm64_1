package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes5.dex */
public final class a3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f71050a;

    /* renamed from: b, reason: collision with root package name */
    public final int f71051b;

    /* renamed from: c, reason: collision with root package name */
    public final int f71052c;

    /* renamed from: d, reason: collision with root package name */
    public long f71053d;

    public a3(String appId, int i16, int i17) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f71050a = appId;
        this.f71051b = i16;
        this.f71052c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) obj;
        return kotlin.jvm.internal.o.b(this.f71050a, a3Var.f71050a) && this.f71051b == a3Var.f71051b && this.f71052c == a3Var.f71052c;
    }

    public int hashCode() {
        return (((this.f71050a.hashCode() * 31) + Integer.hashCode(this.f71051b)) * 31) + Integer.hashCode(this.f71052c);
    }

    public String toString() {
        return "AppInfo(appId=" + this.f71050a + ", versionType=" + this.f71051b + ", serviceType=" + this.f71052c + ')';
    }
}
