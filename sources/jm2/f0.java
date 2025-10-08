package jm2;

/* loaded from: classes2.dex */
public final class f0 extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final r f281093f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f281094g;

    public f0(r action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f281093f = action;
    }

    @Override // pj0.d
    public void a() {
        this.f281093f.a(new e0(this));
    }

    @Override // pj0.d
    public String d() {
        return this.f281093f.c();
    }
}
