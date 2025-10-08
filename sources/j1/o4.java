package j1;

/* loaded from: classes12.dex */
public final class o4 extends t1.a1 {

    /* renamed from: c, reason: collision with root package name */
    public Object f275758c;

    public o4(Object obj) {
        this.f275758c = obj;
    }

    @Override // t1.a1
    public void a(t1.a1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f275758c = ((o4) value).f275758c;
    }

    @Override // t1.a1
    public t1.a1 b() {
        return new o4(this.f275758c);
    }
}
