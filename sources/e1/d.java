package e1;

import kotlin.jvm.internal.o;
import z1.k;

/* loaded from: classes12.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final float f217668a;

    public d(float f16) {
        this.f217668a = f16;
        if (f16 < 0.0f || f16 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // e1.b
    public float a(long j16, i3.f density) {
        o.g(density, "density");
        return k.c(j16) * (this.f217668a / 100.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && o.b(Float.valueOf(this.f217668a), Float.valueOf(((d) obj).f217668a));
    }

    public int hashCode() {
        return Float.hashCode(this.f217668a);
    }

    public String toString() {
        return "CornerSize(size = " + this.f217668a + "%)";
    }
}
