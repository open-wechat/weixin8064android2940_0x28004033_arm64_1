package wk5;

/* loaded from: classes5.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final String f393295a;

    /* renamed from: b, reason: collision with root package name */
    public final ji5.k f393296b;

    public k(String value, ji5.k range) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(range, "range");
        this.f393295a = value;
        this.f393296b = range;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f393295a, kVar.f393295a) && kotlin.jvm.internal.o.b(this.f393296b, kVar.f393296b);
    }

    public int hashCode() {
        return (this.f393295a.hashCode() * 31) + this.f393296b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f393295a + ", range=" + this.f393296b + ')';
    }
}
