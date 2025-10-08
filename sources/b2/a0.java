package b2;

/* loaded from: classes12.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f11142a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11143b;

    public a0(float f16, float f17) {
        this.f11142a = f16;
        this.f11143b = f17;
    }

    public final float[] a() {
        float f16 = this.f11142a;
        float f17 = this.f11143b;
        return new float[]{f16 / f17, 1.0f, ((1.0f - f16) - f17) / f17};
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f11142a), Float.valueOf(a0Var.f11142a)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f11143b), Float.valueOf(a0Var.f11143b));
    }

    public int hashCode() {
        return (Float.hashCode(this.f11142a) * 31) + Float.hashCode(this.f11143b);
    }

    public String toString() {
        return "WhitePoint(x=" + this.f11142a + ", y=" + this.f11143b + ')';
    }
}
