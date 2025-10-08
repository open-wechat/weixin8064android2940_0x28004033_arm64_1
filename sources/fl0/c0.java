package fl0;

/* loaded from: classes11.dex */
public final class c0 extends yg.o2 {

    /* renamed from: e */
    public final /* synthetic */ d0 f231031e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, d0 d0Var2) {
        super(d0Var, d0Var2);
        this.f231031e = d0Var;
    }

    @Override // yg.o2
    public yg.d3 a() {
        d0 d0Var = (d0) this.f436475b;
        String str = d0Var.f231035d;
        Number number = yg.p2.a(this.f231031e.f231036e, d0Var.f231036e).f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        return new d0(str, number.longValue());
    }
}
