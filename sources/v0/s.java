package v0;

/* loaded from: classes12.dex */
public final class s extends v {

    /* renamed from: a, reason: collision with root package name */
    public float f377602a;

    public s(float f16) {
        super(null);
        this.f377602a = f16;
    }

    @Override // v0.v
    public float a(int i16) {
        if (i16 == 0) {
            return this.f377602a;
        }
        return 0.0f;
    }

    @Override // v0.v
    public int b() {
        return 1;
    }

    @Override // v0.v
    public v c() {
        return new s(0.0f);
    }

    @Override // v0.v
    public void d() {
        this.f377602a = 0.0f;
    }

    @Override // v0.v
    public void e(int i16, float f16) {
        if (i16 == 0) {
            this.f377602a = f16;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof s) {
            return (((s) obj).f377602a > this.f377602a ? 1 : (((s) obj).f377602a == this.f377602a ? 0 : -1)) == 0;
        }
        return false;
    }

    public int hashCode() {
        return Float.hashCode(this.f377602a);
    }

    public String toString() {
        return "AnimationVector1D: value = " + this.f377602a;
    }
}
