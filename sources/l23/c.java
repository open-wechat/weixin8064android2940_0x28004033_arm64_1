package l23;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f295321a;

    /* renamed from: b, reason: collision with root package name */
    public final b f295322b;

    public c(String pathInDataPath, b debugStrategy) {
        kotlin.jvm.internal.o.g(pathInDataPath, "pathInDataPath");
        kotlin.jvm.internal.o.g(debugStrategy, "debugStrategy");
        this.f295321a = pathInDataPath;
        this.f295322b = debugStrategy;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f295321a, cVar.f295321a) && this.f295322b == cVar.f295322b;
    }

    public int hashCode() {
        return (this.f295321a.hashCode() * 31) + this.f295322b.hashCode();
    }

    public String toString() {
        return "LocalDebugConfig(pathInDataPath=" + this.f295321a + ", debugStrategy=" + this.f295322b + ')';
    }
}
