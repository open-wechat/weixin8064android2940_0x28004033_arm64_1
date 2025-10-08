package m2;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final List f302005a;

    /* renamed from: b, reason: collision with root package name */
    public final float f302006b;

    public c(List coefficients, float f16) {
        o.g(coefficients, "coefficients");
        this.f302005a = coefficients;
        this.f302006b = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f302005a, cVar.f302005a) && o.b(Float.valueOf(this.f302006b), Float.valueOf(cVar.f302006b));
    }

    public int hashCode() {
        return (this.f302005a.hashCode() * 31) + Float.hashCode(this.f302006b);
    }

    public String toString() {
        return "PolynomialFit(coefficients=" + this.f302005a + ", confidence=" + this.f302006b + ')';
    }
}
