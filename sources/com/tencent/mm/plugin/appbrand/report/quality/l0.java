package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.appbrand.report.model.kv_14609;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class l0 {
    public static final void a(QualitySession qualitySession, kv_14609 kv14609, k11.b downloadRequest, CdnLogic.WebPageProfile profile, String str, long j16, long j17, long j18, long j19, Map map) {
        kotlin.jvm.internal.o.g(kv14609, "kv14609");
        kotlin.jvm.internal.o.g(downloadRequest, "downloadRequest");
        kotlin.jvm.internal.o.g(profile, "profile");
        ah0.v.K("AppBrand.PkgDownloadProfileReportUtils.report", false, new k0(qualitySession, kv14609, downloadRequest, profile, str, j16, j17, j18, j19, map));
    }
}
