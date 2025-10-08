package n4;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public double f308635a;

    /* renamed from: b, reason: collision with root package name */
    public double f308636b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f308637c;

    /* renamed from: d, reason: collision with root package name */
    public double f308638d;

    /* renamed from: e, reason: collision with root package name */
    public double f308639e;

    /* renamed from: f, reason: collision with root package name */
    public double f308640f;

    /* renamed from: g, reason: collision with root package name */
    public double f308641g;

    /* renamed from: h, reason: collision with root package name */
    public double f308642h;

    /* renamed from: i, reason: collision with root package name */
    public double f308643i;

    /* renamed from: j, reason: collision with root package name */
    public final n f308644j;

    public u() {
        this.f308635a = Math.sqrt(1500.0d);
        this.f308636b = 0.5d;
        this.f308637c = false;
        this.f308643i = Double.MAX_VALUE;
        this.f308644j = new n();
    }

    public u a(float f16) {
        if (f16 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f308636b = f16;
        this.f308637c = false;
        return this;
    }

    public u b(float f16) {
        if (f16 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f308635a = Math.sqrt(f16);
        this.f308637c = false;
        return this;
    }

    public n c(double d16, double d17, long j16) {
        double dCos;
        double dPow;
        if (!this.f308637c) {
            if (this.f308643i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d18 = this.f308636b;
            if (d18 > 1.0d) {
                double d19 = this.f308635a;
                this.f308640f = ((-d18) * d19) + (d19 * Math.sqrt((d18 * d18) - 1.0d));
                double d26 = this.f308636b;
                double d27 = this.f308635a;
                this.f308641g = ((-d26) * d27) - (d27 * Math.sqrt((d26 * d26) - 1.0d));
            } else if (d18 >= 0.0d && d18 < 1.0d) {
                this.f308642h = this.f308635a * Math.sqrt(1.0d - (d18 * d18));
            }
            this.f308637c = true;
        }
        double d28 = j16 / 1000.0d;
        double d29 = d16 - this.f308643i;
        double d36 = this.f308636b;
        if (d36 > 1.0d) {
            double d37 = this.f308641g;
            double d38 = this.f308640f;
            double d39 = d29 - (((d37 * d29) - d17) / (d37 - d38));
            double d46 = ((d29 * d37) - d17) / (d37 - d38);
            dPow = (Math.pow(2.718281828459045d, d37 * d28) * d39) + (Math.pow(2.718281828459045d, this.f308640f * d28) * d46);
            double d47 = this.f308641g;
            double dPow2 = d39 * d47 * Math.pow(2.718281828459045d, d47 * d28);
            double d48 = this.f308640f;
            dCos = dPow2 + (d46 * d48 * Math.pow(2.718281828459045d, d48 * d28));
        } else if (d36 == 1.0d) {
            double d49 = this.f308635a;
            double d56 = d17 + (d49 * d29);
            double d57 = d29 + (d56 * d28);
            dPow = Math.pow(2.718281828459045d, (-d49) * d28) * d57;
            double dPow3 = d57 * Math.pow(2.718281828459045d, (-this.f308635a) * d28);
            double d58 = this.f308635a;
            dCos = (d56 * Math.pow(2.718281828459045d, (-d58) * d28)) + (dPow3 * (-d58));
        } else {
            double d59 = 1.0d / this.f308642h;
            double d66 = this.f308635a;
            double d67 = d59 * ((d36 * d66 * d29) + d17);
            double dPow4 = Math.pow(2.718281828459045d, (-d36) * d66 * d28) * ((Math.cos(this.f308642h * d28) * d29) + (Math.sin(this.f308642h * d28) * d67));
            double d68 = this.f308635a;
            double d69 = this.f308636b;
            double d76 = (-d68) * dPow4 * d69;
            double dPow5 = Math.pow(2.718281828459045d, (-d69) * d68 * d28);
            double d77 = this.f308642h;
            double dSin = (-d77) * d29 * Math.sin(d77 * d28);
            double d78 = this.f308642h;
            dCos = d76 + (dPow5 * (dSin + (d67 * d78 * Math.cos(d78 * d28))));
            dPow = dPow4;
        }
        float f16 = (float) (dPow + this.f308643i);
        n nVar = this.f308644j;
        nVar.f308613a = f16;
        nVar.f308614b = (float) dCos;
        return nVar;
    }

    public u(float f16) {
        this.f308635a = Math.sqrt(1500.0d);
        this.f308636b = 0.5d;
        this.f308637c = false;
        this.f308644j = new n();
        this.f308643i = f16;
    }
}
