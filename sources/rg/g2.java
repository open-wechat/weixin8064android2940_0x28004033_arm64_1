package rg;

/* loaded from: classes11.dex */
public final class g2 extends yg.o2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f345294e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var, h2 h2Var2) {
        super(h2Var, h2Var2);
        this.f345294e = h2Var;
    }

    @Override // yg.o2
    public yg.d3 a() {
        h2 h2Var = new h2();
        h2 h2Var2 = (h2) this.f436475b;
        h2Var.f345275d = h2Var2.f345275d;
        h2Var.f345276e = h2Var2.f345276e;
        long j16 = h2Var2.f345277f;
        h2 h2Var3 = this.f345294e;
        h2Var.f345277f = j16 - h2Var3.f345277f;
        yg.x2 x2Var = h2Var3.f345278g;
        kotlin.jvm.internal.o.d(x2Var);
        yg.x2 x2Var2 = h2Var2.f345278g;
        kotlin.jvm.internal.o.d(x2Var2);
        h2Var.f345278g = yg.p2.a(x2Var, x2Var2);
        yg.x2 x2Var3 = h2Var3.f345279h;
        kotlin.jvm.internal.o.d(x2Var3);
        yg.x2 x2Var4 = h2Var2.f345279h;
        kotlin.jvm.internal.o.d(x2Var4);
        h2Var.f345279h = yg.p2.a(x2Var3, x2Var4);
        return h2Var;
    }
}
