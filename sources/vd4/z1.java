package vd4;

/* loaded from: classes13.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d2 f381155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(d2 d2Var) {
        super(1);
        this.f381155d = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lm0.c cVar = (lm0.c) obj;
        if (cVar != null) {
            d2 d2Var = this.f381155d;
            r1 r1Var = d2Var.f381071l;
            if (r1Var != null) {
                r1Var.F(!cVar.f298747f);
            }
            d2Var.d(new m(d2Var, cVar));
            d2Var.i(cVar);
        }
        return oh5.f0.f319900a;
    }
}
