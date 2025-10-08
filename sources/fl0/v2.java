package fl0;

/* loaded from: classes11.dex */
public final class v2 extends yg.o2 {

    /* renamed from: e */
    public final /* synthetic */ w2 f231213e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(w2 w2Var, w2 w2Var2) {
        super(w2Var, w2Var2);
        this.f231213e = w2Var;
    }

    @Override // yg.o2
    public yg.d3 a() {
        w2 w2Var = (w2) this.f436475b;
        String str = w2Var.f231228d;
        w2 w2Var2 = this.f231213e;
        Number number = yg.p2.a(w2Var2.f231229e, w2Var.f231229e).f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        int iIntValue = number.intValue();
        Number number2 = yg.p2.a(w2Var2.f231230f, w2Var.f231230f).f436542a;
        kotlin.jvm.internal.o.f(number2, "get(...)");
        return new w2(str, iIntValue, number2.longValue());
    }
}
