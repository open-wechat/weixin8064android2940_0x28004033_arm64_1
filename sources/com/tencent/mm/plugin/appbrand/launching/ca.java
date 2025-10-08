package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import wq4.u20;

/* loaded from: classes8.dex */
public final class ca {

    /* renamed from: a */
    public static final /* synthetic */ ca f79664a = new ca();

    public final void a(u3 u3Var, ModularizingPkgRetrieverContract$SharedIPCCallArgs sharedArgs, List moduleNameList, di5.l onSuccess, di5.l onProgress, di5.p onError, Executor executor, y6 y6Var) {
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        kotlin.jvm.internal.o.g(sharedArgs, "sharedArgs");
        kotlin.jvm.internal.o.g(moduleNameList, "moduleNameList");
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onError, "onError");
        int i16 = sharedArgs.f79582f;
        e8 e8Var = e8.f79710a;
        boolean z16 = sharedArgs.f79585i;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = sharedArgs.f79583g;
        String str = sharedArgs.f79580d;
        Map mapB = e8Var.b(wxaAttributes$WxaVersionInfo, str, z16);
        QualitySession qualitySession = sharedArgs.f79589p;
        boolean z17 = sharedArgs.f79586m || !p5.f80007b.a(sharedArgs.f79584h, sharedArgs.f79587n);
        q7 q7Var = q7.f80207d;
        QualitySession reportQualitySession = sharedArgs.f79589p;
        kotlin.jvm.internal.o.g(reportQualitySession, "reportQualitySession");
        u20 u20Var = new u20();
        u20Var.f411237d = reportQualitySession.f83046h;
        boolean z18 = sharedArgs.f79590q;
        u20Var.f411238e = z18;
        u20Var.f411239f = 1;
        k3 w7Var = reportQualitySession.f83045g == 1004 ? new w7(false, reportQualitySession, u20Var, q7Var) : new b8(reportQualitySession, u20Var, q7Var);
        Map map = sharedArgs.f79588o;
        u20 u20Var2 = new u20();
        u20Var2.f411237d = reportQualitySession.f83046h;
        u20Var2.f411238e = z18;
        u20Var2.f411239f = sharedArgs.f79591r ? 1 : 101;
        u3Var.a(str, wxaAttributes$WxaVersionInfo, i16, moduleNameList, mapB, qualitySession, onSuccess, onProgress, onError, z17, u20Var2, w7Var, map, executor, y6Var);
    }
}
