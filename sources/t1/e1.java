package t1;

/* loaded from: classes12.dex */
public final class e1 extends m {

    /* renamed from: f, reason: collision with root package name */
    public final m f360133f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f360134g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f360135h;

    public e1(m mVar, di5.l lVar, boolean z16) {
        di5.l lVarF;
        super(0, s.f360190h, null);
        this.f360133f = mVar;
        this.f360134g = z16;
        this.f360135h = z.j(lVar, (mVar == null || (lVarF = mVar.f()) == null) ? ((d) z.f360220h.get()).f360126f : lVarF, z16);
    }

    @Override // t1.m
    public void c() {
        this.f360161c = true;
    }

    @Override // t1.m
    public int d() {
        return s().d();
    }

    @Override // t1.m
    public s e() {
        return s().e();
    }

    @Override // t1.m
    public di5.l f() {
        return this.f360135h;
    }

    @Override // t1.m
    public boolean g() {
        return s().g();
    }

    @Override // t1.m
    public di5.l h() {
        return null;
    }

    @Override // t1.m
    public void j(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        m0.a();
        throw null;
    }

    @Override // t1.m
    public void k(m snapshot) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        m0.a();
        throw null;
    }

    @Override // t1.m
    public void l() {
        s().l();
    }

    @Override // t1.m
    public void m(z0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        s().m(state);
    }

    @Override // t1.m
    public m r(di5.l lVar) {
        return !this.f360134g ? z.g(s().r(null), lVar) : s().r(z.j(lVar, this.f360135h, true));
    }

    public final m s() {
        m mVar = this.f360133f;
        if (mVar != null) {
            return mVar;
        }
        Object obj = z.f360220h.get();
        kotlin.jvm.internal.o.f(obj, "currentGlobalSnapshot.get()");
        return (m) obj;
    }
}
