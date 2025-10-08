package qk5;

import java.util.List;
import kk5.g1;
import kk5.r1;
import kk5.z0;
import kk5.z2;
import ti5.e2;
import ti5.l2;
import wi5.t1;

/* loaded from: classes14.dex */
public final class t implements i {

    /* renamed from: a */
    public static final t f337842a = new t();

    @Override // qk5.i
    public boolean a(ti5.n0 functionDescriptor) {
        z0 z0VarC;
        kotlin.jvm.internal.o.g(functionDescriptor, "functionDescriptor");
        ti5.q qVar = (l2) functionDescriptor.V().get(1);
        qi5.t tVar = qi5.v.f337520d;
        kotlin.jvm.internal.o.d(qVar);
        ti5.v0 v0VarJ = ak5.f.j(qVar);
        tVar.getClass();
        ti5.g gVarA = ti5.l0.a(v0VarJ, qi5.w.R);
        if (gVarA == null) {
            z0VarC = null;
        } else {
            r1.f291205e.getClass();
            r1 r1Var = r1.f291206f;
            List parameters = gVarA.g().getParameters();
            kotlin.jvm.internal.o.f(parameters, "getParameters(...)");
            Object objX0 = ph5.n0.x0(parameters);
            kotlin.jvm.internal.o.f(objX0, "single(...)");
            z0VarC = kk5.r0.c(r1Var, gVarA, ph5.b0.c(new g1((e2) objX0)));
        }
        if (z0VarC == null) {
            return false;
        }
        kk5.o0 type = ((t1) qVar).getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        kk5.o0 o0VarH = z2.h(type);
        kotlin.jvm.internal.o.f(o0VarH, "makeNotNullable(...)");
        return ok5.c.i(z0VarC, o0VarH);
    }

    @Override // qk5.i
    public String b(ti5.n0 n0Var) {
        return h.a(this, n0Var);
    }

    @Override // qk5.i
    public String getDescription() {
        return "second parameter must be of type KProperty<*> or its supertype";
    }
}
