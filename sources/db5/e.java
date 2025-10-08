package db5;

/* loaded from: classes14.dex */
public final class e implements b {

    /* renamed from: b, reason: collision with root package name */
    public final float f209853b;

    /* renamed from: c, reason: collision with root package name */
    public final float f209854c;

    public e(float f16, float f17) {
        this.f209853b = f16;
        this.f209854c = f17;
    }

    public long a(long j16, long j17, boolean z16) {
        float f16 = (((int) (j17 >> 32)) - ((int) (j16 >> 32))) / 2.0f;
        float fB = (wa5.g.b(j17) - wa5.g.b(j16)) / 2.0f;
        float f17 = this.f209853b;
        if (!z16) {
            f17 *= -1;
        }
        float f18 = 1;
        return wa5.d.a(fi5.d.b(f16 * (f17 + f18)), fi5.d.b(fB * (f18 + this.f209854c)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f209853b, eVar.f209853b) == 0 && Float.compare(this.f209854c, eVar.f209854c) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.f209853b) * 31) + Float.hashCode(this.f209854c);
    }

    public String toString() {
        return "BiasAlignmentCompat(horizontalBias=" + this.f209853b + ", verticalBias=" + this.f209854c + ')';
    }
}
