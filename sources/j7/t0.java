package j7;

/* loaded from: classes14.dex */
public class t0 implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public final float f277977d;

    /* renamed from: e, reason: collision with root package name */
    public final q2 f277978e;

    public t0(float f16, q2 q2Var) {
        this.f277977d = f16;
        this.f277978e = q2Var;
    }

    public float a(float f16) {
        float f17;
        float f18;
        int iOrdinal = this.f277978e.ordinal();
        float f19 = this.f277977d;
        if (iOrdinal == 0) {
            return f19;
        }
        if (iOrdinal == 3) {
            return f19 * f16;
        }
        if (iOrdinal == 4) {
            f17 = f19 * f16;
            f18 = 2.54f;
        } else if (iOrdinal == 5) {
            f17 = f19 * f16;
            f18 = 25.4f;
        } else if (iOrdinal == 6) {
            f17 = f19 * f16;
            f18 = 72.0f;
        } else {
            if (iOrdinal != 7) {
                return f19;
            }
            f17 = f19 * f16;
            f18 = 6.0f;
        }
        return f17 / f18;
    }

    public float b(f3 f3Var) {
        if (this.f277978e != q2.percent) {
            return d(f3Var);
        }
        b3 b3Var = f3Var.f277800d;
        f0 f0Var = b3Var.f277743g;
        if (f0Var == null) {
            f0Var = b3Var.f277742f;
        }
        float f16 = this.f277977d;
        if (f0Var == null) {
            return f16;
        }
        float f17 = f0Var.f277788c;
        return (f17 == f0Var.f277789d ? f16 * f17 : f16 * ((float) (Math.sqrt((f17 * f17) + (r0 * r0)) / 1.414213562373095d))) / 100.0f;
    }

    public float c(f3 f3Var, float f16) {
        return this.f277978e == q2.percent ? (this.f277977d * f16) / 100.0f : d(f3Var);
    }

    public float d(f3 f3Var) {
        int iOrdinal = this.f277978e.ordinal();
        float f16 = this.f277977d;
        switch (iOrdinal) {
            case 8:
                b3 b3Var = f3Var.f277800d;
                f0 f0Var = b3Var.f277743g;
                if (f0Var == null) {
                    f0Var = b3Var.f277742f;
                }
                if (f0Var != null) {
                    break;
                }
                break;
        }
        return f16;
    }

    public float e(f3 f3Var) {
        if (this.f277978e != q2.percent) {
            return d(f3Var);
        }
        b3 b3Var = f3Var.f277800d;
        f0 f0Var = b3Var.f277743g;
        if (f0Var == null) {
            f0Var = b3Var.f277742f;
        }
        float f16 = this.f277977d;
        return f0Var == null ? f16 : (f16 * f0Var.f277789d) / 100.0f;
    }

    public boolean f() {
        return this.f277977d < 0.0f;
    }

    public boolean g() {
        return this.f277977d == 0.0f;
    }

    public String toString() {
        return String.valueOf(this.f277977d) + this.f277978e;
    }

    public t0(float f16) {
        this.f277977d = f16;
        this.f277978e = q2.px;
    }
}
