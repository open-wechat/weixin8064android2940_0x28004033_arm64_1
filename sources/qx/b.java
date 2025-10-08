package qx;

import gf5.x5;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final x5 f340782a;

    /* renamed from: b, reason: collision with root package name */
    public final long f340783b;

    public b(x5 jumpInfo, long j16) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        this.f340782a = jumpInfo;
        this.f340783b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f340782a, bVar.f340782a) && this.f340783b == bVar.f340783b;
    }

    public int hashCode() {
        return (this.f340782a.hashCode() * 31) + Long.hashCode(this.f340783b);
    }

    public String toString() {
        return "JumpInfoCache(jumpInfo=" + this.f340782a + ", cacheTimeSecond=" + this.f340783b + ')';
    }
}
