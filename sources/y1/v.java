package y1;

import j1.c2;
import j1.y0;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public static final v f428688d = new v();

    public v() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        y0 y0Var = (y0) ((j1.o) obj2);
        y0Var.U(-326009031);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        if (objY == j1.n.f275719a) {
            objY = new p(j0.Inactive, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        p focusModifier = (p) objY;
        c2.g(new u(focusModifier), y0Var, 0);
        p2.f fVar = w.f428689a;
        kotlin.jvm.internal.o.g(focusModifier, "focusModifier");
        v1.t tVarP = composed.p(focusModifier).p(w.f428690b);
        y0Var.o(false);
        return tVarP;
    }
}
