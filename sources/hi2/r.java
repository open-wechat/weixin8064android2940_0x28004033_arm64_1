package hi2;

/* loaded from: classes2.dex */
public final class r implements x {

    /* renamed from: a, reason: collision with root package name */
    public final e1 f261876a;

    public r(e1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f261876a = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && kotlin.jvm.internal.o.b(this.f261876a, ((r) obj).f261876a);
    }

    public int hashCode() {
        return this.f261876a.hashCode();
    }

    public String toString() {
        return "FirstScreenEvent(data=" + this.f261876a + ')';
    }
}
