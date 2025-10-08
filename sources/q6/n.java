package q6;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class n extends f {

    /* renamed from: a, reason: collision with root package name */
    public final bm5.m f333454a;

    /* renamed from: b, reason: collision with root package name */
    public final String f333455b;

    /* renamed from: c, reason: collision with root package name */
    public final o6.d f333456c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(bm5.m source, String str, o6.d dataSource) {
        super(null);
        o.g(source, "source");
        o.g(dataSource, "dataSource");
        this.f333454a = source;
        this.f333455b = str;
        this.f333456c = dataSource;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return o.b(this.f333454a, nVar.f333454a) && o.b(this.f333455b, nVar.f333455b) && this.f333456c == nVar.f333456c;
    }

    public int hashCode() {
        int iHashCode = this.f333454a.hashCode() * 31;
        String str = this.f333455b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f333456c.hashCode();
    }

    public String toString() {
        return "SourceResult(source=" + this.f333454a + ", mimeType=" + ((Object) this.f333455b) + ", dataSource=" + this.f333456c + ')';
    }
}
