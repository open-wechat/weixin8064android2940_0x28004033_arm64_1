package u15;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f368991a;

    /* renamed from: b, reason: collision with root package name */
    public final long f368992b;

    public p(String soName, long j16) {
        kotlin.jvm.internal.o.g(soName, "soName");
        this.f368991a = soName;
        this.f368992b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f368991a, pVar.f368991a) && this.f368992b == pVar.f368992b;
    }

    public int hashCode() {
        return (this.f368991a.hashCode() * 31) + Long.hashCode(this.f368992b);
    }

    public String toString() {
        return "MemoryHookInfo(soName=" + this.f368991a + ", soSize=" + this.f368992b + ')';
    }
}
