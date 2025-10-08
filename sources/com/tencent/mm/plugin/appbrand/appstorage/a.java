package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f71731a;

    /* renamed from: b, reason: collision with root package name */
    public final long f71732b;

    /* renamed from: c, reason: collision with root package name */
    public final int f71733c;

    public a(long j16, long j17, int i16) {
        this.f71731a = j16;
        this.f71732b = j17;
        this.f71733c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f71731a == aVar.f71731a && this.f71732b == aVar.f71732b && this.f71733c == aVar.f71733c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f71731a) * 31) + Long.hashCode(this.f71732b)) * 31) + Integer.hashCode(this.f71733c);
    }

    public String toString() {
        return "Result(readTime=" + this.f71731a + ", writeTime=" + this.f71732b + ", size=" + this.f71733c + ')';
    }
}
