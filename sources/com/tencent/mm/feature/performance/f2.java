package com.tencent.mm.feature.performance;

import com.tencent.matrix.mallctl.MallCtl;

/* loaded from: classes11.dex */
public class f2 implements rh.a {
    public f2(c2 c2Var) {
    }

    @Override // rh.a
    public void a(int i16) {
        c();
    }

    @Override // rh.a
    public void b() {
        c();
    }

    public final void c() {
        if (!eo.q.b("xperf")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "xperf Expansion NOT installed", null);
            return;
        }
        try {
            int iD = MallCtl.d();
            int i16 = 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "doMallOpt = %d", Integer.valueOf(iD));
            if (iD == -2) {
                i16 = 4;
            } else if (iD == -1) {
                i16 = 3;
            } else if (iD == 0) {
                i16 = 0;
            } else if (iD != 1) {
                i16 = -1;
            }
            ql3.f.INSTANCE.s(1939, i16);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PluginPerformance", th6, "doMallOpt failed", new Object[0]);
        }
    }
}
