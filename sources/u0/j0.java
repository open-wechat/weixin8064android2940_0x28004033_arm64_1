package u0;

import v0.c2;
import v0.d2;

/* loaded from: classes12.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f368599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f368600e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(r0 r0Var, t0 t0Var) {
        super(3);
        this.f368599d = r0Var;
        this.f368600e = t0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v0.o1 o1Var;
        c2 animateFloat = (c2) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(animateFloat, "$this$animateFloat");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-53984035);
        d0 d0Var = d0.PreEnter;
        d0 d0Var2 = d0.Visible;
        d2 d2Var = (d2) animateFloat;
        if (d2Var.a(d0Var, d0Var2)) {
            ((s0) this.f368599d).f368658a.getClass();
            o1Var = q0.f368650c;
        } else if (d2Var.a(d0Var2, d0.PostExit)) {
            ((u0) this.f368600e).f368662a.getClass();
            o1Var = q0.f368650c;
        } else {
            o1Var = q0.f368650c;
        }
        y0Var.o(false);
        return o1Var;
    }
}
