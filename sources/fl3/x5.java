package fl3;

/* loaded from: classes.dex */
public final class x5 extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f231519d;

    /* renamed from: e, reason: collision with root package name */
    public final int f231520e;

    /* renamed from: f, reason: collision with root package name */
    public final int f231521f;

    /* renamed from: g, reason: collision with root package name */
    public final String f231522g;

    public x5(String id6, int i16, int i17, String title) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(title, "title");
        this.f231519d = id6;
        this.f231520e = i16;
        this.f231521f = i17;
        this.f231522g = title;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        x5 other = (x5) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this.f231522g, other.f231522g);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        x5 other = (x5) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f231520e, other.f231520e);
    }

    @Override // pb3.d
    public String v() {
        return this.f231519d;
    }
}
