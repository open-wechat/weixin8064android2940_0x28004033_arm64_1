package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

@ve0.a
/* loaded from: classes.dex */
final class e implements com.tencent.mm.ipcinvoker.j {
    private e() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AdReportCgiHelper$AdReportCgiParams adReportCgiHelper$AdReportCgiParams = (AdReportCgiHelper$AdReportCgiParams) obj;
        m2.j("MicroMsg.AdReportCgiHelper", "report kvId:%d str:%s", Integer.valueOf(adReportCgiHelper$AdReportCgiParams.f82829d), adReportCgiHelper$AdReportCgiParams.f82830e);
        int i16 = adReportCgiHelper$AdReportCgiParams.f82829d;
        String str = adReportCgiHelper$AdReportCgiParams.f82830e;
        if (bv4.n0.c(cw3.y.class) != null) {
            ((pq3.c) ((cw3.y) bv4.n0.c(cw3.y.class))).aa(i16, str, (int) x8.i1());
        }
        rVar.a(new IPCVoid());
    }
}
