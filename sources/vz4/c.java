package vz4;

import android.app.Activity;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.l5;
import nt0.g9;

/* loaded from: classes7.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(nx4.c cVar, i8 i8Var) {
        rn0.q qVarU;
        if (i8Var == null || cVar == null) {
            return false;
        }
        com.tencent.mm.modelstat.b.d(i8Var, com.tencent.mm.modelstat.a.Click, cVar.f315269q, cVar.k());
        Activity activityG = cVar.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        if (pz4.l.b(i8Var, activityG)) {
            return false;
        }
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        String strJ = i8Var.j();
        if (strJ == null || (qVarU = rn0.q.u(g9.l(cVar.B(), i8Var.j(), i8Var.J0()))) == null) {
            return false;
        }
        rn0.m0 m0VarA = rn0.m0.a(strJ);
        ((if3.k) ((q70.l) bv4.n0.c(q70.l.class))).Ca(i8Var.getMsgId(), i8Var.V0(), 4);
        int i16 = m0VarA.f347368b;
        if (i16 != 0) {
            qVarU.f347435i = i16;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        String strP = com.tencent.mm.ui.chatting.viewitems.a0.p(cVar, i8Var);
        if (strP == null) {
            strP = "";
        }
        String str2 = strP;
        if (mVarI != null) {
            l5.d(cVar, qVarU, str2, mVarI, i8Var.P0(), cVar.v());
        }
        dy4.a aVar = dy4.a.f217018a;
        Activity activityG2 = cVar.g();
        kotlin.jvm.internal.o.f(activityG2, "getContext(...)");
        aVar.e(activityG2, i8Var);
        return true;
    }
}
