package com.tencent.mm.plugin.appbrand.app;

import tq4.bg;
import tq4.hg;
import tq4.ig;
import tq4.jg;
import tq4.kg;
import tq4.rh;

/* loaded from: classes11.dex */
public class m9 implements tf1.l {
    @Override // tf1.l
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        if (kgVar != null && (kgVar instanceof ig)) {
            com.tencent.mm.plugin.appbrand.appusage.c1 c1VarG0 = com.tencent.mm.plugin.appbrand.appusage.c1.G0();
            c1VarG0.getClass();
            zc1.k0.a().postToWorker(new com.tencent.mm.plugin.appbrand.appusage.t0(c1VarG0));
            com.tencent.mm.plugin.appbrand.appcache.q7.a(true, null);
        }
        if (z16 && (jgVar instanceof bg) && jgVar.getSceneStatus() == 12) {
            com.tencent.mm.plugin.appbrand.appcache.q7.a(true, null);
        }
        if (!((jgVar instanceof hg) && jgVar.getSceneStatus() == 1) && (jgVar instanceof bg)) {
            jgVar.getSceneStatus();
        }
    }

    @Override // tf1.l
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
    }
}
