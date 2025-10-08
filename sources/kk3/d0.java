package kk3;

/* loaded from: classes13.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f290912a;

    /* renamed from: b, reason: collision with root package name */
    public final int f290913b;

    /* renamed from: c, reason: collision with root package name */
    public final int f290914c;

    /* renamed from: d, reason: collision with root package name */
    public final int f290915d;

    /* renamed from: e, reason: collision with root package name */
    public final int f290916e;

    /* renamed from: f, reason: collision with root package name */
    public final int f290917f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f290918g;

    /* renamed from: h, reason: collision with root package name */
    public final int f290919h;

    /* renamed from: i, reason: collision with root package name */
    public int f290920i;

    /* renamed from: j, reason: collision with root package name */
    public final int f290921j;

    public d0(int i16, int i17, int i18, int i19, int i26, int i27, boolean z16, int i28, int i29, int i36) {
        this.f290912a = i16;
        this.f290913b = i17;
        this.f290914c = i18;
        this.f290915d = i19;
        this.f290916e = i26;
        this.f290917f = i27;
        this.f290918g = z16;
        this.f290919h = i28;
        this.f290920i = i29;
        this.f290921j = i36;
    }

    public final int a() {
        return this.f290913b;
    }

    public final boolean b() {
        return this.f290918g;
    }

    public final int c() {
        return this.f290912a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f290912a == d0Var.f290912a && this.f290913b == d0Var.f290913b && this.f290914c == d0Var.f290914c && this.f290915d == d0Var.f290915d && this.f290916e == d0Var.f290916e && this.f290917f == d0Var.f290917f && this.f290918g == d0Var.f290918g && this.f290919h == d0Var.f290919h && this.f290920i == d0Var.f290920i && this.f290921j == d0Var.f290921j;
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.f290912a) * 31) + Integer.hashCode(this.f290913b)) * 31) + Integer.hashCode(this.f290914c)) * 31) + Integer.hashCode(this.f290915d)) * 31) + Integer.hashCode(this.f290916e)) * 31) + Integer.hashCode(this.f290917f)) * 31) + Boolean.hashCode(this.f290918g)) * 31) + Integer.hashCode(this.f290919h)) * 31) + Integer.hashCode(this.f290920i)) * 31) + Integer.hashCode(this.f290921j);
    }

    public String toString() {
        return "VideoInfo(width=" + this.f290912a + ", height=" + this.f290913b + ", duration=" + this.f290914c + ", rotate=" + this.f290915d + ", videoBitrate=" + this.f290916e + ", fps=" + this.f290917f + ", matchScreenRatio=" + this.f290918g + ", useABA=" + this.f290919h + ", bitrateAdaptiveUp=" + this.f290920i + ", useMinMaxQP=" + this.f290921j + ')';
    }
}
