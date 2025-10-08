package t1;

/* loaded from: classes12.dex */
public final class k0 extends a1 {

    /* renamed from: c, reason: collision with root package name */
    public l1.f f360152c;

    /* renamed from: d, reason: collision with root package name */
    public int f360153d;

    public k0(l1.f map) {
        kotlin.jvm.internal.o.g(map, "map");
        this.f360152c = map;
    }

    @Override // t1.a1
    public void a(a1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        k0 k0Var = (k0) value;
        synchronized (m0.f360163a) {
            this.f360152c = k0Var.f360152c;
            this.f360153d = k0Var.f360153d;
        }
    }

    @Override // t1.a1
    public a1 b() {
        return new k0(this.f360152c);
    }

    public final void c(l1.f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<set-?>");
        this.f360152c = fVar;
    }
}
