package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class z3 implements com.tencent.mm.plugin.game.model.z {

    /* renamed from: a */
    public final /* synthetic */ GameInstalledView f133442a;

    public z3(GameInstalledView gameInstalledView) {
        this.f133442a = gameInstalledView;
    }

    @Override // com.tencent.mm.plugin.game.model.z
    public void a(int i16, String str, boolean z16) {
        if (i16 != 3) {
            return;
        }
        com.tencent.mm.plugin.game.model.a aVarAa = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).aa();
        GameInstalledView gameInstalledView = this.f133442a;
        aVarAa.a(gameInstalledView.f132454h);
        gameInstalledView.b(false);
    }
}
