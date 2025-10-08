package he2;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f260797a;

    /* renamed from: b, reason: collision with root package name */
    public final long f260798b;

    /* renamed from: c, reason: collision with root package name */
    public final long f260799c;

    /* renamed from: d, reason: collision with root package name */
    public Object f260800d;

    public g(long j16, long j17, long j18, Object obj, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? 200L : j16;
        j17 = (i16 & 2) != 0 ? 0L : j17;
        j18 = (i16 & 4) != 0 ? 5000L : j18;
        obj = (i16 & 8) != 0 ? null : obj;
        this.f260797a = j16;
        this.f260798b = j17;
        this.f260799c = j18;
        this.f260800d = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f260797a == gVar.f260797a && this.f260798b == gVar.f260798b && this.f260799c == gVar.f260799c && kotlin.jvm.internal.o.b(this.f260800d, gVar.f260800d);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f260797a) * 31) + Long.hashCode(this.f260798b)) * 31) + Long.hashCode(this.f260799c)) * 31;
        Object obj = this.f260800d;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "FloatCoverConfig(floatCoverTranslationDuration=" + this.f260797a + ", floatCoverTranslationDelay=" + this.f260798b + ", floatCoverDuration=" + this.f260799c + ", replaceImg=" + this.f260800d + ')';
    }
}
