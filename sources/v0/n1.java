package v0;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public float f377539a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f377541c;

    /* renamed from: d, reason: collision with root package name */
    public double f377542d;

    /* renamed from: e, reason: collision with root package name */
    public double f377543e;

    /* renamed from: f, reason: collision with root package name */
    public double f377544f;

    /* renamed from: b, reason: collision with root package name */
    public double f377540b = Math.sqrt(50.0d);

    /* renamed from: g, reason: collision with root package name */
    public float f377545g = 1.0f;

    public n1(float f16) {
        this.f377539a = f16;
    }

    public final long a(float f16, float f17, long j16) {
        double dCos;
        double dExp;
        if (!this.f377541c) {
            if (this.f377539a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f18 = this.f377545g;
            double d16 = f18;
            double d17 = d16 * d16;
            if (f18 > 1.0f) {
                double d18 = this.f377540b;
                double d19 = d17 - 1;
                this.f377542d = ((-f18) * d18) + (d18 * Math.sqrt(d19));
                double d26 = -this.f377545g;
                double d27 = this.f377540b;
                this.f377543e = (d26 * d27) - (d27 * Math.sqrt(d19));
            } else if (f18 >= 0.0f && f18 < 1.0f) {
                this.f377544f = this.f377540b * Math.sqrt(1 - d17);
            }
            this.f377541c = true;
        }
        float f19 = f16 - this.f377539a;
        double d28 = j16 / 1000.0d;
        float f26 = this.f377545g;
        if (f26 > 1.0f) {
            double d29 = f19;
            double d36 = this.f377543e;
            double d37 = f17;
            double d38 = this.f377542d;
            double d39 = d29 - (((d36 * d29) - d37) / (d36 - d38));
            double d46 = ((d29 * d36) - d37) / (d36 - d38);
            dExp = (Math.exp(d36 * d28) * d39) + (Math.exp(this.f377542d * d28) * d46);
            double d47 = this.f377543e;
            double dExp2 = d39 * d47 * Math.exp(d47 * d28);
            double d48 = this.f377542d;
            dCos = dExp2 + (d46 * d48 * Math.exp(d48 * d28));
        } else {
            if (f26 == 1.0f) {
                double d49 = this.f377540b;
                double d56 = f19;
                double d57 = f17 + (d49 * d56);
                double d58 = d56 + (d57 * d28);
                double dExp3 = Math.exp((-d49) * d28) * d58;
                double dExp4 = d58 * Math.exp((-this.f377540b) * d28);
                double d59 = this.f377540b;
                dExp = dExp3;
                dCos = (dExp4 * (-d59)) + (d57 * Math.exp((-d59) * d28));
            } else {
                double d66 = 1 / this.f377544f;
                double d67 = this.f377540b;
                double d68 = f19;
                double d69 = d66 * ((f26 * d67 * d68) + f17);
                double dExp5 = Math.exp((-f26) * d67 * d28) * ((Math.cos(this.f377544f * d28) * d68) + (Math.sin(this.f377544f * d28) * d69));
                double d76 = this.f377540b;
                double d77 = (-d76) * dExp5 * this.f377545g;
                double dExp6 = Math.exp((-r5) * d76 * d28);
                double d78 = this.f377544f;
                double dSin = (-d78) * d68 * Math.sin(d78 * d28);
                double d79 = this.f377544f;
                dCos = d77 + (dExp6 * (dSin + (d69 * d79 * Math.cos(d79 * d28))));
                dExp = dExp5;
            }
        }
        return (Float.floatToIntBits((float) dCos) & KeyboardMap.kValueMask) | (Float.floatToIntBits((float) (dExp + this.f377539a)) << 32);
    }
}
