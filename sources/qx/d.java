package qx;

import gf5.r40;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final r40 f340786a;

    /* renamed from: b, reason: collision with root package name */
    public final long f340787b;

    public d(r40 shopCard, long j16) {
        kotlin.jvm.internal.o.g(shopCard, "shopCard");
        this.f340786a = shopCard;
        this.f340787b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f340786a, dVar.f340786a) && this.f340787b == dVar.f340787b;
    }

    public int hashCode() {
        return (this.f340786a.hashCode() * 31) + Long.hashCode(this.f340787b);
    }

    public String toString() {
        return "ShopCardCache(shopCard=" + this.f340786a + ", cacheTimeSecond=" + this.f340787b + ')';
    }
}
