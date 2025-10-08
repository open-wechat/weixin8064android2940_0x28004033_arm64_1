package com.tencent.mm.plugin.finder.search;

/* loaded from: classes2.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f118502a;

    /* renamed from: b, reason: collision with root package name */
    public final String f118503b;

    /* renamed from: c, reason: collision with root package name */
    public final String f118504c;

    /* renamed from: d, reason: collision with root package name */
    public final String f118505d;

    public v0(long j16, String query, String requestId, String hotWordId) {
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(hotWordId, "hotWordId");
        this.f118502a = j16;
        this.f118503b = query;
        this.f118504c = requestId;
        this.f118505d = hotWordId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f118502a == v0Var.f118502a && kotlin.jvm.internal.o.b(this.f118503b, v0Var.f118503b) && kotlin.jvm.internal.o.b(this.f118504c, v0Var.f118504c) && kotlin.jvm.internal.o.b(this.f118505d, v0Var.f118505d);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f118502a) * 31) + this.f118503b.hashCode()) * 31) + this.f118504c.hashCode()) * 31) + this.f118505d.hashCode();
    }

    public String toString() {
        return "ReportData(id=" + this.f118502a + ", query=" + this.f118503b + ", requestId=" + this.f118504c + ", hotWordId=" + this.f118505d + ')';
    }
}
