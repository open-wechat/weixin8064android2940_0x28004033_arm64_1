package g32;

import nt0.kc;

/* loaded from: classes2.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f235809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(d3 d3Var) {
        super(0);
        this.f235809d = d3Var;
    }

    @Override // di5.a
    public Object invoke() {
        fk2.l1 l1VarE = fk2.p1.f230543a.e(this.f235809d.f235402d);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                l1VarE.f230429h = kc.c();
                l1VarE.F = 4L;
            }
        }
        return oh5.f0.f319900a;
    }
}
