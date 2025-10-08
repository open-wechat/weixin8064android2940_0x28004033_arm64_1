package com.tencent.mm.plugin.finder.view;

/* loaded from: classes9.dex */
public final class fc {
    public fc(kotlin.jvm.internal.i iVar) {
    }

    public final void a() {
        ((mo2.i) ((m00.n0) bv4.n0.c(m00.n0.class))).getClass();
        if (!rg0.j1.a()) {
            int i16 = FinderLiveOnliveWidget.G;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveOnliveWidget", "loadPagLib account is not ready", null);
        } else {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1279L, 200L, 1L);
            ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).ga("pag");
            g0Var.B(1279L, 201L, 1L);
        }
    }
}
