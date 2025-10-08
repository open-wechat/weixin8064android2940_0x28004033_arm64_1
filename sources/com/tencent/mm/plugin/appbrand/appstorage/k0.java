package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public String f71843a;

    /* renamed from: b, reason: collision with root package name */
    public String f71844b;

    /* renamed from: c, reason: collision with root package name */
    public String f71845c;

    /* renamed from: d, reason: collision with root package name */
    public long f71846d;

    /* renamed from: e, reason: collision with root package name */
    public long f71847e;

    /* renamed from: f, reason: collision with root package name */
    public int f71848f;

    /* renamed from: g, reason: collision with root package name */
    public long f71849g;

    /* renamed from: h, reason: collision with root package name */
    public long f71850h;

    public k0(String str, String str2, String str3, long j16, long j17, int i16, long j18, long j19, int i17, kotlin.jvm.internal.i iVar) {
        String appId = (i17 & 1) != 0 ? "" : str;
        String iconUrl = (i17 & 2) != 0 ? "" : str2;
        String displayName = (i17 & 4) == 0 ? str3 : "";
        long j26 = (i17 & 8) != 0 ? 0L : j16;
        long j27 = (i17 & 16) != 0 ? 0L : j17;
        int i18 = (i17 & 32) != 0 ? 0 : i16;
        long j28 = (i17 & 64) != 0 ? 0L : j18;
        long j29 = (i17 & 128) == 0 ? j19 : 0L;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
        kotlin.jvm.internal.o.g(displayName, "displayName");
        this.f71843a = appId;
        this.f71844b = iconUrl;
        this.f71845c = displayName;
        this.f71846d = j26;
        this.f71847e = j27;
        this.f71848f = i18;
        this.f71849g = j28;
        this.f71850h = j29;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return kotlin.jvm.internal.o.b(this.f71843a, k0Var.f71843a) && kotlin.jvm.internal.o.b(this.f71844b, k0Var.f71844b) && kotlin.jvm.internal.o.b(this.f71845c, k0Var.f71845c) && this.f71846d == k0Var.f71846d && this.f71847e == k0Var.f71847e && this.f71848f == k0Var.f71848f && this.f71849g == k0Var.f71849g && this.f71850h == k0Var.f71850h;
    }

    public int hashCode() {
        return (((((((((((((this.f71843a.hashCode() * 31) + this.f71844b.hashCode()) * 31) + this.f71845c.hashCode()) * 31) + Long.hashCode(this.f71846d)) * 31) + Long.hashCode(this.f71847e)) * 31) + Integer.hashCode(this.f71848f)) * 31) + Long.hashCode(this.f71849g)) * 31) + Long.hashCode(this.f71850h);
    }

    public String toString() {
        return "AppBrandStorageUsageDetailInfoForDebug(appId=" + this.f71843a + ", iconUrl=" + this.f71844b + ", displayName=" + this.f71845c + ", totalSize=" + this.f71846d + ", pkgSize=" + this.f71847e + ", pkgNum=" + this.f71848f + ", storageSize=" + this.f71849g + ", lastLaunchTimeStamp=" + this.f71850h + ')';
    }
}
