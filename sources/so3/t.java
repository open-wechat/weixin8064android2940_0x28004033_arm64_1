package so3;

/* loaded from: classes5.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f357759a;

    /* renamed from: b, reason: collision with root package name */
    public final int f357760b;

    /* renamed from: c, reason: collision with root package name */
    public final qo3.p f357761c;

    public t(String id6, int i16, qo3.p listener) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f357759a = id6;
        this.f357760b = i16;
        this.f357761c = listener;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(this.f357759a, tVar.f357759a) && this.f357760b == tVar.f357760b && kotlin.jvm.internal.o.b(this.f357761c, tVar.f357761c);
    }

    public int hashCode() {
        return (((this.f357759a.hashCode() * 31) + Integer.hashCode(this.f357760b)) * 31) + this.f357761c.hashCode();
    }

    public String toString() {
        return "RecoveryData(id=" + this.f357759a + ", type=" + this.f357760b + ", listener=" + this.f357761c + ')';
    }
}
