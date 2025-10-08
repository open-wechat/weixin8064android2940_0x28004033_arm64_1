package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class l0 {
    public static final th5.l a(th5.l lVar, th5.l lVar2, boolean z16) {
        Boolean bool = Boolean.FALSE;
        k0 k0Var = k0.f293194d;
        boolean zBooleanValue = ((Boolean) lVar.fold(bool, k0Var)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) lVar2.fold(bool, k0Var)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return lVar.plus(lVar2);
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = lVar2;
        th5.m mVar = th5.m.f364638d;
        th5.l lVar3 = (th5.l) lVar.fold(mVar, new j0(h0Var, z16));
        if (zBooleanValue2) {
            h0Var.f292782d = ((th5.l) h0Var.f292782d).fold(mVar, i0.f293124d);
        }
        return lVar3.plus((th5.l) h0Var.f292782d);
    }

    public static final th5.l b(x0 x0Var, th5.l lVar) {
        th5.l lVarA = a(x0Var.getF7257e(), lVar, true);
        o0 o0Var = p1.f293214a;
        if (lVarA == o0Var) {
            return lVarA;
        }
        int i16 = th5.f.Y0;
        return lVarA.get(th5.e.f364636d) == null ? lVarA.plus(o0Var) : lVarA;
    }

    public static final a4 c(Continuation continuation, th5.l lVar, Object obj) {
        a4 a4Var = null;
        if (!(continuation instanceof vh5.e)) {
            return null;
        }
        if (!(lVar.get(b4.f292798d) != null)) {
            return null;
        }
        vh5.e callerFrame = (vh5.e) continuation;
        while (true) {
            if ((callerFrame instanceof l1) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                break;
            }
            if (callerFrame instanceof a4) {
                a4Var = (a4) callerFrame;
                break;
            }
        }
        if (a4Var != null) {
            a4Var.f292795g.set(new oh5.l(lVar, obj));
        }
        return a4Var;
    }
}
