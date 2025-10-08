package e2;

/* loaded from: classes6.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public float f217758a;

    /* renamed from: b, reason: collision with root package name */
    public float f217759b;

    public b0(float f16, float f17, int i16, kotlin.jvm.internal.i iVar) {
        f16 = (i16 & 1) != 0 ? 0.0f : f16;
        f17 = (i16 & 2) != 0 ? 0.0f : f17;
        this.f217758a = f16;
        this.f217759b = f17;
    }

    public final void a() {
        this.f217758a = 0.0f;
        this.f217759b = 0.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217758a), Float.valueOf(b0Var.f217758a)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217759b), Float.valueOf(b0Var.f217759b));
    }

    public int hashCode() {
        return (Float.hashCode(this.f217758a) * 31) + Float.hashCode(this.f217759b);
    }

    public String toString() {
        return "PathPoint(x=" + this.f217758a + ", y=" + this.f217759b + ')';
    }
}
