package od2;

/* loaded from: classes9.dex */
public final class x6 {

    /* renamed from: a, reason: collision with root package name */
    public final w6 f318694a;

    /* renamed from: b, reason: collision with root package name */
    public final x4 f318695b;

    public x6(w6 type, x4 x4Var) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f318694a = type;
        this.f318695b = x4Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6)) {
            return false;
        }
        x6 x6Var = (x6) obj;
        return this.f318694a == x6Var.f318694a && kotlin.jvm.internal.o.b(this.f318695b, x6Var.f318695b);
    }

    public int hashCode() {
        int iHashCode = this.f318694a.hashCode() * 31;
        x4 x4Var = this.f318695b;
        return iHashCode + (x4Var == null ? 0 : x4Var.hashCode());
    }

    public String toString() {
        return "RequestSongListItem(type=" + this.f318694a + ", song=" + this.f318695b + ')';
    }
}
