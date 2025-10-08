package com.tencent.mm.plugin.game.commlib;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes6.dex */
public class o extends k2 {
    public o(p pVar) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            String str2 = com.tencent.mm.plugin.game.commlib.util.m.f131014a;
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_GAME_FILE_CLEAN_TIME_LONG;
            if (x8.H1(Long.valueOf(x8.r1((Long) r2VarD.m(y2Var, 0L))).longValue()) > 86400) {
                j1.u().d().x(y2Var, Long.valueOf(x8.i1()));
                vu2.c.b().a("game_cache_clean", new com.tencent.mm.plugin.game.commlib.util.k());
            }
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            rg0.m.s();
        }
    }
}
