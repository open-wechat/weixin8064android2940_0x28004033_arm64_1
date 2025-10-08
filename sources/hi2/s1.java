package hi2;

/* loaded from: classes2.dex */
public final class s1 implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public final e1 f261881a;

    public s1(e1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f261881a = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s1) && kotlin.jvm.internal.o.b(this.f261881a, ((s1) obj).f261881a);
    }

    public int hashCode() {
        return this.f261881a.hashCode();
    }

    public String toString() {
        return "FirstScreenState(data=" + this.f261881a + ')';
    }
}
