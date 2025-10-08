package t1;

/* loaded from: classes12.dex */
public final class f0 extends a1 {

    /* renamed from: c, reason: collision with root package name */
    public l1.e f360138c;

    /* renamed from: d, reason: collision with root package name */
    public int f360139d;

    public f0(l1.e list) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f360138c = list;
    }

    @Override // t1.a1
    public void a(a1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        synchronized (j0.f360150a) {
            this.f360138c = ((f0) value).f360138c;
            this.f360139d = ((f0) value).f360139d;
        }
    }

    @Override // t1.a1
    public a1 b() {
        return new f0(this.f360138c);
    }

    public final void c(l1.e eVar) {
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        this.f360138c = eVar;
    }
}
