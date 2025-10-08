package kk5;

/* loaded from: classes14.dex */
public final class g1 extends m2 {

    /* renamed from: a, reason: collision with root package name */
    public final ti5.e2 f291156a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f291157b;

    public g1(ti5.e2 typeParameter) {
        kotlin.jvm.internal.o.g(typeParameter, "typeParameter");
        this.f291156a = typeParameter;
        this.f291157b = oh5.h.b(oh5.i.f319904e, new f1(this));
    }

    @Override // kk5.l2
    public boolean a() {
        return true;
    }

    @Override // kk5.l2
    public d3 b() {
        return d3.f291136h;
    }

    @Override // kk5.l2
    public l2 c(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kk5.l2
    public o0 getType() {
        return (o0) this.f291157b.getValue();
    }
}
