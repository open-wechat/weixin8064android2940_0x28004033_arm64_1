package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityPackageReuseStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySplitCodeLibStatisStruct;
import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;

/* loaded from: classes8.dex */
public abstract class o7 implements k3 {
    public final void f(WeAppQualitySplitCodeLibStatisStruct weAppQualitySplitCodeLibStatisStruct, QualitySession session) {
        kotlin.jvm.internal.o.g(weAppQualitySplitCodeLibStatisStruct, "<this>");
        kotlin.jvm.internal.o.g(session, "session");
        weAppQualitySplitCodeLibStatisStruct.f59806d = weAppQualitySplitCodeLibStatisStruct.b("AppId", session.f83043e, true);
        weAppQualitySplitCodeLibStatisStruct.f59807e = session.f83047i;
        int i16 = session.f83044f;
        weAppQualitySplitCodeLibStatisStruct.f59808f = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.f0.demo : fl.f0.debug : fl.f0.release;
        weAppQualitySplitCodeLibStatisStruct.f59809g = session.f83045g;
        weAppQualitySplitCodeLibStatisStruct.f59814l = weAppQualitySplitCodeLibStatisStruct.b("InstanceId", session.f83042d, true);
        weAppQualitySplitCodeLibStatisStruct.f59815m = session.f83046h;
    }

    public final void g(QualitySession reportQualitySession, m6 request, n6 response) {
        kotlin.jvm.internal.o.g(reportQualitySession, "reportQualitySession");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        q6 q6Var = response.f79931b;
        boolean z16 = q6Var instanceof o6;
        IPkgInfo iPkgInfo = response.f79930a;
        if (!z16 || ((o6) q6Var).f79982a == 0) {
            if ((q6Var instanceof o6) && ((o6) q6Var).f79982a == 0) {
                p11.b bVar = (p11.b) com.tencent.mm.plugin.appbrand.app.h9.Ma(p11.b.class);
                String str = reportQualitySession.f83042d;
                String str2 = request.f79900d;
                int iPkgVersion = iPkgInfo.pkgVersion();
                int i16 = request.f79902f;
                String str3 = request.f79901e;
                bVar.getClass();
                ah0.v.K("MicroMsg.AppBrand.PredownloadGetCodeStatStorage__report", true, new p11.a(bVar, str, str2, iPkgVersion, i16, str3));
                return;
            }
            return;
        }
        WeAppQualityPackageReuseStruct weAppQualityPackageReuseStruct = new WeAppQualityPackageReuseStruct();
        weAppQualityPackageReuseStruct.f59692d = weAppQualityPackageReuseStruct.b("InstanceId", reportQualitySession.f83042d, true);
        weAppQualityPackageReuseStruct.f59693e = weAppQualityPackageReuseStruct.b("AppId", reportQualitySession.f83043e, true);
        weAppQualityPackageReuseStruct.f59694f = reportQualitySession.f83047i;
        weAppQualityPackageReuseStruct.f59695g = reportQualitySession.f83044f;
        weAppQualityPackageReuseStruct.f59696h = reportQualitySession.f83046h;
        weAppQualityPackageReuseStruct.f59697i = weAppQualityPackageReuseStruct.b("md5", iPkgInfo.checksumMd5(), true);
        weAppQualityPackageReuseStruct.f59698j = weAppQualityPackageReuseStruct.b("moduleName", request.f79901e, true);
        weAppQualityPackageReuseStruct.f59699k = request.f79902f;
        int i17 = ((o6) q6Var).f79982a;
        if (i17 == 1) {
            weAppQualityPackageReuseStruct.f59700l = 1L;
        } else if (i17 == 2) {
            weAppQualityPackageReuseStruct.f59700l = 2L;
            u6 u6Var = request.f79904h;
            t6 t6Var = u6Var instanceof t6 ? (t6) u6Var : null;
            weAppQualityPackageReuseStruct.f59701m = weAppQualityPackageReuseStruct.b("resue_reason", t6Var != null ? Long.valueOf(t6Var.f80322b).toString() : null, true);
        }
        weAppQualityPackageReuseStruct.k();
    }
}
