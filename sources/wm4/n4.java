package wm4;

/* loaded from: classes5.dex */
public final class n4 {

    /* renamed from: a, reason: collision with root package name */
    public final String f393868a;

    /* renamed from: b, reason: collision with root package name */
    public final String f393869b;

    /* renamed from: c, reason: collision with root package name */
    public final int f393870c;

    /* renamed from: d, reason: collision with root package name */
    public final String f393871d;

    public n4(String id6, String driver, int i16, String resourcePath) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(driver, "driver");
        kotlin.jvm.internal.o.g(resourcePath, "resourcePath");
        this.f393868a = id6;
        this.f393869b = driver;
        this.f393870c = i16;
        this.f393871d = resourcePath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) obj;
        return kotlin.jvm.internal.o.b(this.f393868a, n4Var.f393868a) && kotlin.jvm.internal.o.b(this.f393869b, n4Var.f393869b) && this.f393870c == n4Var.f393870c && kotlin.jvm.internal.o.b(this.f393871d, n4Var.f393871d);
    }

    public int hashCode() {
        return (((((this.f393868a.hashCode() * 31) + this.f393869b.hashCode()) * 31) + Integer.hashCode(this.f393870c)) * 31) + this.f393871d.hashCode();
    }

    public String toString() {
        return "XEffectConfigV2(id=" + this.f393868a + ", driver=" + this.f393869b + ", value=" + this.f393870c + ", resourcePath=" + this.f393871d + ')';
    }
}
