package mv4;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f307340a;

    /* renamed from: b, reason: collision with root package name */
    public final g f307341b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f307342c;

    /* renamed from: d, reason: collision with root package name */
    public g f307343d;

    public b(String path, g range, boolean z16) {
        o.g(path, "path");
        o.g(range, "range");
        this.f307340a = path;
        this.f307341b = range;
        this.f307342c = z16;
        this.f307343d = new g(0L, 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f307340a, bVar.f307340a) && o.b(this.f307341b, bVar.f307341b) && this.f307342c == bVar.f307342c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((this.f307340a.hashCode() * 31) + this.f307341b.hashCode()) * 31;
        boolean z16 = this.f307342c;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        return iHashCode + i16;
    }

    public String toString() {
        return "ItemRan(path=" + this.f307340a + ", range=" + this.f307341b + ", isDeflateCompressed=" + this.f307342c + ')';
    }
}
