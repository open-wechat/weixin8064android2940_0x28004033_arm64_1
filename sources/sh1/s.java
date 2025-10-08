package sh1;

/* loaded from: classes7.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f356378a;

    /* renamed from: b, reason: collision with root package name */
    public final long f356379b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f356380c;

    public s(String username, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f356378a = username;
        this.f356379b = j16;
        this.f356380c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.o.b(this.f356378a, sVar.f356378a) && this.f356379b == sVar.f356379b && this.f356380c == sVar.f356380c;
    }

    public int hashCode() {
        return (((this.f356378a.hashCode() * 31) + Long.hashCode(this.f356379b)) * 31) + Boolean.hashCode(this.f356380c);
    }

    public String toString() {
        return "ConvInfo(username=" + this.f356378a + ", size=" + this.f356379b + ", isSelected=" + this.f356380c + ')';
    }
}
