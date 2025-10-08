package jm2;

/* loaded from: classes2.dex */
public final class q extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final r f281172f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f281173g;

    public q(r action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f281172f = action;
    }

    @Override // pj0.d
    public void a() {
        this.f281172f.a(new p(this));
    }

    @Override // pj0.d
    public String d() {
        return this.f281172f.c();
    }
}
