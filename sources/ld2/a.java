package ld2;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f297545a;

    /* renamed from: b, reason: collision with root package name */
    public long f297546b;

    /* renamed from: c, reason: collision with root package name */
    public int f297547c;

    /* renamed from: d, reason: collision with root package name */
    public long f297548d;

    public a(String key, long j16, int i16, long j17, int i17, kotlin.jvm.internal.i iVar) {
        key = (i17 & 1) != 0 ? "" : key;
        j16 = (i17 & 2) != 0 ? 0L : j16;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        j17 = (i17 & 8) != 0 ? 0L : j17;
        kotlin.jvm.internal.o.g(key, "key");
        this.f297545a = key;
        this.f297546b = j16;
        this.f297547c = i16;
        this.f297548d = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f297545a, aVar.f297545a) && this.f297546b == aVar.f297546b && this.f297547c == aVar.f297547c && this.f297548d == aVar.f297548d;
    }

    public int hashCode() {
        return (((((this.f297545a.hashCode() * 31) + Long.hashCode(this.f297546b)) * 31) + Integer.hashCode(this.f297547c)) * 31) + Long.hashCode(this.f297548d);
    }

    public String toString() {
        return "AverageCachePair(key=" + this.f297545a + ", valueCount=" + this.f297546b + ", times=" + this.f297547c + ", averageValue=" + this.f297548d + ')';
    }
}
