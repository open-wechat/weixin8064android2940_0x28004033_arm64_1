package v1;

/* loaded from: classes10.dex */
public final class f implements c {

    /* renamed from: a, reason: collision with root package name */
    public final float f377762a;

    public f(float f16) {
        this.f377762a = f16;
    }

    public int a(int i16, int i17) {
        return fi5.d.b(((i17 - i16) / 2.0f) * (1 + this.f377762a));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.o.b(Float.valueOf(this.f377762a), Float.valueOf(((f) obj).f377762a));
    }

    public int hashCode() {
        return Float.hashCode(this.f377762a);
    }

    public String toString() {
        return "Vertical(bias=" + this.f377762a + ')';
    }
}
