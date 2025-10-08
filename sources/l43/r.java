package l43;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final k f295711a;

    /* renamed from: b, reason: collision with root package name */
    public final int f295712b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f295713c;

    public r(k data, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f295711a = data;
        this.f295712b = i16;
        this.f295713c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f295711a, rVar.f295711a) && this.f295712b == rVar.f295712b && this.f295713c == rVar.f295713c;
    }

    public int hashCode() {
        return (((this.f295711a.hashCode() * 31) + Integer.hashCode(this.f295712b)) * 31) + Boolean.hashCode(this.f295713c);
    }

    public String toString() {
        return "MediaBindContext(data=" + this.f295711a + ", position=" + this.f295712b + ", anchored=" + this.f295713c + ')';
    }
}
