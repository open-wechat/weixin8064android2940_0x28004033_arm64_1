package w2;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f388459a;

    /* renamed from: b, reason: collision with root package name */
    public final int f388460b;

    /* renamed from: c, reason: collision with root package name */
    public int f388461c;

    /* renamed from: d, reason: collision with root package name */
    public final String f388462d;

    public a(Object obj, int i16, int i17, String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f388459a = obj;
        this.f388460b = i16;
        this.f388461c = i17;
        this.f388462d = tag;
    }

    public final c a(int i16) {
        int i17 = this.f388461c;
        if (i17 != Integer.MIN_VALUE) {
            i16 = i17;
        }
        if (i16 != Integer.MIN_VALUE) {
            return new c(this.f388459a, this.f388460b, i16, this.f388462d);
        }
        throw new IllegalStateException("Item.end should be set first".toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f388459a, aVar.f388459a) && this.f388460b == aVar.f388460b && this.f388461c == aVar.f388461c && kotlin.jvm.internal.o.b(this.f388462d, aVar.f388462d);
    }

    public int hashCode() {
        Object obj = this.f388459a;
        return ((((((obj == null ? 0 : obj.hashCode()) * 31) + Integer.hashCode(this.f388460b)) * 31) + Integer.hashCode(this.f388461c)) * 31) + this.f388462d.hashCode();
    }

    public String toString() {
        return "MutableRange(item=" + this.f388459a + ", start=" + this.f388460b + ", end=" + this.f388461c + ", tag=" + this.f388462d + ')';
    }

    public /* synthetic */ a(Object obj, int i16, int i17, String str, int i18, kotlin.jvm.internal.i iVar) {
        this(obj, i16, (i18 & 4) != 0 ? Integer.MIN_VALUE : i17, (i18 & 8) != 0 ? "" : str);
    }
}
