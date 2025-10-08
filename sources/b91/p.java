package b91;

/* loaded from: classes5.dex */
public final class p extends r {

    /* renamed from: a, reason: collision with root package name */
    public final String f13211a;

    public p(String str) {
        super(null);
        this.f13211a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && kotlin.jvm.internal.o.b(this.f13211a, ((p) obj).f13211a);
    }

    public int hashCode() {
        String str = this.f13211a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "NetworkError(message=" + this.f13211a + ')';
    }
}
