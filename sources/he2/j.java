package he2;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f260828a;

    /* renamed from: b, reason: collision with root package name */
    public final int f260829b;

    /* renamed from: c, reason: collision with root package name */
    public long f260830c;

    /* renamed from: d, reason: collision with root package name */
    public final long f260831d;

    public j(long j16, int i16, long j17, long j18, int i17, kotlin.jvm.internal.i iVar) {
        j16 = (i17 & 1) != 0 ? 500L : j16;
        i16 = (i17 & 2) != 0 ? -500 : i16;
        j17 = (i17 & 4) != 0 ? 2000L : j17;
        j18 = (i17 & 8) != 0 ? 500L : j18;
        this.f260828a = j16;
        this.f260829b = i16;
        this.f260830c = j17;
        this.f260831d = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f260828a == jVar.f260828a && this.f260829b == jVar.f260829b && this.f260830c == jVar.f260830c && this.f260831d == jVar.f260831d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f260828a) * 31) + Integer.hashCode(this.f260829b)) * 31) + Long.hashCode(this.f260830c)) * 31) + Long.hashCode(this.f260831d);
    }

    public String toString() {
        return "NormalAnimParams(startDuration=" + this.f260828a + ", startFromTranslationX=" + this.f260829b + ", beforeNextCheckDuration=" + this.f260830c + ", alphaOutDuration=" + this.f260831d + ')';
    }
}
