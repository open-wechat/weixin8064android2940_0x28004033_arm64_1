package v0;

/* loaded from: classes10.dex */
public final class a0 implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f377356a;

    public a0(float f16, float f17, float f18, float f19) {
        this.f377356a = f18;
    }

    @Override // v0.g0
    public float a(float f16) {
        if (f16 <= 0.0f || f16 >= 1.0f) {
            return f16;
        }
        float f17 = 0.0f;
        float f18 = 1.0f;
        while (true) {
            float f19 = (f17 + f18) / 2;
            float f26 = 3;
            float f27 = 1 - f19;
            float f28 = f19 * f19 * f19;
            float f29 = (0.4f * f26 * f27 * f27 * f19) + (this.f377356a * f26 * f27 * f19 * f19) + f28;
            if (Math.abs(f16 - f29) < 0.001f) {
                return (0.0f * f26 * f27 * f27 * f19) + (f26 * 1.0f * f27 * f19 * f19) + f28;
            }
            if (f29 < f16) {
                f17 = f19;
            } else {
                f18 = f19;
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        a0Var.getClass();
        return (this.f377356a > a0Var.f377356a ? 1 : (this.f377356a == a0Var.f377356a ? 0 : -1)) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(0.4f) * 31) + Float.hashCode(0.0f)) * 31) + Float.hashCode(this.f377356a)) * 31) + Float.hashCode(1.0f);
    }
}
