package e2;

/* loaded from: classes12.dex */
public final class p extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217924c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217925d;

    public p(float f16, float f17) {
        super(false, true, 1, null);
        this.f217924c = f16;
        this.f217925d = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217924c), Float.valueOf(pVar.f217924c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217925d), Float.valueOf(pVar.f217925d));
    }

    public int hashCode() {
        return (Float.hashCode(this.f217924c) * 31) + Float.hashCode(this.f217925d);
    }

    public String toString() {
        return "ReflectiveQuadTo(x=" + this.f217924c + ", y=" + this.f217925d + ')';
    }
}
