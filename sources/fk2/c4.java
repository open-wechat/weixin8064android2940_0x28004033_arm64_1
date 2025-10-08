package fk2;

/* loaded from: classes2.dex */
public final class c4 {

    /* renamed from: a, reason: collision with root package name */
    public final int f230227a;

    /* renamed from: b, reason: collision with root package name */
    public final long f230228b;

    /* renamed from: c, reason: collision with root package name */
    public final int f230229c;

    /* renamed from: d, reason: collision with root package name */
    public final int f230230d;

    /* renamed from: e, reason: collision with root package name */
    public int f230231e;

    /* renamed from: f, reason: collision with root package name */
    public int f230232f;

    /* renamed from: g, reason: collision with root package name */
    public int f230233g;

    public c4(int i16, long j16, int i17, int i18, int i19, int i26, int i27, int i28) {
        this.f230227a = i16;
        this.f230228b = j16;
        this.f230229c = i17;
        this.f230230d = i18;
        this.f230231e = i19;
        this.f230232f = i27;
        this.f230233g = i28;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4)) {
            return false;
        }
        c4 c4Var = (c4) obj;
        return this.f230227a == c4Var.f230227a && this.f230228b == c4Var.f230228b && this.f230229c == c4Var.f230229c && this.f230230d == c4Var.f230230d && this.f230231e == c4Var.f230231e && this.f230232f == c4Var.f230232f && this.f230233g == c4Var.f230233g;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.f230227a) * 31) + Long.hashCode(this.f230228b)) * 31) + Integer.hashCode(this.f230229c)) * 31) + Integer.hashCode(this.f230230d)) * 31) + Integer.hashCode(this.f230231e)) * 31) + Integer.hashCode(0)) * 31) + Integer.hashCode(this.f230232f)) * 31) + Integer.hashCode(this.f230233g);
    }

    public String toString() {
        return "ImageViewInfo(index=" + this.f230227a + ", startExposeMs=" + this.f230228b + ", comeWay=" + this.f230229c + ", viewIdx=" + this.f230230d + ", stayTimeMs=" + this.f230231e + ", isZoomIn=0, isPause=" + this.f230232f + ", isSpeedUp=" + this.f230233g + ')';
    }
}
