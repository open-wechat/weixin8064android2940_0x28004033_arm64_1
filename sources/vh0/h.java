package vh0;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f381700a;

    public h(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f381700a = name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.o.b(this.f381700a, ((h) obj).f381700a);
    }

    public int hashCode() {
        return this.f381700a.hashCode();
    }

    public String toString() {
        return "LiveRoomJumpInfo(name=" + this.f381700a + ')';
    }
}
