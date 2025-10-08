package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

/* loaded from: classes5.dex */
public final class c1 implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final String f71383d;

    /* renamed from: e, reason: collision with root package name */
    public final int f71384e;

    /* renamed from: f, reason: collision with root package name */
    public final int f71385f;

    public c1(String appId, int i16, int i17) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f71383d = appId;
        this.f71384e = i16;
        this.f71385f = i17;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        c1 other = (c1) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return hashCode() - other.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(c1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl.OccupiedPkgKey");
        c1 c1Var = (c1) obj;
        return kotlin.jvm.internal.o.b(this.f71383d, c1Var.f71383d) && this.f71384e == c1Var.f71384e && this.f71385f == c1Var.f71385f;
    }

    public int hashCode() {
        return (((this.f71383d.hashCode() * 31) + this.f71384e) * 31) + this.f71385f;
    }

    public String toString() {
        return "OccupiedPkgKey(appId=" + this.f71383d + ", versionType=" + this.f71384e + ", version=" + this.f71385f + ')';
    }
}
