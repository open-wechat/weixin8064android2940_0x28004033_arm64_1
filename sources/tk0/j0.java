package tk0;

/* loaded from: classes5.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public long f365111a;

    /* renamed from: b, reason: collision with root package name */
    public long f365112b;

    /* renamed from: c, reason: collision with root package name */
    public long f365113c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f365114d;

    public j0(long j16, long j17, long j18, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? 0L : j16;
        j17 = (i16 & 2) != 0 ? 0L : j17;
        j18 = (i16 & 4) != 0 ? 0L : j18;
        z16 = (i16 & 8) != 0 ? false : z16;
        this.f365111a = j16;
        this.f365112b = j17;
        this.f365113c = j18;
        this.f365114d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f365111a == j0Var.f365111a && this.f365112b == j0Var.f365112b && this.f365113c == j0Var.f365113c && this.f365114d == j0Var.f365114d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f365111a) * 31) + Long.hashCode(this.f365112b)) * 31) + Long.hashCode(this.f365113c)) * 31) + Boolean.hashCode(this.f365114d);
    }

    public String toString() {
        return "Info(initTime=" + this.f365111a + ", renderStartTime=" + this.f365112b + ", exposeTime=" + this.f365113c + ", preloadDone=" + this.f365114d + ')';
    }
}
