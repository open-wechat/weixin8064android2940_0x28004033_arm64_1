package xm2;

/* loaded from: classes5.dex */
public final class w8 {

    /* renamed from: a, reason: collision with root package name */
    public int f425256a;

    /* renamed from: b, reason: collision with root package name */
    public int f425257b;

    /* renamed from: c, reason: collision with root package name */
    public int f425258c;

    /* renamed from: d, reason: collision with root package name */
    public long f425259d;

    public w8(int i16, int i17, int i18, long j16) {
        this.f425256a = i16;
        this.f425257b = i17;
        this.f425258c = i18;
        this.f425259d = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w8)) {
            return false;
        }
        w8 w8Var = (w8) obj;
        return this.f425256a == w8Var.f425256a && this.f425257b == w8Var.f425257b && this.f425258c == w8Var.f425258c && this.f425259d == w8Var.f425259d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f425256a) * 31) + Integer.hashCode(this.f425257b)) * 31) + Integer.hashCode(this.f425258c)) * 31) + Long.hashCode(this.f425259d);
    }

    public String toString() {
        return "PreloadTaskResult(startCount=" + this.f425256a + ", stopCount=" + this.f425257b + ", completeCount=" + this.f425258c + ", preloadSize=" + this.f425259d + ')';
    }
}
