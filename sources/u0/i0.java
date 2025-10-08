package u0;

import v0.c2;
import v0.d2;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f368594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f368595e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(r0 r0Var, t0 t0Var) {
        super(3);
        this.f368594d = r0Var;
        this.f368595e = t0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        b1 b1Var;
        c2 animateFloat = (c2) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(animateFloat, "$this$animateFloat");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-57153604);
        d0 d0Var = d0.PreEnter;
        d0 d0Var2 = d0.Visible;
        d2 d2Var = (d2) animateFloat;
        if (d2Var.a(d0Var, d0Var2)) {
            b1 b1Var2 = ((s0) this.f368594d).f368658a.f368644a;
            if (b1Var2 == null || (obj4 = b1Var2.f368569b) == null) {
                obj4 = q0.f368650c;
            }
        } else if (!d2Var.a(d0Var2, d0.PostExit) || (b1Var = ((u0) this.f368595e).f368662a.f368644a) == null || (obj4 = b1Var.f368569b) == null) {
            obj4 = q0.f368650c;
        }
        y0Var.o(false);
        return obj4;
    }
}
