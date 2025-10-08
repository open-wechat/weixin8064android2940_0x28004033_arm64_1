package b45;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.i8;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class y {
    public y(kotlin.jvm.internal.i iVar) {
    }

    public final int a(i8 i8Var) {
        if (i8Var == null) {
            return 0;
        }
        long msgId = i8Var.getMsgId();
        String strV0 = i8Var.V0();
        Float f16 = (Float) ((HashMap) ((oh5.n) ((ll.o) ((i73.i) bv4.n0.c(i73.i.class))).f298667o).getValue()).get(msgId + ", " + strV0);
        return f16 != null ? (int) f16.floatValue() : com.tencent.mm.pluginsdk.model.app.t0.r(i8Var.X1());
    }

    public final void b(i8 i8Var, String reportEventId) {
        kotlin.jvm.internal.o.g(reportEventId, "reportEventId");
        StringBuilder sb6 = new StringBuilder("resendFileMsg localId:");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(" eventId:");
        sb6.append(reportEventId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsg.FileSendLogic", sb6.toString(), null);
        if (i8Var != null) {
            String strV0 = i8Var.V0();
            if (strV0 == null) {
                strV0 = "";
            }
            js.b0 b0Var = new js.b0(strV0, "");
            b0Var.f283266e = reportEventId;
            un4.b bVar = new un4.b();
            String str = i8Var.G;
            if (str == null) {
                str = "";
            }
            bVar.fromXml(str);
            b0Var.f283265d = bVar;
            b0Var.f283270i = ((ww.h) ((hs.a0) bv4.n0.c(hs.a0.class))).Na(i8Var);
            qn4.c cVar = new qn4.c();
            String strX1 = i8Var.X1();
            cVar.fromXml(strX1 != null ? strX1 : "");
            b0Var.f283271j = cVar;
            b0Var.f283267f = true;
            kotlinx.coroutines.flow.j jVarKa = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ka(((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Ca(b0Var));
            LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
            if (lifecycleScope != null) {
                us4.i.d(lifecycleScope, null, new u(jVarKa, null), 1, null);
            }
        }
    }

    public final void c(js.b0 params) {
        kotlin.jvm.internal.o.g(params, "params");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsg.FileSendLogic", "send file toUser:" + params.f283262a + " path:" + params.f283263b, null);
        kotlinx.coroutines.flow.j jVarKa = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ka(((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Ca(params));
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new x(jVarKa, null), 1, null);
        }
    }
}
