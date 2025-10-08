package kk5;

/* loaded from: classes14.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f291140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nk5.o f291141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nk5.j f291142f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nk5.j f291143g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b2 b2Var, nk5.o oVar, nk5.j jVar, nk5.j jVar2) {
        super(0);
        this.f291140d = b2Var;
        this.f291141e = oVar;
        this.f291142f = jVar;
        this.f291143g = jVar2;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(g.f291153a.h(this.f291140d, this.f291141e.p(this.f291142f), this.f291143g));
    }
}
