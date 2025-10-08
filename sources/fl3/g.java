package fl3;

/* loaded from: classes.dex */
public final class g extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f231364d;

    /* renamed from: e, reason: collision with root package name */
    public final String f231365e;

    public g(int i16, String title) {
        kotlin.jvm.internal.o.g(title, "title");
        this.f231364d = i16;
        this.f231365e = title;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        g other = (g) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this.f231365e, other.f231365e);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        g other = (g) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f231364d, other.f231364d);
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(this.f231364d);
    }
}
