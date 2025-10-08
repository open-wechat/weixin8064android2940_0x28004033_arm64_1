package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class q2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f131320d;

    /* renamed from: e */
    public final /* synthetic */ String f131321e;

    public q2(s2 s2Var, String str, String str2) {
        this.f131320d = str;
        this.f131321e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgVersion wepkgVersionD = com.tencent.mm.plugin.wepkg.model.o0.d(this.f131320d);
        if (wepkgVersionD == null || x8.K0(wepkgVersionD.f178161g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "wepkgVersion not exists or pkgPath is empty", null);
            return;
        }
        r6 r6Var = new r6(wepkgVersionD.f178161g);
        if (!r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "wepkg file not exists", null);
            return;
        }
        com.tencent.mm.plugin.wepkg.model.o oVar = new com.tencent.mm.plugin.wepkg.model.o(r6Var);
        if (oVar.f178231b) {
            Iterator it = oVar.c().iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.wepkg.model.k kVar = (com.tencent.mm.plugin.wepkg.model.k) it.next();
                if (kVar.f178215a.equals(this.f131321e)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "patchId does not match", null);
                    com.tencent.mm.plugin.wepkg.model.j.a(kVar);
                }
            }
        }
    }
}
