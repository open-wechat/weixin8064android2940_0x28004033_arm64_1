package u0;

/* loaded from: classes12.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final v1.d f368653a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f368654b;

    /* renamed from: c, reason: collision with root package name */
    public final v0.j0 f368655c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f368656d;

    public r(v1.d alignment, di5.l size, v0.j0 animationSpec, boolean z16) {
        kotlin.jvm.internal.o.g(alignment, "alignment");
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        this.f368653a = alignment;
        this.f368654b = size;
        this.f368655c = animationSpec;
        this.f368656d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f368653a, rVar.f368653a) && kotlin.jvm.internal.o.b(this.f368654b, rVar.f368654b) && kotlin.jvm.internal.o.b(this.f368655c, rVar.f368655c) && this.f368656d == rVar.f368656d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((this.f368653a.hashCode() * 31) + this.f368654b.hashCode()) * 31) + this.f368655c.hashCode()) * 31;
        boolean z16 = this.f368656d;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        return iHashCode + i16;
    }

    public String toString() {
        return "ChangeSize(alignment=" + this.f368653a + ", size=" + this.f368654b + ", animationSpec=" + this.f368655c + ", clip=" + this.f368656d + ')';
    }
}
