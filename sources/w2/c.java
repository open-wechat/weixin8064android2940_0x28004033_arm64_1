package w2;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f388472a;

    /* renamed from: b, reason: collision with root package name */
    public final int f388473b;

    /* renamed from: c, reason: collision with root package name */
    public final int f388474c;

    /* renamed from: d, reason: collision with root package name */
    public final String f388475d;

    public c(Object obj, int i16, int i17, String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f388472a = obj;
        this.f388473b = i16;
        this.f388474c = i17;
        this.f388475d = tag;
        if (!(i16 <= i17)) {
            throw new IllegalArgumentException("Reversed range is not supported".toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f388472a, cVar.f388472a) && this.f388473b == cVar.f388473b && this.f388474c == cVar.f388474c && kotlin.jvm.internal.o.b(this.f388475d, cVar.f388475d);
    }

    public int hashCode() {
        Object obj = this.f388472a;
        return ((((((obj == null ? 0 : obj.hashCode()) * 31) + Integer.hashCode(this.f388473b)) * 31) + Integer.hashCode(this.f388474c)) * 31) + this.f388475d.hashCode();
    }

    public String toString() {
        return "Range(item=" + this.f388472a + ", start=" + this.f388473b + ", end=" + this.f388474c + ", tag=" + this.f388475d + ')';
    }

    public c(Object obj, int i16, int i17) {
        this(obj, i16, i17, "");
    }
}
