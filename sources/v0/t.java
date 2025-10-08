package v0;

/* loaded from: classes12.dex */
public final class t extends v {

    /* renamed from: a, reason: collision with root package name */
    public float f377613a;

    /* renamed from: b, reason: collision with root package name */
    public float f377614b;

    public t(float f16, float f17) {
        super(null);
        this.f377613a = f16;
        this.f377614b = f17;
    }

    @Override // v0.v
    public float a(int i16) {
        if (i16 == 0) {
            return this.f377613a;
        }
        if (i16 != 1) {
            return 0.0f;
        }
        return this.f377614b;
    }

    @Override // v0.v
    public int b() {
        return 2;
    }

    @Override // v0.v
    public v c() {
        return new t(0.0f, 0.0f);
    }

    @Override // v0.v
    public void d() {
        this.f377613a = 0.0f;
        this.f377614b = 0.0f;
    }

    @Override // v0.v
    public void e(int i16, float f16) {
        if (i16 == 0) {
            this.f377613a = f16;
        } else {
            if (i16 != 1) {
                return;
            }
            this.f377614b = f16;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (tVar.f377613a == this.f377613a) {
            return (tVar.f377614b > this.f377614b ? 1 : (tVar.f377614b == this.f377614b ? 0 : -1)) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (Float.hashCode(this.f377613a) * 31) + Float.hashCode(this.f377614b);
    }

    public String toString() {
        return "AnimationVector2D: v1 = " + this.f377613a + ", v2 = " + this.f377614b;
    }
}
