package hi2;

/* loaded from: classes2.dex */
public final class u1 implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public final e1 f261891a;

    public u1(e1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f261891a = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u1) && kotlin.jvm.internal.o.b(this.f261891a, ((u1) obj).f261891a);
    }

    public int hashCode() {
        return this.f261891a.hashCode();
    }

    public String toString() {
        return "RefreshedState(data=" + this.f261891a + ')';
    }
}
