package com.tencent.mm.plugin.game.ui;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ GameDebugView f133253d;

    /* renamed from: e */
    public final /* synthetic */ j1.u2 f133254e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(GameDebugView gameDebugView, j1.u2 u2Var) {
        super(0);
        this.f133253d = gameDebugView;
        this.f133254e = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.r4.H("game_redot").x("gamecenter.reddot.signatureConfigCount", 0);
        com.tencent.mm.plugin.game.model.d2 d2Var = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().f131901a;
        ((ArrayList) d2Var.f131830c).clear();
        ((ArrayList) d2Var.f131832e).clear();
        com.tencent.mm.sdk.platformtools.r4.H("game_redot").x("gamecenter.reddot.signatureConfigCount", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, debug: clearVerifyConfig", null);
        this.f133254e.setValue(this.f133253d.M6());
        return oh5.f0.f319900a;
    }
}
