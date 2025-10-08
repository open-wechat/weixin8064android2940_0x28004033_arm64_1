package f74;

import gf5.ad0;
import gf5.cb0;
import gf5.jx;
import gf5.kb0;
import gf5.yc0;
import vj.i9;
import vj.k9;
import vj.v8;

/* loaded from: classes9.dex */
public final class f6 {
    public f6(kotlin.jvm.internal.i iVar) {
    }

    public static final v8 a(f6 f6Var) {
        f6Var.getClass();
        return (v8) ((oh5.n) u7.f227026v).getValue();
    }

    public final void b(x74.e tingItemExt) {
        kb0 kb0VarC;
        yc0 yc0VarC;
        yc0 yc0VarC2;
        cb0 cb0VarB;
        kotlin.jvm.internal.o.g(tingItemExt, "tingItemExt");
        gi1.b bVarMa = ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).ma();
        if (bVarMa == null) {
            return;
        }
        ad0 ad0VarYa = ((pa0.m4) ((k9) bv4.n0.c(k9.class))).ya(bVarMa);
        jx jxVarB = null;
        if (ad0VarYa == null || (kb0VarC = ad0VarYa.b()) == null) {
            kb0VarC = (ad0VarYa == null || (yc0VarC = ad0VarYa.c()) == null) ? null : yc0VarC.c();
        }
        StringBuilder sb6 = new StringBuilder("updateCurrentTask tingPanelPlayInfo.tapeItem?.tingItem is null: ");
        sb6.append(kb0VarC == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", sb6.toString(), null);
        if (!((k8) ((i9) bv4.n0.c(i9.class))).Ra() || kb0VarC == null) {
            return;
        }
        i9 i9Var = (i9) bv4.n0.c(i9.class);
        if (ad0VarYa != null && (yc0VarC2 = ad0VarYa.c()) != null && (cb0VarB = yc0VarC2.b()) != null) {
            jxVarB = cb0VarB.b();
        }
        ((k8) i9Var).gc(kb0VarC, jxVarB, tingItemExt);
    }
}
