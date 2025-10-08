package tb4;

/* loaded from: classes5.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f363233a;

    /* renamed from: b, reason: collision with root package name */
    public final long f363234b;

    /* renamed from: c, reason: collision with root package name */
    public final long f363235c;

    public o(int i16, long j16, long j17) {
        this.f363233a = i16;
        this.f363234b = j16;
        this.f363235c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f363233a == oVar.f363233a && this.f363234b == oVar.f363234b && this.f363235c == oVar.f363235c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f363233a) * 31) + Long.hashCode(this.f363234b)) * 31) + Long.hashCode(this.f363235c);
    }

    public String toString() {
        return "TrackState(transOrder=" + this.f363233a + ", trackStartTimeMs=" + this.f363234b + ", trackEndTimeMs=" + this.f363235c + ')';
    }
}
