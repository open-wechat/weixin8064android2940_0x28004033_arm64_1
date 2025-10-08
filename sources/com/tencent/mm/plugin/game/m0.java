package com.tencent.mm.plugin.game;

import com.tencent.mm.app.k2;
import com.tencent.mm.autogen.events.GameCommOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dl.ke;

/* loaded from: classes9.dex */
public class m0 extends k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.j1.b();
            if (rg0.m.s()) {
                return;
            }
            m2.j("MicroMsg.GameEventListener", "appForegroundListener, onAppBackground(%s)", str);
            aw2.d dVar = aw2.b.f10079a;
            long j16 = dVar.f10088c.f10084d;
            if (j16 > 0 && j16 < System.currentTimeMillis()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                aw2.c cVar = dVar.f10088c;
                cVar.f10083c += jCurrentTimeMillis - cVar.f10084d;
            }
            n0.F.c(600000L, 0L);
            if (r4.H("del_game_msg").getBoolean("del_mark", false)) {
                m2.j("MicroMsg.GameEventListener", "gamelog.dbClean, del mark: true", null);
                r4.H("del_game_msg").putBoolean("del_mark", false);
                com.tencent.mm.plugin.game.model.i1 i1VarDa = ((m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da();
                i1VarDa.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.plugin.game.model.m1(i1VarDa));
            }
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.j1.b();
            if (rg0.m.s()) {
                return;
            }
            m2.j("MicroMsg.GameEventListener", "appForegroundListener, onAppForeground(%s)", str);
            aw2.c cVar = aw2.b.f10079a.f10088c;
            if (cVar.f10081a > 0) {
                cVar.f10084d = System.currentTimeMillis();
            }
            Long lValueOf = Long.valueOf(x8.r1((Long) rg0.j1.u().d().m(y2.USERINFO_GAME_PULL_GLOBAL_CONFIG_TIME_LONG, 0L)));
            if (lValueOf.longValue() == 0 || x8.i1() <= lValueOf.longValue()) {
                String strV = rg0.j1.u().d().v(y2.USERINFO_GAME_PULL_GLOBAL_CONFIG_CLIENT_VERSION_STRING, "");
                if (strV == null) {
                    strV = "";
                }
                String str2 = com.tencent.mm.sdk.platformtools.z.f182622g;
                m2.j("MicroMsg.GameEventListener", "checkClientVersionChange preClientVersion:%s, currentClientVersion:%s", strV, str2);
                if (!str2.equals(strV)) {
                    com.tencent.mm.plugin.game.commlib.j.a().b(true, 5);
                }
            } else {
                com.tencent.mm.plugin.game.commlib.j.a().b(true, 1);
            }
            r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_GAME_LAST_SAVED_VERSION_CODE_INT;
            int iIntValue = ((Integer) r2VarD.m(y2Var, 0)).intValue();
            if (2920 != iIntValue) {
                m2.j("MicroMsg.GameEventListener", "checkVersionChange lastVersion:%d, currentVersion:%d", Integer.valueOf(iIntValue), 2920);
                rg0.j1.u().d().x(y2Var, 2920);
                GameCommOperationEvent gameCommOperationEvent = new GameCommOperationEvent();
                ke keVar = gameCommOperationEvent.f51703g;
                keVar.f213413a = 5;
                keVar.f213414b = String.valueOf(5);
                gameCommOperationEvent.e();
            }
            n0.F.d();
            mu2.b bVar = mu2.b.f307118d;
            ku2.d dVar = mu2.b.f307119e;
            synchronized (dVar) {
                m2.j("GameChatRoom.GetMyChatRoomKeepAliveService", "resumeKeepAlive", null);
                if (dVar.f294157h && dVar.f294156g) {
                    dVar.a(dVar.f294162p, dVar.f294159m, dVar.f294160n);
                    dVar.f294157h = false;
                }
            }
        }
    }
}
