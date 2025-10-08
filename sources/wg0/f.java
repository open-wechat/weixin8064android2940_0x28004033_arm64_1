package wg0;

/* loaded from: classes8.dex */
public class f implements c, b {

    /* renamed from: d, reason: collision with root package name */
    public final a f391891d;

    public f(a aVar) {
        this.f391891d = aVar;
    }

    @Override // wg0.b
    public void b() {
        a aVar = this.f391891d;
        if (aVar instanceof b) {
            ((b) aVar).b();
        }
    }

    @Override // wg0.b
    public void f() {
        a aVar = this.f391891d;
        if (aVar instanceof b) {
            ((b) aVar).f();
        }
    }
}
