package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.plugin.appbrand.jsapi.x1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public abstract class f {
    public static void a(int i16, String str, d dVar) {
        if (!a3.q()) {
            AdReportCgiHelper$AdReportCgiParams adReportCgiHelper$AdReportCgiParams = new AdReportCgiHelper$AdReportCgiParams();
            adReportCgiHelper$AdReportCgiParams.f82829d = i16;
            adReportCgiHelper$AdReportCgiParams.f82830e = str;
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, adReportCgiHelper$AdReportCgiParams, e.class, new b(dVar));
            return;
        }
        if (bv4.n0.c(cw3.y.class) != null) {
            ((pq3.c) ((cw3.y) bv4.n0.c(cw3.y.class))).aa(i16, str, (int) x8.i1());
        }
        if (dVar != null) {
            x1 x1Var = (x1) dVar;
            x1Var.f78975a.a(x1Var.f78976b, x1Var.f78977c.o("ok"));
        }
    }
}
