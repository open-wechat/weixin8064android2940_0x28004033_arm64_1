package e80;

/* loaded from: classes6.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f219710a;

    /* renamed from: b, reason: collision with root package name */
    public final int f219711b;

    /* renamed from: c, reason: collision with root package name */
    public final float f219712c;

    /* renamed from: d, reason: collision with root package name */
    public final long f219713d;

    /* renamed from: e, reason: collision with root package name */
    public final int f219714e;

    /* renamed from: f, reason: collision with root package name */
    public final int f219715f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f219716g;

    /* renamed from: h, reason: collision with root package name */
    public final int f219717h;

    /* renamed from: i, reason: collision with root package name */
    public final int f219718i;

    /* renamed from: j, reason: collision with root package name */
    public final int f219719j;

    /* renamed from: k, reason: collision with root package name */
    public final int f219720k;

    /* renamed from: l, reason: collision with root package name */
    public com.tencent.mm.plugin.sight.base.b f219721l;

    public x0(int i16, int i17, float f16, long j16, int i18, int i19, boolean z16, int i26, int i27, int i28, int i29) {
        this.f219710a = i16;
        this.f219711b = i17;
        this.f219712c = f16;
        this.f219713d = j16;
        this.f219714e = i18;
        this.f219715f = i19;
        this.f219716g = z16;
        this.f219717h = i26;
        this.f219718i = i27;
        this.f219719j = i28;
        this.f219720k = i29;
    }

    public final boolean a() {
        return this.f219710a > 0 && this.f219711b > 0 && this.f219713d > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f219710a == x0Var.f219710a && this.f219711b == x0Var.f219711b && Float.compare(this.f219712c, x0Var.f219712c) == 0 && this.f219713d == x0Var.f219713d && this.f219714e == x0Var.f219714e && this.f219715f == x0Var.f219715f && this.f219716g == x0Var.f219716g && this.f219717h == x0Var.f219717h && this.f219718i == x0Var.f219718i && this.f219719j == x0Var.f219719j && this.f219720k == x0Var.f219720k;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.f219710a) * 31) + Integer.hashCode(this.f219711b)) * 31) + Float.hashCode(this.f219712c)) * 31) + Long.hashCode(this.f219713d)) * 31) + Integer.hashCode(this.f219714e)) * 31) + Integer.hashCode(this.f219715f)) * 31) + Boolean.hashCode(this.f219716g)) * 31) + Integer.hashCode(this.f219717h)) * 31) + Integer.hashCode(this.f219718i)) * 31) + Integer.hashCode(this.f219719j)) * 31) + Integer.hashCode(this.f219720k);
    }

    public String toString() {
        return "[width:" + this.f219710a + ",height:" + this.f219711b + ",fps:" + this.f219712c + ",duration:" + this.f219713d + ']';
    }
}
