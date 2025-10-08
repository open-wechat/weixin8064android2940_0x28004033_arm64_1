package db5;

/* loaded from: classes14.dex */
public final class i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final i0 f209869c;

    /* renamed from: a, reason: collision with root package name */
    public final v f209870a;

    /* renamed from: b, reason: collision with root package name */
    public final v f209871b;

    static {
        v vVar = v.f209890g;
        f209869c = new i0(vVar, vVar);
    }

    public i0(v horizontal, v vertical) {
        kotlin.jvm.internal.o.g(horizontal, "horizontal");
        kotlin.jvm.internal.o.g(vertical, "vertical");
        this.f209870a = horizontal;
        this.f209871b = vertical;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f209870a == i0Var.f209870a && this.f209871b == i0Var.f209871b;
    }

    public int hashCode() {
        return (this.f209870a.hashCode() * 31) + this.f209871b.hashCode();
    }

    public String toString() {
        return "ScrollEdge(horizontal=" + this.f209870a + ", vertical=" + this.f209871b + ')';
    }
}
