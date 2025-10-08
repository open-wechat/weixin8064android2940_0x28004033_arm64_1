package u0;

/* loaded from: classes12.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f368596a;

    /* renamed from: b, reason: collision with root package name */
    public final v0.j0 f368597b;

    public i1(di5.l slideOffset, v0.j0 animationSpec) {
        kotlin.jvm.internal.o.g(slideOffset, "slideOffset");
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        this.f368596a = slideOffset;
        this.f368597b = animationSpec;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return kotlin.jvm.internal.o.b(this.f368596a, i1Var.f368596a) && kotlin.jvm.internal.o.b(this.f368597b, i1Var.f368597b);
    }

    public int hashCode() {
        return (this.f368596a.hashCode() * 31) + this.f368597b.hashCode();
    }

    public String toString() {
        return "Slide(slideOffset=" + this.f368596a + ", animationSpec=" + this.f368597b + ')';
    }
}
