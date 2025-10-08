package hi2;

/* loaded from: classes2.dex */
public final class t1 implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public final e1 f261887a;

    public t1(e1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f261887a = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t1) && kotlin.jvm.internal.o.b(this.f261887a, ((t1) obj).f261887a);
    }

    public int hashCode() {
        return this.f261887a.hashCode();
    }

    public String toString() {
        return "LoadedMoreState(data=" + this.f261887a + ')';
    }
}
