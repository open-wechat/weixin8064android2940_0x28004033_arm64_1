package i3;

/* loaded from: classes12.dex */
public final class g implements f {

    /* renamed from: d, reason: collision with root package name */
    public final float f266495d;

    /* renamed from: e, reason: collision with root package name */
    public final float f266496e;

    public g(float f16, float f17) {
        this.f266495d = f16;
        this.f266496e = f17;
    }

    @Override // i3.f
    public long A(long j16) {
        return e.e(this, j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return e.f(this, f16);
    }

    @Override // i3.f
    public int J(float f16) {
        return e.a(this, f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return e.d(this, j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return f16 * getDensity();
    }

    @Override // i3.f
    public long d(long j16) {
        return e.c(this, j16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f266495d), Float.valueOf(gVar.f266495d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f266496e), Float.valueOf(gVar.f266496e));
    }

    @Override // i3.f
    public float getDensity() {
        return this.f266495d;
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f266496e;
    }

    public int hashCode() {
        return (Float.hashCode(this.f266495d) * 31) + Float.hashCode(this.f266496e);
    }

    @Override // i3.f
    public float r(int i16) {
        return i16 / getDensity();
    }

    @Override // i3.f
    public float s(float f16) {
        return f16 / getDensity();
    }

    public String toString() {
        return "DensityImpl(density=" + this.f266495d + ", fontScale=" + this.f266496e + ')';
    }
}
