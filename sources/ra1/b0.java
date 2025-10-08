package ra1;

/* loaded from: classes3.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f343720a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f343721b;

    public b0(y0 type, boolean z16) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f343720a = type;
        this.f343721b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f343720a == b0Var.f343720a && this.f343721b == b0Var.f343721b;
    }

    public int hashCode() {
        return (this.f343720a.hashCode() * 31) + Boolean.hashCode(this.f343721b);
    }

    public String toString() {
        return "EnhanceState(type=" + this.f343720a + ", hidden=" + this.f343721b + ')';
    }
}
