package com.tencent.mm.plugin.game.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCenterBaseUI f132962d;

    public h0(GameCenterBaseUI gameCenterBaseUI) {
        this.f132962d = gameCenterBaseUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameCenterBaseUI gameCenterBaseUI = this.f132962d;
        if (gameCenterBaseUI.f132270i) {
            com.tencent.mm.plugin.game.model.e1 e1VarL = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().l();
            gameCenterBaseUI.f132272n = e1VarL;
            if (e1VarL != null) {
                e1VarL.y0();
            }
            com.tencent.mm.plugin.game.model.e1 e1VarK = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().k();
            gameCenterBaseUI.f132273o = e1VarK;
            if (e1VarK != null) {
                e1VarK.y0();
            }
        }
        com.tencent.mm.plugin.game.model.e1 e1VarI = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().i();
        gameCenterBaseUI.f132274p = e1VarI;
        if (e1VarI != null) {
            e1VarI.y0();
        }
        if (gameCenterBaseUI.f132270i) {
            com.tencent.mm.plugin.game.model.e1 e1Var = gameCenterBaseUI.f132273o;
            if (e1Var != null && e1Var.field_isHidden == 0 && !x8.K0(e1Var.f131850i2.f131888a)) {
                gameCenterBaseUI.f132275q = true;
                com.tencent.mm.plugin.game.model.e1 e1Var2 = gameCenterBaseUI.f132273o;
                aw2.f.r(gameCenterBaseUI.getBaseContext(), e1Var2, "game_center_h5_floatlayer");
                com.tencent.mm.game.report.l.d(gameCenterBaseUI, 10, 1006, 1, 1, 0, e1Var2.field_appId, 0, e1Var2.L2, e1Var2.field_gameMsgId, e1Var2.M2, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(858L, 18L, 1L, false);
                gameCenterBaseUI.f132273o.field_isRead = true;
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().update(gameCenterBaseUI.f132273o, new String[0]);
            }
            ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().f();
        }
    }
}
