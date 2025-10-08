package pa0;

import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import java.util.HashMap;
import vj.aa;
import vj.ba;
import vj.t8;

@cv4.b
/* loaded from: classes9.dex */
public final class f3 extends bv4.w implements t8 {
    public void aa(int i16, int i17, aa clickPosition, kb0 kb0Var, jx jxVar) {
        kotlin.jvm.internal.o.g(clickPosition, "clickPosition");
        HashMap map = new HashMap();
        map.put("view_id", "tyt_interior_floating_win");
        map.put("click_location", Integer.valueOf(clickPosition.f382947d));
        s84.a.b(map, vc0.TingScene_Minimization, i16, null, kb0Var, jxVar);
        s84.a.a(map, i17, kb0Var, jxVar);
        map.toString();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_clk", null, map, 5, false);
    }

    public void da(int i16, int i17, int i18, Integer num, kb0 kb0Var, jx jxVar, zh1.z zVar) {
        HashMap map = new HashMap();
        s84.a.b(map, vc0.TingScene_Minimization, i16, Integer.valueOf(i17), kb0Var, jxVar);
        map.put("close_type", Integer.valueOf(i18));
        ba baVar = ba.f382964e;
        if (i18 == 4) {
            map.put("preempt_reason", Integer.valueOf(num != null ? num.intValue() : 0));
        }
        map.put("floating_win_stay_time", Long.valueOf(zVar != null ? ((ji1.v) zVar).f280204a : 0L));
        map.put("voluntarily_welt_stay_time", Long.valueOf(zVar != null ? ((ji1.v) zVar).f280206c : 0L));
        map.put("manual_welt_stay_time", Long.valueOf(zVar != null ? ((ji1.v) zVar).f280207d : 0L));
        map.put("unfold_stay_time", Long.valueOf(zVar != null ? ((ji1.v) zVar).f280208e : 0L));
        map.toString();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("tyt_close_floating_window", null, map, 5, false);
    }

    public void fa(int i16, int i17, int i18, int i19, int i26, kb0 kb0Var, jx jxVar) {
        HashMap map = new HashMap();
        s84.a.b(map, vc0.TingScene_Minimization, i16, Integer.valueOf(i17), kb0Var, jxVar);
        boolean z16 = true;
        if (zh1.j.a(i18)) {
            map.put("window_state", 0);
            if (i19 == 1) {
                map.put("touch_type", 0);
            } else if (i19 == 2) {
                map.put("touch_type", 2);
            } else if (i19 == 3) {
                map.put("touch_type", 1);
            }
        } else {
            if (i18 == 0) {
                map.put("window_state", 1);
                if (i26 == 1) {
                    map.put("touch_type", 0);
                } else if (i26 == 2) {
                    map.put("touch_type", 1);
                }
            } else {
                z16 = false;
            }
        }
        if (z16) {
            map.toString();
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("tyt_floating_window_status", null, map, 5, false);
        }
    }

    public void ga(int i16, int i17, kb0 kb0Var, jx jxVar) {
        HashMap map = new HashMap();
        map.put("view_id", "tyt_interior_floating_win");
        s84.a.b(map, vc0.TingScene_Minimization, i16, null, kb0Var, jxVar);
        s84.a.a(map, i17, kb0Var, jxVar);
        map.toString();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_exp", null, map, 5, false);
    }

    public void ma(int i16, int i17, kb0 kb0Var, jx jxVar) {
        HashMap map = new HashMap();
        s84.a.b(map, null, i16, null, kb0Var, jxVar);
        s84.a.a(map, i17, kb0Var, jxVar);
        map.toString();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("tyt_floating_win_produce", null, map, 5, false);
    }
}
