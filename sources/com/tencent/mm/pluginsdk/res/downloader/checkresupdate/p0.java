package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.repairer.config.global.RepairerConfigCheckResUpdateTimeInterval;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import nt0.kc;
import qp4.m1;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class p0 {
    public static void a(int i16) {
        m2.j("MicroMsg.ResDownloader.PostTaskCheckResUpdateScene", "doCheck %s", Integer.valueOf(i16));
        j1.n().f345592b.g(new k0());
        if (j1.b().m()) {
            long jC = kc.c();
            j1.u().d().x(y2.USERINFO_RES_DOWNLOADER_CHECK_RES_LAST_CHECK_TIME_LONG, Long.valueOf(jC));
            m2.j("MicroMsg.ResDownloader.PostTaskCheckResUpdateScene", "refreshCheckTime %s %s", Long.valueOf(jC), m1.e(jC));
        }
    }

    public static void b() {
        if (j1.b().m()) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            us4.b bVar = new us4.b("MicroMsg.ResDownloader.PostTaskCheckResUpdateScene", kc.c(), x8.k1((Long) j1.u().d().m(y2.USERINFO_RES_DOWNLOADER_CHECK_RES_LAST_CHECK_TIME_LONG, null), 0L), ((Math.abs(j1.b().h() % 2) * 3600) + 86400) * 1000);
            try {
                String strE = ho.m.a().e(new RepairerConfigCheckResUpdateTimeInterval());
                if (!strE.isEmpty()) {
                    String[] strArrSplit = strE.split(";");
                    if (strArrSplit.length > 0) {
                        for (String str : strArrSplit) {
                            bVar.a(str);
                        }
                    }
                }
                m2.j("MicroMsg.ResDownloader.PostTaskCheckResUpdateScene", "apply exptConfigStr %s", strE);
            } catch (Throwable th6) {
                m2.n("MicroMsg.ResDownloader.PostTaskCheckResUpdateScene", th6, "run", new Object[0]);
            }
            if (bVar.b()) {
                a(0);
            }
        }
    }
}
