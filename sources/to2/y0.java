package to2;

/* loaded from: classes2.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public int f366415a;

    /* renamed from: b, reason: collision with root package name */
    public long f366416b;

    /* renamed from: c, reason: collision with root package name */
    public int f366417c;

    /* renamed from: d, reason: collision with root package name */
    public long f366418d;

    /* renamed from: e, reason: collision with root package name */
    public g42.f f366419e;

    /* renamed from: f, reason: collision with root package name */
    public g42.f f366420f;

    public y0(int i16, long j16, int i17, long j17, g42.f fVar, g42.f fVar2, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        j16 = (i18 & 2) != 0 ? 0L : j16;
        i17 = (i18 & 4) != 0 ? 0 : i17;
        j17 = (i18 & 8) != 0 ? 0L : j17;
        fVar = (i18 & 16) != 0 ? null : fVar;
        fVar2 = (i18 & 32) != 0 ? null : fVar2;
        this.f366415a = i16;
        this.f366416b = j16;
        this.f366417c = i17;
        this.f366418d = j17;
        this.f366419e = fVar;
        this.f366420f = fVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f366415a == y0Var.f366415a && this.f366416b == y0Var.f366416b && this.f366417c == y0Var.f366417c && this.f366418d == y0Var.f366418d && kotlin.jvm.internal.o.b(this.f366419e, y0Var.f366419e) && kotlin.jvm.internal.o.b(this.f366420f, y0Var.f366420f);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.f366415a) * 31) + Long.hashCode(this.f366416b)) * 31) + Integer.hashCode(this.f366417c)) * 31) + Long.hashCode(this.f366418d)) * 31;
        g42.f fVar = this.f366419e;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        g42.f fVar2 = this.f366420f;
        return iHashCode2 + (fVar2 != null ? fVar2.hashCode() : 0);
    }

    public String toString() {
        return "ThumbPlayerInfo(total=" + this.f366415a + ", actualDuration=" + this.f366416b + ", duration=" + this.f366417c + ", lastSeekTimestamp=" + this.f366418d + ", lastNotProgressEvent=" + this.f366419e + ", lastProgressEvent=" + this.f366420f + ')';
    }
}
