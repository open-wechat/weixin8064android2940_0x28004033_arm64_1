package gj5;

/* loaded from: classes14.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.g f247636a;

    /* renamed from: b, reason: collision with root package name */
    public final jj5.g f247637b;

    public j0(sj5.g name, jj5.g gVar) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f247636a = name;
        this.f247637b = gVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j0) {
            if (kotlin.jvm.internal.o.b(this.f247636a, ((j0) obj).f247636a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f247636a.hashCode();
    }
}
