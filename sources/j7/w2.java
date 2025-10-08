package j7;

/* loaded from: classes14.dex */
public class w2 {

    /* renamed from: a, reason: collision with root package name */
    public final float f278025a;

    /* renamed from: b, reason: collision with root package name */
    public final float f278026b;

    /* renamed from: c, reason: collision with root package name */
    public float f278027c;

    /* renamed from: d, reason: collision with root package name */
    public float f278028d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f278029e = false;

    public w2(f3 f3Var, float f16, float f17, float f18, float f19) {
        this.f278027c = 0.0f;
        this.f278028d = 0.0f;
        this.f278025a = f16;
        this.f278026b = f17;
        double dSqrt = Math.sqrt((f18 * f18) + (f19 * f19));
        if (dSqrt != 0.0d) {
            this.f278027c = (float) (f18 / dSqrt);
            this.f278028d = (float) (f19 / dSqrt);
        }
    }

    public void a(float f16, float f17) {
        float f18 = f16 - this.f278025a;
        float f19 = f17 - this.f278026b;
        double dSqrt = Math.sqrt((f18 * f18) + (f19 * f19));
        if (dSqrt != 0.0d) {
            f18 = (float) (f18 / dSqrt);
            f19 = (float) (f19 / dSqrt);
        }
        float f26 = this.f278027c;
        if (f18 != (-f26) || f19 != (-this.f278028d)) {
            this.f278027c = f26 + f18;
            this.f278028d += f19;
        } else {
            this.f278029e = true;
            this.f278027c = -f19;
            this.f278028d = f18;
        }
    }

    public void b(w2 w2Var) {
        float f16 = w2Var.f278027c;
        float f17 = this.f278027c;
        if (f16 == (-f17)) {
            float f18 = w2Var.f278028d;
            if (f18 == (-this.f278028d)) {
                this.f278029e = true;
                this.f278027c = -f18;
                this.f278028d = w2Var.f278027c;
                return;
            }
        }
        this.f278027c = f17 + f16;
        this.f278028d += w2Var.f278028d;
    }

    public String toString() {
        return "(" + this.f278025a + "," + this.f278026b + " " + this.f278027c + "," + this.f278028d + ")";
    }
}
