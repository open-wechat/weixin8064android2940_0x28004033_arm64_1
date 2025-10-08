package mu1;

import com.tencent.mm.modelbase.n1;
import kotlin.coroutines.Continuation;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class u0 {
    public static final Object a(n1 n1Var, Continuation continuation) {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        h0Var.f292782d = new s0(n1Var, h0Var, rVar);
        j1.n().f345592b.a(n1Var.getType(), (com.tencent.mm.modelbase.u0) h0Var.f292782d);
        j1.n().f345592b.g(n1Var);
        rVar.l(new t0(n1Var, h0Var));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
