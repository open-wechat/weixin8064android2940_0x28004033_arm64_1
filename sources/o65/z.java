package o65;

/* loaded from: classes13.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f316992a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f316993b;

    /* renamed from: c, reason: collision with root package name */
    public final b0 f316994c;

    public z(String key, a0 data, b0 b0Var) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(data, "data");
        this.f316992a = key;
        this.f316993b = data;
        this.f316994c = b0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.o.b(this.f316992a, zVar.f316992a) && kotlin.jvm.internal.o.b(this.f316993b, zVar.f316993b) && kotlin.jvm.internal.o.b(this.f316994c, zVar.f316994c);
    }

    public int hashCode() {
        int iHashCode = ((this.f316992a.hashCode() * 31) + this.f316993b.hashCode()) * 31;
        b0 b0Var = this.f316994c;
        return iHashCode + (b0Var == null ? 0 : b0Var.hashCode());
    }

    public String toString() {
        return "EffectInputTexture(key=" + this.f316992a + ", data=" + this.f316993b + ", animate=" + this.f316994c + ')';
    }
}
