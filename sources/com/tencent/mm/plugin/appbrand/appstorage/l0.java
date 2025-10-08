package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes8.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f71854a;

    /* renamed from: b, reason: collision with root package name */
    public final String f71855b;

    /* renamed from: c, reason: collision with root package name */
    public final String f71856c;

    /* renamed from: d, reason: collision with root package name */
    public final long f71857d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f71858e;

    public l0(String appId, String iconUrl, String displayName, long j16, Boolean bool) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
        kotlin.jvm.internal.o.g(displayName, "displayName");
        this.f71854a = appId;
        this.f71855b = iconUrl;
        this.f71856c = displayName;
        this.f71857d = j16;
        this.f71858e = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return kotlin.jvm.internal.o.b(this.f71854a, l0Var.f71854a) && kotlin.jvm.internal.o.b(this.f71855b, l0Var.f71855b) && kotlin.jvm.internal.o.b(this.f71856c, l0Var.f71856c) && this.f71857d == l0Var.f71857d && kotlin.jvm.internal.o.b(this.f71858e, l0Var.f71858e);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f71854a.hashCode() * 31) + this.f71855b.hashCode()) * 31) + this.f71856c.hashCode()) * 31) + Long.hashCode(this.f71857d)) * 31;
        Boolean bool = this.f71858e;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "AppBrandStorageUsageInfo(appId=" + this.f71854a + ", iconUrl=" + this.f71855b + ", displayName=" + this.f71856c + ", cacheSize=" + this.f71857d + ", isAlive=" + this.f71858e + ')';
    }
}
