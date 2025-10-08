package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class a3 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tv0.x f174853d;

    public a3(y0 y0Var, tv0.x xVar) {
        this.f174853d = xVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "report oreh logbuffer(13927)", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(13927, this.f174853d);
        g0Var.idkeyStat(457L, 0L, 1L, false);
        return 0;
    }
}
