package va5;

/* loaded from: classes5.dex */
public final class b implements f {

    /* renamed from: a, reason: collision with root package name */
    public final String f380699a;

    /* renamed from: b, reason: collision with root package name */
    public final String f380700b;

    public b(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f380699a = path;
        this.f380700b = "file://" + path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f380699a, ((b) obj).f380699a);
    }

    public int hashCode() {
        return this.f380699a.hashCode();
    }

    public String toString() {
        return "FileImageSource('" + this.f380699a + "')";
    }
}
