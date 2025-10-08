package ox;

/* loaded from: classes.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f322817a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f322818b;

    public z1(boolean z16, boolean z17) {
        this.f322817a = z16;
        this.f322818b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return this.f322817a == z1Var.f322817a && this.f322818b == z1Var.f322818b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f322817a) * 31) + Boolean.hashCode(this.f322818b);
    }

    public String toString() {
        return "ActionHandlerConfig(needInMMProcess=" + this.f322817a + ", needUIContext=" + this.f322818b + ')';
    }
}
