package v0;

/* loaded from: classes12.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f377357a;

    /* renamed from: b, reason: collision with root package name */
    public g0 f377358b;

    public a1(Object obj, g0 easing, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            g0 g0Var = i0.f377475a;
            easing = h0.f377467a;
        }
        kotlin.jvm.internal.o.g(easing, "easing");
        this.f377357a = obj;
        this.f377358b = easing;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a1) {
            a1 a1Var = (a1) obj;
            if (kotlin.jvm.internal.o.b(a1Var.f377357a, this.f377357a) && kotlin.jvm.internal.o.b(a1Var.f377358b, this.f377358b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.f377357a;
        return ((obj != null ? obj.hashCode() : 0) * 31) + this.f377358b.hashCode();
    }
}
