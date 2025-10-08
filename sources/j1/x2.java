package j1;

/* loaded from: classes.dex */
public final class x2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f275845a;

    public x2(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f275845a = key;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x2) && kotlin.jvm.internal.o.b(this.f275845a, ((x2) obj).f275845a);
    }

    public int hashCode() {
        return this.f275845a.hashCode();
    }

    public String toString() {
        return "OpaqueKey(key=" + this.f275845a + ')';
    }
}
