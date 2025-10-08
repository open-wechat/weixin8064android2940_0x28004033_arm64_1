package gk5;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.b f247981a;

    /* renamed from: b, reason: collision with root package name */
    public final i f247982b;

    public k(sj5.b classId, i iVar) {
        kotlin.jvm.internal.o.g(classId, "classId");
        this.f247981a = classId;
        this.f247982b = iVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            if (kotlin.jvm.internal.o.b(this.f247981a, ((k) obj).f247981a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f247981a.hashCode();
    }
}
