package qn3;

/* loaded from: classes14.dex */
public final class e implements an3.u {

    /* renamed from: d, reason: collision with root package name */
    public final l f338226d;

    /* renamed from: e, reason: collision with root package name */
    public final p f338227e;

    public e(l helper, p impl) {
        kotlin.jvm.internal.o.g(helper, "helper");
        kotlin.jvm.internal.o.g(impl, "impl");
        this.f338226d = helper;
        this.f338227e = impl;
    }

    @Override // an3.u
    public void a(int i16, float f16, float f17) {
        this.f338227e.a(i16, f16, f17);
    }

    @Override // an3.u
    public void b() {
        this.f338227e.b();
    }

    @Override // an3.u
    public void c() {
        this.f338227e.c();
    }

    @Override // an3.u
    public void d(int i16, float f16, float f17) {
        this.f338227e.d(i16, f16, f17);
    }

    @Override // an3.u
    public void e() {
        this.f338227e.e();
        ym3.a aVar = this.f338226d.f338240f;
        if (aVar != null) {
            aVar.reset();
        }
    }

    @Override // an3.u
    public void f() {
        this.f338227e.f();
        ym3.a aVar = this.f338226d.f338240f;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // an3.u
    public void h() {
        this.f338227e.h();
    }
}
