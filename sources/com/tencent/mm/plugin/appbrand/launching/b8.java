package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySplitCodeLibStatisStruct;
import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.ArrayList;
import wq4.u20;

/* loaded from: classes8.dex */
public final class b8 extends o7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QualitySession f79641a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u20 f79642b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f79643c;

    public b8(QualitySession qualitySession, u20 u20Var, di5.l lVar) {
        this.f79641a = qualitySession;
        this.f79642b = u20Var;
        this.f79643c = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void a(m6 request, int i16, String str) {
        kotlin.jvm.internal.o.g(request, "request");
        this.f79643c.invoke(request);
        if (ph5.z.D(na5.a.f309580c, request.f79902f)) {
            WeAppQualitySplitCodeLibStatisStruct weAppQualitySplitCodeLibStatisStruct = new WeAppQualitySplitCodeLibStatisStruct();
            f(weAppQualitySplitCodeLibStatisStruct, this.f79641a);
            weAppQualitySplitCodeLibStatisStruct.f59813k = weAppQualitySplitCodeLibStatisStruct.b("networkType", com.tencent.mm.plugin.appbrand.report.n2.c(null, 1, null), true);
            weAppQualitySplitCodeLibStatisStruct.f59810h = weAppQualitySplitCodeLibStatisStruct.b("Provider", request.f79900d, true);
            u6 u6Var = request.f79904h;
            if (u6Var instanceof t6) {
                weAppQualitySplitCodeLibStatisStruct.f59811i = ((t6) u6Var).f80321a;
                int[] iArrB = com.tencent.mm.plugin.appbrand.app.h9.ga().B(request.h().toString());
                if (iArrB == null) {
                    weAppQualitySplitCodeLibStatisStruct.f59812j = 2L;
                } else {
                    ArrayList arrayList = new ArrayList();
                    int length = iArrB.length;
                    for (int i17 = 0; i17 < length; i17++) {
                        int i18 = iArrB[i17];
                        if (!(i18 == u6Var.a())) {
                            arrayList.add(Integer.valueOf(i18));
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        weAppQualitySplitCodeLibStatisStruct.f59812j = 4L;
                    }
                }
            } else {
                weAppQualitySplitCodeLibStatisStruct.f59811i = 0L;
                weAppQualitySplitCodeLibStatisStruct.f59812j = 2L;
            }
            weAppQualitySplitCodeLibStatisStruct.k();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void d(m6 request, n6 response) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        u6 u6Var = request.f79904h;
        boolean z16 = u6Var instanceof s6;
        int[] iArr = na5.a.f309580c;
        QualitySession qualitySession = this.f79641a;
        int i16 = request.f79902f;
        String str = request.f79900d;
        if (z16 && !((s6) u6Var).f80294b && ph5.z.D(iArr, i16)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils.defaultBatchReporter", "onPkgCached, will update plugin(" + str + ") to latest in background...", null);
            ah0.v.J(null, new a8(request, qualitySession, this.f79642b, qualitySession.f83042d, this, response));
        }
        if (ph5.z.D(iArr, i16)) {
            WeAppQualitySplitCodeLibStatisStruct weAppQualitySplitCodeLibStatisStruct = new WeAppQualitySplitCodeLibStatisStruct();
            f(weAppQualitySplitCodeLibStatisStruct, qualitySession);
            weAppQualitySplitCodeLibStatisStruct.f59813k = weAppQualitySplitCodeLibStatisStruct.b("networkType", com.tencent.mm.plugin.appbrand.report.n2.c(null, 1, null), true);
            weAppQualitySplitCodeLibStatisStruct.f59810h = weAppQualitySplitCodeLibStatisStruct.b("Provider", str, true);
            IPkgInfo iPkgInfo = response.f79930a;
            weAppQualitySplitCodeLibStatisStruct.f59811i = iPkgInfo.pkgVersion();
            weAppQualitySplitCodeLibStatisStruct.f59812j = 3L;
            weAppQualitySplitCodeLibStatisStruct.k();
            com.tencent.mm.plugin.appbrand.appcache.w5.b(str, iPkgInfo.pkgVersion());
        }
        g(qualitySession, request, response);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void e(m6 request, n6 response) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        if (ph5.z.D(na5.a.f309580c, request.f79902f)) {
            com.tencent.mm.plugin.appbrand.appcache.w5.b(request.f79900d, response.f79930a.pkgVersion());
        }
    }
}
