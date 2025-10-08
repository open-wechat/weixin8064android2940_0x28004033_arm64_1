package com.tencent.mm.plugin.game.model;

import com.tencent.mm.autogen.events.FinderGameRedDotEvent;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.HashMap;
import pp2.f5;

/* loaded from: classes9.dex */
public class a2 {

    /* renamed from: a */
    public long f131769a = 0;

    public boolean a() {
        boolean z16 = com.tencent.mm.plugin.game.commlib.i.m() != null ? com.tencent.mm.plugin.game.commlib.i.m().f386297f : false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameRedDotService", "disableFinderReddot:%b", Boolean.valueOf(z16));
        return !z16;
    }

    public boolean b() {
        if (a()) {
            return ((w6) ((f5) bv4.n0.c(f5.class))).ke().s("Game.Entrance", ((w6) ((f5) bv4.n0.c(f5.class))).ke().I0("Game.Entrance"));
        }
        return false;
    }

    public void c(n1 n1Var) {
        e1 e1VarM = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().m();
        if (e1VarM == null) {
            return;
        }
        o1 o1VarGa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga();
        long j16 = e1VarM.field_msgId;
        o1VarGa.getClass();
        o1VarGa.execSQL("GameRawMessage", "update GameRawMessage set isRedDotExited=1 where msgId=" + j16);
        r4.H("game_redot").putString("outer_color_text", "");
        i1 i1VarDa = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da();
        i1VarDa.g();
        i1VarDa.f();
        i1VarDa.e();
        i1VarDa.d();
        if (n1Var == n1.GAME_REDDOT_EXIT_USER_CLICK) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LAST_CLICK_GAME_REDDOT_TIME_LONG, Long.valueOf(x8.i1()));
        }
        e1VarM.y0();
        d(e1VarM, n1Var);
        if (0 == e1VarM.field_msgId) {
            r4.H("game_redot").putLong("red_dot_exit_time", System.currentTimeMillis());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameRedDotService", "gamelog.srv_msg, service, reddotExit, msgId: %d gameMsgId:%s exit with exposured cnt: %d, reason: %s, title:%s.", Long.valueOf(e1VarM.field_msgId), e1VarM.field_gameMsgId, Integer.valueOf(e1VarM.field_exposuredCount), n1Var, e1VarM.W1.f131977c);
        if (a()) {
            FinderGameRedDotEvent finderGameRedDotEvent = new FinderGameRedDotEvent();
            finderGameRedDotEvent.f51626g.f213406a = 3;
            finderGameRedDotEvent.e();
        }
    }

    public boolean d(e1 e1Var, n1 n1Var) {
        if (e1Var == null || e1Var.field_gameMsgId == null) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("reddot_strategy", com.tencent.mm.plugin.game.commlib.util.d.a() ? "1" : "0");
        map.put("channel", Integer.toString(e1Var.field_channel));
        map.put("expo_times", String.valueOf(e1Var.field_exposuredCount));
        map.put("cexpo_times", String.valueOf(e1Var.field_completeExposuredCount));
        map.put("exit_reason", String.valueOf(n1Var.ordinal()));
        k0 k0Var = e1Var.H2;
        if (k0Var != null) {
            map.put("mt", String.valueOf(k0Var.f131913a));
        }
        map.put("iee", e1Var.R2 ? "1" : "0");
        String strA = com.tencent.mm.game.report.l.a("resource", String.valueOf(e1Var.field_msgType), e1Var.N2, map);
        if (!e1Var.field_needReport) {
            return true;
        }
        com.tencent.mm.game.report.l.d(com.tencent.mm.sdk.platformtools.a3.f181960a, 9, 901, 1, 96, 0, e1Var.field_appId, 0, e1Var.L2, e1Var.field_gameMsgId, e1Var.M2, strA);
        return true;
    }
}
