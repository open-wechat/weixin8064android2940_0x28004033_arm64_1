package v1;

/* loaded from: classes10.dex */
public final class e implements b {

    /* renamed from: a, reason: collision with root package name */
    public final float f377761a;

    public e(float f16) {
        this.f377761a = f16;
    }

    public int a(int i16, int i17, i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        float f16 = (i17 - i16) / 2.0f;
        i3.s sVar = i3.s.Ltr;
        float f17 = this.f377761a;
        if (layoutDirection != sVar) {
            f17 *= -1;
        }
        return fi5.d.b(f16 * (1 + f17));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.o.b(Float.valueOf(this.f377761a), Float.valueOf(((e) obj).f377761a));
    }

    public int hashCode() {
        return Float.hashCode(this.f377761a);
    }

    public String toString() {
        return "Horizontal(bias=" + this.f377761a + ')';
    }
}
