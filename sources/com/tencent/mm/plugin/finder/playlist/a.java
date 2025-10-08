package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f115345a;

    /* renamed from: b, reason: collision with root package name */
    public final int f115346b;

    public a(long j16, int i16) {
        this.f115345a = j16;
        this.f115346b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f115345a == aVar.f115345a && this.f115346b == aVar.f115346b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f115345a) * 31) + Integer.hashCode(this.f115346b);
    }

    public String toString() {
        return "CacheKey(collectionId=" + this.f115345a + ", enterType=" + this.f115346b + ')';
    }
}
