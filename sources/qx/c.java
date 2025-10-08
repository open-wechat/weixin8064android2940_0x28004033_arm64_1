package qx;

import gf5.n40;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final n40 f340784a;

    /* renamed from: b, reason: collision with root package name */
    public final long f340785b;

    public c(n40 productInfo, long j16) {
        kotlin.jvm.internal.o.g(productInfo, "productInfo");
        this.f340784a = productInfo;
        this.f340785b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f340784a, cVar.f340784a) && this.f340785b == cVar.f340785b;
    }

    public int hashCode() {
        return (this.f340784a.hashCode() * 31) + Long.hashCode(this.f340785b);
    }

    public String toString() {
        return "ProductInfoCache(productInfo=" + this.f340784a + ", cacheTimeSecond=" + this.f340785b + ')';
    }
}
