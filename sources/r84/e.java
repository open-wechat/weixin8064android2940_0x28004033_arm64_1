package r84;

import bv4.n0;
import gf5.cb0;
import gf5.gc0;
import gf5.jx;
import gf5.kb0;
import gf5.yc0;
import java.util.HashMap;
import lq1.v;

/* loaded from: classes9.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f343396d;

    public e(h hVar) {
        this.f343396d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc0 yc0VarC;
        cb0 cb0VarB;
        h hVar = this.f343396d;
        gc0 gc0Var = hVar.f268338j;
        jx jxVarB = null;
        kb0 kb0VarB = gc0Var != null ? gc0Var.b() : null;
        gc0 gc0Var2 = hVar.f268338j;
        if (gc0Var2 != null && (yc0VarC = gc0Var2.c()) != null && (cb0VarB = yc0VarC.b()) != null) {
            jxVarB = cb0VarB.b();
        }
        HashMap map = new HashMap();
        p84.c.b(map, "tyt_lock_scr_next", kb0VarB, jxVarB);
        p84.c.a(map, kb0VarB, jxVarB);
        map.toString();
        ((kq1.a) ((v) n0.c(v.class))).Qb("view_clk", null, map, 5, false);
    }
}
