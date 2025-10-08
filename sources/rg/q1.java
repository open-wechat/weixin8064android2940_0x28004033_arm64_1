package rg;

/* loaded from: classes11.dex */
public final class q1 extends yg.o2 {

    /* renamed from: e */
    public final /* synthetic */ r1 f345373e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var, r1 r1Var2) {
        super(r1Var, r1Var2);
        this.f345373e = r1Var;
    }

    @Override // yg.o2
    public yg.d3 a() {
        r1 r1Var = (r1) this.f436475b;
        String str = r1Var.f345383d;
        r1 r1Var2 = this.f345373e;
        Number number = yg.p2.a(r1Var2.f345384e, r1Var.f345384e).f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        int iIntValue = number.intValue();
        Number number2 = yg.p2.a(r1Var2.f345385f, r1Var.f345385f).f436542a;
        kotlin.jvm.internal.o.f(number2, "get(...)");
        return new r1(str, iIntValue, number2.longValue());
    }
}
