package u0;

import v0.c2;
import v0.d2;

/* loaded from: classes12.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m1 f368621d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m1 m1Var) {
        super(1);
        this.f368621d = m1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0.j0 j0Var;
        v0.j0 j0Var2;
        c2 c2Var = (c2) obj;
        kotlin.jvm.internal.o.g(c2Var, "$this$null");
        d0 d0Var = d0.PreEnter;
        d0 d0Var2 = d0.Visible;
        d2 d2Var = (d2) c2Var;
        boolean zA = d2Var.a(d0Var, d0Var2);
        m1 m1Var = this.f368621d;
        if (zA) {
            i1 i1Var = (i1) m1Var.f368625e.getValue();
            return (i1Var == null || (j0Var2 = i1Var.f368597b) == null) ? q0.f368651d : j0Var2;
        }
        if (!d2Var.a(d0Var2, d0.PostExit)) {
            return q0.f368651d;
        }
        i1 i1Var2 = (i1) m1Var.f368626f.getValue();
        return (i1Var2 == null || (j0Var = i1Var2.f368597b) == null) ? q0.f368651d : j0Var;
    }
}
