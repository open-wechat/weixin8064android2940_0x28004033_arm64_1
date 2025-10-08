package j1;

/* loaded from: classes12.dex */
public final class w2 implements e {

    /* renamed from: a, reason: collision with root package name */
    public final e f275830a;

    /* renamed from: b, reason: collision with root package name */
    public final int f275831b;

    /* renamed from: c, reason: collision with root package name */
    public int f275832c;

    public w2(e applier, int i16) {
        kotlin.jvm.internal.o.g(applier, "applier");
        this.f275830a = applier;
        this.f275831b = i16;
    }

    @Override // j1.e
    public Object a() {
        return this.f275830a.a();
    }

    @Override // j1.e
    public void b(int i16, int i17) {
        this.f275830a.b(i16 + (this.f275832c == 0 ? this.f275831b : 0), i17);
    }

    @Override // j1.e
    public void c() {
    }

    @Override // j1.e
    public void clear() {
        e1.c("Clear is not valid on OffsetApplier".toString());
        throw null;
    }

    @Override // j1.e
    public void d() {
    }

    @Override // j1.e
    public void e(int i16, int i17, int i18) {
        int i19 = this.f275832c == 0 ? this.f275831b : 0;
        this.f275830a.e(i16 + i19, i17 + i19, i18);
    }

    @Override // j1.e
    public void f(int i16, Object obj) {
        this.f275830a.f(i16 + (this.f275832c == 0 ? this.f275831b : 0), obj);
    }

    @Override // j1.e
    public void g(int i16, Object obj) {
        this.f275830a.g(i16 + (this.f275832c == 0 ? this.f275831b : 0), obj);
    }

    @Override // j1.e
    public void h(Object obj) {
        this.f275832c++;
        this.f275830a.h(obj);
    }

    @Override // j1.e
    public void i() {
        int i16 = this.f275832c;
        if (!(i16 > 0)) {
            e1.c("OffsetApplier up called with no corresponding down".toString());
            throw null;
        }
        this.f275832c = i16 - 1;
        this.f275830a.i();
    }
}
