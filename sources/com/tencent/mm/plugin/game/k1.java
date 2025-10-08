package com.tencent.mm.plugin.game;

import com.tencent.mm.autogen.events.FinderGameRedDotEvent;
import com.tencent.mm.sdk.platformtools.m2;
import urgen.ur_C563.UR_379F;

/* loaded from: classes9.dex */
public class k1 implements androidx.lifecycle.k0 {
    public k1(l1 l1Var) {
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        m2.j("MicroMsg.GameService", "gameFindPageEntrance notify onChanged isShow=%s!", Boolean.valueOf(aVar.f99557a));
        if (!aVar.f99557a) {
            FinderGameRedDotEvent finderGameRedDotEvent = new FinderGameRedDotEvent();
            finderGameRedDotEvent.f51626g.f213406a = 2;
            finderGameRedDotEvent.e();
        } else if (aVar.f99559c != null) {
            FinderGameRedDotEvent finderGameRedDotEvent2 = new FinderGameRedDotEvent();
            finderGameRedDotEvent2.f51626g.f213406a = 1;
            finderGameRedDotEvent2.e();
        }
        u01.w0 w0VarAa = ((b30.a) ((z20.e) bv4.n0.c(z20.e.class))).aa();
        if (w0VarAa != null) {
            UR_379F.UR_0A45(((u01.x0) w0VarAa).getCppPointer(), "Game.Entrance");
        }
    }
}
