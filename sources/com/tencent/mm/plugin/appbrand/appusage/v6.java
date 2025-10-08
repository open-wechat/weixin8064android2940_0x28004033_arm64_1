package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes3.dex */
public final class v6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f72195a;

    /* renamed from: b, reason: collision with root package name */
    public final String f72196b;

    /* renamed from: c, reason: collision with root package name */
    public final int f72197c;

    public v6(String userName, String appId, int i16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f72195a = userName;
        this.f72196b = appId;
        this.f72197c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6)) {
            return false;
        }
        v6 v6Var = (v6) obj;
        return kotlin.jvm.internal.o.b(this.f72195a, v6Var.f72195a) && kotlin.jvm.internal.o.b(this.f72196b, v6Var.f72196b) && this.f72197c == v6Var.f72197c;
    }

    public int hashCode() {
        return (((this.f72195a.hashCode() * 31) + this.f72196b.hashCode()) * 31) + Integer.hashCode(this.f72197c);
    }

    public String toString() {
        return "WxaInfo(userName=" + this.f72195a + ", appId=" + this.f72196b + ", versionType=" + this.f72197c + ')';
    }
}
