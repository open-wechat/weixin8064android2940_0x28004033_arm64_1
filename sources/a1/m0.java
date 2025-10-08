package a1;

/* loaded from: classes12.dex */
public final class m0 implements androidx.compose.foundation.lazy.layout.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final i f264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f265b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f266c;

    public m0(j jVar, n0 n0Var) {
        this.f265b = jVar;
        this.f266c = n0Var;
        i iVar = new i(jVar.b(), jVar.a());
        jVar.f231a.b(iVar);
        this.f264a = iVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.c0
    public void a() {
        j jVar = this.f265b;
        jVar.getClass();
        i interval = this.f264a;
        kotlin.jvm.internal.o.g(interval, "interval");
        jVar.f231a.k(interval);
        o2.p1 p1Var = this.f266c.f270d.f201j;
        if (p1Var != null) {
            ((q2.w) p1Var).i();
        }
    }
}
