package ml3;

/* loaded from: classes.dex */
public final class h extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f305796d;

    /* renamed from: e, reason: collision with root package name */
    public final int f305797e;

    /* renamed from: f, reason: collision with root package name */
    public final String f305798f;

    public h(String id6, int i16, String log) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(log, "log");
        this.f305796d = id6;
        this.f305797e = i16;
        this.f305798f = log;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        h other = (h) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this.f305798f, other.f305798f);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        h other = (h) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f305797e, other.f305797e);
    }

    @Override // pb3.d
    public String v() {
        return this.f305796d;
    }
}
