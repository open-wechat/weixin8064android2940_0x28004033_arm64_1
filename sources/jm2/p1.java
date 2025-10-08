package jm2;

/* loaded from: classes2.dex */
public final class p1 extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final r f281170f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f281171g;

    public p1(r action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f281170f = action;
    }

    @Override // pj0.d
    public void a() {
        this.f281170f.a(new o1(this));
    }

    @Override // pj0.d
    public String d() {
        return this.f281170f.c();
    }
}
