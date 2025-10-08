package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes5.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f80371a;

    /* renamed from: b, reason: collision with root package name */
    public final String f80372b;

    /* renamed from: c, reason: collision with root package name */
    public final int f80373c;

    /* renamed from: d, reason: collision with root package name */
    public final int f80374d;

    /* renamed from: e, reason: collision with root package name */
    public final long f80375e;

    /* renamed from: f, reason: collision with root package name */
    public final de5.c f80376f;

    public v(String instanceId, String userName, int i16, int i17, long j16, de5.c futureResult) {
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(futureResult, "futureResult");
        this.f80371a = instanceId;
        this.f80372b = userName;
        this.f80373c = i16;
        this.f80374d = i17;
        this.f80375e = j16;
        this.f80376f = futureResult;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.o.b(this.f80371a, vVar.f80371a) && kotlin.jvm.internal.o.b(this.f80372b, vVar.f80372b) && this.f80373c == vVar.f80373c && this.f80374d == vVar.f80374d && this.f80375e == vVar.f80375e && kotlin.jvm.internal.o.b(this.f80376f, vVar.f80376f);
    }

    public int hashCode() {
        return (((((((((this.f80371a.hashCode() * 31) + this.f80372b.hashCode()) * 31) + Integer.hashCode(this.f80373c)) * 31) + Integer.hashCode(this.f80374d)) * 31) + Long.hashCode(this.f80375e)) * 31) + this.f80376f.hashCode();
    }

    public String toString() {
        return "AppBrandCgiPrefetchTask(instanceId=" + this.f80371a + ", userName=" + this.f80372b + ", versionType=" + this.f80373c + ", prefetchType=" + this.f80374d + ", ts=" + this.f80375e + ", futureResult=" + this.f80376f + ')';
    }
}
