package v0;

/* loaded from: classes12.dex */
public final class u extends v {

    /* renamed from: a, reason: collision with root package name */
    public float f377620a;

    /* renamed from: b, reason: collision with root package name */
    public float f377621b;

    /* renamed from: c, reason: collision with root package name */
    public float f377622c;

    /* renamed from: d, reason: collision with root package name */
    public float f377623d;

    public u(float f16, float f17, float f18, float f19) {
        super(null);
        this.f377620a = f16;
        this.f377621b = f17;
        this.f377622c = f18;
        this.f377623d = f19;
    }

    @Override // v0.v
    public float a(int i16) {
        if (i16 == 0) {
            return this.f377620a;
        }
        if (i16 == 1) {
            return this.f377621b;
        }
        if (i16 == 2) {
            return this.f377622c;
        }
        if (i16 != 3) {
            return 0.0f;
        }
        return this.f377623d;
    }

    @Override // v0.v
    public int b() {
        return 4;
    }

    @Override // v0.v
    public v c() {
        return new u(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // v0.v
    public void d() {
        this.f377620a = 0.0f;
        this.f377621b = 0.0f;
        this.f377622c = 0.0f;
        this.f377623d = 0.0f;
    }

    @Override // v0.v
    public void e(int i16, float f16) {
        if (i16 == 0) {
            this.f377620a = f16;
            return;
        }
        if (i16 == 1) {
            this.f377621b = f16;
        } else if (i16 == 2) {
            this.f377622c = f16;
        } else {
            if (i16 != 3) {
                return;
            }
            this.f377623d = f16;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (!(uVar.f377620a == this.f377620a)) {
            return false;
        }
        if (!(uVar.f377621b == this.f377621b)) {
            return false;
        }
        if (uVar.f377622c == this.f377622c) {
            return (uVar.f377623d > this.f377623d ? 1 : (uVar.f377623d == this.f377623d ? 0 : -1)) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f377620a) * 31) + Float.hashCode(this.f377621b)) * 31) + Float.hashCode(this.f377622c)) * 31) + Float.hashCode(this.f377623d);
    }

    public String toString() {
        return "AnimationVector4D: v1 = " + this.f377620a + ", v2 = " + this.f377621b + ", v3 = " + this.f377622c + ", v4 = " + this.f377623d;
    }
}
