package b45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.i8;
import kotlinx.coroutines.flow.q2;
import nt0.g9;

/* loaded from: classes7.dex */
public final class n2 {
    public n2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String str, i8 i8Var, boolean z16) {
        String string;
        if (str == null || i8Var == null) {
            return;
        }
        if (z16) {
            long jO = g9.o(i8Var.V0());
            i8Var.h1(jO == i8Var.getCreateTime() ? 1 + jO : jO);
            i8Var.C1(1);
            int iS = sn0.g0.U0.s(i8Var.V0(), i8Var.getMsgId(), i8Var);
            if (iS <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsg.RecordRetransmitLogic", "update resend msgInfo " + i8Var.getMsgId() + ' ' + i8Var.V0() + " fail ret:" + iS, null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsg.RecordRetransmitLogic", "resend msgInfo createTime " + i8Var.getMsgId() + ' ' + i8Var.V0() + " from:" + qp4.m1.e(jO) + " to:" + qp4.m1.e(i8Var.getCreateTime()), null);
        }
        qn4.c cVar = new qn4.c();
        String strX1 = i8Var.X1();
        String str2 = "";
        if (strX1 == null) {
            strX1 = "";
        }
        cVar.fromXml(strX1);
        qs.k kVar = new qs.k(str, cVar);
        if (z16) {
            kVar.f339441c = "resend_record";
            kVar.f339442d = true;
            kVar.f339446h = ((ww.h) ((hs.a0) bv4.n0.c(hs.a0.class))).Na(i8Var);
            xn4.w wVar = new xn4.w();
            bn4.b bVarM = cVar.m();
            if (bVarM != null && (string = bVarM.getString(bVarM.f17155e + 43)) != null) {
                str2 = string;
            }
            wVar.fromXml(str2);
            kVar.f339447i = wVar;
        } else {
            kVar.f339441c = "forward_record";
            kVar.f339443e = ((ww.h) ((hs.a0) bv4.n0.c(hs.a0.class))).Na(i8Var);
        }
        ((gs.m) ((hs.b0) bv4.n0.c(hs.b0.class))).getClass();
        zs.l lVar = new zs.l(kVar);
        ((ll.o) ((i73.i) bv4.n0.c(i73.i.class))).getClass();
        i73.p[] pVarArr = i73.p.f268070d;
        kotlinx.coroutines.flow.j jVarKa = ll.f.f298652a[5] == 1 ? ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ka(lVar) : q2.b(0, 0, null, 7, null);
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new m2(jVarKa, null), 1, null);
        }
    }
}
