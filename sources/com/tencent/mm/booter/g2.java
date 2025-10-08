package com.tencent.mm.booter;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes4.dex */
public abstract class g2 {
    public static void a() {
        try {
            if (rg0.j1.a() && !rg0.m.s()) {
                com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_OS_INFO_REPORT_LONG_SYNC;
                if (x8.H1(x8.k1((Long) r2VarQ.m(y2Var, null), 0L)) < 86400) {
                    return;
                }
                boolean zA = vn.a1.a();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new IDKey(1776, 100, 1));
                if (zA) {
                    arrayList.add(new IDKey(1776, 101, 1));
                } else {
                    arrayList.add(new IDKey(1776, 102, 1));
                }
                ql3.f.INSTANCE.b(arrayList, false);
                n8.b().q().x(y2Var, Long.valueOf(x8.i1()));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostTaskReportOSInfo", "report PostTaskReportOSInfo done ", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PostTaskReportOSInfo", th6, "", new Object[0]);
        }
    }
}
