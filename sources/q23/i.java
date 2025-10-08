package q23;

/* loaded from: classes8.dex */
public final class i implements fg.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332603a;

    public i(b1 b1Var) {
        this.f332603a = b1Var;
    }

    @Override // fg.y
    public final void b(int i16) {
        b1 b1Var = this.f332603a;
        o23.a aVar = b1Var.f332559g;
        n23.a aVar2 = (n23.a) b1Var.f332568s.get(Integer.valueOf(i16));
        aVar.p(i16, (aVar2 != null ? aVar2.f308336e : null) != null);
    }
}
