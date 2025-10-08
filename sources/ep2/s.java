package ep2;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f223002a;

    public s(String webUrl) {
        kotlin.jvm.internal.o.g(webUrl, "webUrl");
        this.f223002a = webUrl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && kotlin.jvm.internal.o.b(this.f223002a, ((s) obj).f223002a);
    }

    public int hashCode() {
        return this.f223002a.hashCode();
    }

    public String toString() {
        return "DebugInfo(webUrl=" + this.f223002a + ')';
    }
}
