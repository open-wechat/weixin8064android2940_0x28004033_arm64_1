package kk5;

/* loaded from: classes14.dex */
public final class u0 extends e3 {

    /* renamed from: e, reason: collision with root package name */
    public final jk5.c0 f291211e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f291212f;

    /* renamed from: g, reason: collision with root package name */
    public final jk5.x f291213g;

    public u0(jk5.c0 storageManager, di5.a computation) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(computation, "computation");
        this.f291211e = storageManager;
        this.f291212f = computation;
        this.f291213g = ((jk5.u) storageManager).b(computation);
    }

    @Override // kk5.e3
    public o0 A0() {
        return (o0) ((jk5.o) this.f291213g).invoke();
    }

    @Override // kk5.o0
    public o0 y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new u0(this.f291211e, new t0(kotlinTypeRefiner, this));
    }
}
