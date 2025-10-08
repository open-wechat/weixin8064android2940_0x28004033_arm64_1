package com.tencent.mm.plugin.biz;

import androidx.lifecycle.c1;
import bu0.x2;
import com.tencent.mm.autogen.mmdata.rpt.BizQualityReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h1;
import com.tencent.mm.storage.y0;
import ht4.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lt4.d0;
import lt4.g0;
import nt0.aa;
import rg0.j1;
import rj1.f0;

/* loaded from: classes7.dex */
public class p implements Runnable {
    public p(q qVar) {
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        c1 c1VarA;
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(aa.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(aa.class);
        }
        i0 i0VarL2 = ((aa) c1VarA).L2();
        if (i0VarL2 == null) {
            m2.s("PluginBiz", "INewBizDataDB == null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        lt4.i0 i0Var = gl.j1.M;
        g0 g0VarA = i0Var.h(gl.j1.N.h()).a();
        int iM = g0VarA.m(i0VarL2);
        int iM2 = g0VarA.m(j1.u().f345459f);
        if (iM >= 50 || iM >= iM2) {
            return;
        }
        m2.j("PluginBiz", "start migrateOldDb", null);
        d0 d0VarI = i0Var.i();
        d0VarI.e(gl.j1.P.u());
        d0VarI.c(50, 0);
        List listK = d0VarI.a().k(j1.u().f345459f, y0.class);
        BizQualityReportStruct bizQualityReportStruct = new BizQualityReportStruct();
        bizQualityReportStruct.f52714e = 1L;
        bizQualityReportStruct.k();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1378L, 21L, 1L, false);
        Iterator it = ((ArrayList) listK).iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            y0Var.getClass();
            new it4.c(y0Var, true, null, null, "MicroMsg.SDK.BaseBizTimeLineInfo").a(i0VarL2);
        }
        m2.j("PluginBiz", "sql duration statistic: loop -> %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        f0 f0Var = (f0) ((sj1.u) j1.s(sj1.u.class));
        f0Var.getClass();
        f0Var.j().C(String.valueOf("Biz_" + j1.b().j() + "_UserHasMigrateUnEncryptBizDb"), true);
        BizQualityReportStruct bizQualityReportStruct2 = new BizQualityReportStruct();
        bizQualityReportStruct2.f52714e = 2L;
        bizQualityReportStruct2.k();
        h1 h1VarRa = x2.Ra();
        if (h1VarRa != null) {
            h1VarRa.J1();
        }
    }
}
