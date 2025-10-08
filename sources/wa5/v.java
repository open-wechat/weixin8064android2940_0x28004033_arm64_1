package wa5;

/* loaded from: classes14.dex */
public final class v {

    /* renamed from: f, reason: collision with root package name */
    public static final v f390267f;

    /* renamed from: a, reason: collision with root package name */
    public final long f390268a;

    /* renamed from: b, reason: collision with root package name */
    public final long f390269b;

    /* renamed from: c, reason: collision with root package name */
    public final float f390270c;

    /* renamed from: d, reason: collision with root package name */
    public final long f390271d;

    /* renamed from: e, reason: collision with root package name */
    public final long f390272e;

    static {
        long jA = s.a(1.0f, 1.0f);
        long j16 = l.f390250b;
        x xVar = y.f390273b;
        f390267f = new v(jA, j16, 0.0f, a0.b(xVar), a0.b(xVar), null);
    }

    public v(long j16, long j17, float f16, long j18, long j19, kotlin.jvm.internal.i iVar) {
        this.f390268a = j16;
        this.f390269b = j17;
        this.f390270c = f16;
        this.f390271d = j18;
        this.f390272e = j19;
        if (!(j16 != q.f390260c)) {
            throw new IllegalArgumentException("scale must be specified".toString());
        }
        if (!(j17 != l.f390251c)) {
            throw new IllegalArgumentException("offset must be specified".toString());
        }
    }

    public final v a(long j16, long j17, float f16, long j18, long j19) {
        return new v(j16, j17, f16, j18, j19, null);
    }

    public final float c() {
        return q.b(this.f390268a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (q.a(this.f390268a, vVar.f390268a)) {
            return ((this.f390269b > vVar.f390269b ? 1 : (this.f390269b == vVar.f390269b ? 0 : -1)) == 0) && Float.compare(this.f390270c, vVar.f390270c) == 0 && y.a(this.f390271d, vVar.f390271d) && y.a(this.f390272e, vVar.f390272e);
        }
        return false;
    }

    public int hashCode() {
        p pVar = q.f390259b;
        int iHashCode = Long.hashCode(this.f390268a) * 31;
        int i16 = l.f390252d;
        int iHashCode2 = (((iHashCode + Long.hashCode(this.f390269b)) * 31) + Float.hashCode(this.f390270c)) * 31;
        x xVar = y.f390273b;
        return ((iHashCode2 + Long.hashCode(this.f390271d)) * 31) + Long.hashCode(this.f390272e);
    }

    public String toString() {
        return "TransformCompat(scale=" + s.d(this.f390268a) + ", offset=" + m.e(this.f390269b) + ", rotation=" + this.f390270c + ", scaleOrigin=" + a0.c(this.f390271d) + ", rotationOrigin=" + a0.c(this.f390272e) + ')';
    }

    public /* synthetic */ v(long j16, long j17, float f16, long j18, long j19, int i16, kotlin.jvm.internal.i iVar) {
        this(j16, j17, (i16 & 4) != 0 ? 0.0f : f16, (i16 & 8) != 0 ? a0.b(y.f390273b) : j18, (i16 & 16) != 0 ? a0.b(y.f390273b) : j19, null);
    }
}
