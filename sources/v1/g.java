package v1;

/* loaded from: classes12.dex */
public final class g implements d {

    /* renamed from: b, reason: collision with root package name */
    public final float f377763b;

    /* renamed from: c, reason: collision with root package name */
    public final float f377764c;

    public g(float f16, float f17) {
        this.f377763b = f16;
        this.f377764c = f17;
    }

    public long a(long j16, long j17, i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        float f16 = (((int) (j17 >> 32)) - ((int) (j16 >> 32))) / 2.0f;
        float fB = (i3.q.b(j17) - i3.q.b(j16)) / 2.0f;
        i3.s sVar = i3.s.Ltr;
        float f17 = this.f377763b;
        if (layoutDirection != sVar) {
            f17 *= -1;
        }
        float f18 = 1;
        return i3.n.a(fi5.d.b(f16 * (f17 + f18)), fi5.d.b(fB * (f18 + this.f377764c)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f377763b), Float.valueOf(gVar.f377763b)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f377764c), Float.valueOf(gVar.f377764c));
    }

    public int hashCode() {
        return (Float.hashCode(this.f377763b) * 31) + Float.hashCode(this.f377764c);
    }

    public String toString() {
        return "BiasAlignment(horizontalBias=" + this.f377763b + ", verticalBias=" + this.f377764c + ')';
    }
}
