package qe2;

import wq4.tr1;

/* loaded from: classes3.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z2 f336212d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(z2 z2Var) {
        super(0);
        this.f336212d = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        z2 z2Var = this.f336212d;
        xd2.x xVar = (xd2.x) ph5.n0.X(z2Var.f336338i);
        tr1 tr1Var = xVar != null ? xVar.f422778d : null;
        if (tr1Var != null) {
            tr1Var.set(8, 4);
        }
        z2Var.N3("cancel", false);
        return oh5.f0.f319900a;
    }
}
