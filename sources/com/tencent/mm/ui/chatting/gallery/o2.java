package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class o2 extends com.tencent.mm.plugin.webview.ui.tools.media.y0 {

    /* renamed from: l */
    public long f189210l;

    /* renamed from: m */
    public final int f189211m;

    public o2() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f189210l = jCurrentTimeMillis;
        this.f189211m = (int) (jCurrentTimeMillis / 1000);
    }

    public final void c(com.tencent.mm.storage.i8 i8Var, int i16) {
        if (i8Var == null || !i8Var.P2()) {
            return;
        }
        b(m0.r(i8Var), i16, this.f189211m, 101);
    }

    public final void d(ImageGalleryUI ui6, int i16, int i17) {
        com.tencent.mm.storage.i8 i8VarY;
        rn0.g1 g1VarR;
        m0 m0Var;
        ga gaVarJ;
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var;
        kotlin.jvm.internal.o.g(ui6, "ui");
        int i18 = this.f189211m;
        if (i16 > 0 && (i8VarY = ui6.f188641h.y(i16)) != null && i8VarY.P2() && (g1VarR = m0.r(i8VarY)) != null) {
            this.f175776d = (int) (System.currentTimeMillis() - this.f189210l);
            n0 n0Var = ui6.f188641h;
            this.f175775c = (n0Var == null || (m0Var = n0Var.f189148p) == null || (gaVarJ = m0Var.j(i16)) == null || (w3Var = gaVarJ.f188966p) == null) ? 0 : w3Var.getCurrentPosition();
            b(g1VarR, 2, i18, 101);
        }
        if (i17 > 0) {
            o2 o2Var = ui6.f188711z;
            if (i16 > 0) {
                o2Var.f175781i = 0;
            } else {
                o2Var.f175781i = 1;
            }
            com.tencent.mm.storage.i8 i8VarY2 = ui6.f188641h.y(i17);
            if (i8VarY2 == null || !i8VarY2.P2()) {
                return;
            }
            this.f189210l = System.currentTimeMillis();
            this.f175778f = ui6.getIntent().getIntExtra("KOpenArticleSceneFromScene", 1);
            this.f175779g = 10000;
            rn0.g1 g1VarR2 = m0.r(i8VarY2);
            if (g1VarR2 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryMpVideoReport", "report17537 mpShareVideoInfo is null", null);
            } else {
                this.f175780h = nt0.b2.H(g1VarR2.f399823p);
                b(g1VarR2, 1, i18, 101);
            }
        }
    }
}
