package ki4;

/* loaded from: classes9.dex */
public final class z implements gi4.g {

    /* renamed from: a, reason: collision with root package name */
    public final y f290474a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f290475b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f290476c;

    public z(y session, a0 delegate) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f290474a = session;
        this.f290475b = delegate;
    }

    public void a() {
        y yVar = this.f290474a;
        gi4.k kVar = yVar.f229610b;
        String str = yVar.f229609a;
        hi4.f fVar = hi4.f.f262025f;
        hi4.g[] gVarArr = hi4.g.f262029d;
        kVar.c(new hi4.e(str, null, "", 0, 3, fVar, 0L, "1001", "", "", 0, null, 0, 7242, null));
    }

    @Override // gi4.g
    public String v() {
        return "[setting-button]-" + this.f290476c;
    }

    @Override // gi4.g
    public void w() {
        y yVar = this.f290474a;
        gi4.k kVar = yVar.f229610b;
        String str = yVar.f229609a;
        hi4.f fVar = hi4.f.f262024e;
        hi4.g[] gVarArr = hi4.g.f262029d;
        kVar.d("setting-btn", new hi4.e(str, null, "", 0, 3, fVar, 0L, "1001", "", "", 0, null, 0, 7242, null));
    }
}
