package com.tencent.mm.plugin.ipcall.ui;

import com.tencent.mm.plugin.voip.model.v2protocal;

/* loaded from: classes13.dex */
public class h6 implements i2 {
    public h6(l6 l6Var) {
    }

    @Override // com.tencent.mm.plugin.ipcall.ui.i2
    public void a(boolean z16) {
        if (com.tencent.mm.plugin.ipcall.model.r.Ia().f134012a == 5) {
            v2protocal v2protocalVar = com.tencent.mm.plugin.ipcall.model.r.ma().f387172a;
            int iE = z16 ? v2protocalVar.E(412) : v2protocalVar.E(413);
            if (iE < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallEngineManager", "tryMuteMicrophone ret:" + iE, null);
            }
            com.tencent.mm.plugin.ipcall.model.r.ga().f376886b.f359549m.b(z16);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12057, 1, 0, 0, 0);
        }
    }
}
