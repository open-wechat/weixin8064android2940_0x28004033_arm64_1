package x25;

/* loaded from: classes.dex */
public final class r0 extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final s25.j f419632b;

    /* renamed from: c, reason: collision with root package name */
    public final int f419633c;

    /* renamed from: d, reason: collision with root package name */
    public final int f419634d;

    public r0(s25.j item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f419632b = item;
        this.f419633c = i16;
        this.f419634d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return kotlin.jvm.internal.o.b(this.f419632b, r0Var.f419632b) && this.f419633c == r0Var.f419633c && this.f419634d == r0Var.f419634d;
    }

    public int hashCode() {
        return (((this.f419632b.hashCode() * 31) + Integer.hashCode(this.f419633c)) * 31) + Integer.hashCode(this.f419634d);
    }

    public String toString() {
        return "SelectUserAction(item=" + this.f419632b + ", position=" + this.f419633c + ", from=" + this.f419634d + ')';
    }
}
