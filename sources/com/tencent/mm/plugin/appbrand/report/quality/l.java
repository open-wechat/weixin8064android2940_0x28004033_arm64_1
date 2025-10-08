package com.tencent.mm.plugin.appbrand.report.quality;

import com.eclipsesource.mmv8.V8;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityAndroidPageContainerCostStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityCGISpeedStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityLibInjectStruct;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.p9;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import gl.d4;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes8.dex */
public abstract class l {
    public final void a(l5 pagecontainer) {
        kotlin.jvm.internal.o.g(pagecontainer, "pagecontainer");
        if (pagecontainer.getRuntime() instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t) {
            return;
        }
        WeAppQualityAndroidPageContainerCostStruct weAppQualityAndroidPageContainerCostStruct = new WeAppQualityAndroidPageContainerCostStruct();
        QualitySessionRuntime qualitySessionRuntimeB = c.b(pagecontainer.getAppId(), true);
        if (qualitySessionRuntimeB == null) {
            qualitySessionRuntimeB = null;
        } else if (qualitySessionRuntimeB.G > 0) {
            weAppQualityAndroidPageContainerCostStruct.f59469d = weAppQualityAndroidPageContainerCostStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
            weAppQualityAndroidPageContainerCostStruct.f59470e = weAppQualityAndroidPageContainerCostStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
            weAppQualityAndroidPageContainerCostStruct.f59471f = qualitySessionRuntimeB.f83047i;
            int i16 = qualitySessionRuntimeB.f83044f;
            weAppQualityAndroidPageContainerCostStruct.f59472g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.p.demo : fl.p.debug : fl.p.release;
            weAppQualityAndroidPageContainerCostStruct.f59473h = qualitySessionRuntimeB.f83045g;
            weAppQualityAndroidPageContainerCostStruct.f59475j = qualitySessionRuntimeB.f83046h;
            weAppQualityAndroidPageContainerCostStruct.f59476k = qualitySessionRuntimeB.G;
            long jCurrentTimeMillis = System.currentTimeMillis();
            weAppQualityAndroidPageContainerCostStruct.f59477l = jCurrentTimeMillis;
            weAppQualityAndroidPageContainerCostStruct.f59474i = jCurrentTimeMillis - weAppQualityAndroidPageContainerCostStruct.f59476k;
            u2 currentPage = pagecontainer.getCurrentPage();
            p5 currentPageView = currentPage != null ? currentPage.getCurrentPageView() : null;
            weAppQualityAndroidPageContainerCostStruct.f59478m = e(currentPageView instanceof h7 ? (h7) currentPageView : null);
            weAppQualityAndroidPageContainerCostStruct.k();
        }
        pagecontainer.getAppId();
        if (qualitySessionRuntimeB == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }

    public final void b(com.tencent.mm.plugin.appbrand.service.c0 service, String str, long j16, boolean z16, long j17, long j18, Object obj) {
        String strZ0;
        int i16;
        kotlin.jvm.internal.o.g(service, "service");
        ICommLibReader iCommLibReaderZ = service.z();
        if (iCommLibReaderZ == null || (strZ0 = iCommLibReaderZ.Z0()) == null) {
            strZ0 = "invalid";
        }
        fk.k1 k1Var = obj instanceof fk.k1 ? (fk.k1) obj : null;
        m2.j("MicroMsg.AppBrandQualitySystemKVProtocol", "Inject MainContextLibScript[" + str + "] Succeed wx.version = " + strZ0 + ", appId = " + service.getAppId(), null);
        if (service.a0() || service.isRunning()) {
            WeAppQualityLibInjectStruct weAppQualityLibInjectStructG = c.f83077a.g(service);
            weAppQualityLibInjectStructG.p(str);
            weAppQualityLibInjectStructG.f59661p = j16;
            weAppQualityLibInjectStructG.f59663r = (k1Var == null || (i16 = k1Var.codeCacheStatus) < 0 || i16 >= 7) ? 4 : com.tencent.mm.plugin.appbrand.jsruntime.l0.f79088v0[i16];
            weAppQualityLibInjectStructG.f59664s = service.O0() ? 1L : 0L;
            weAppQualityLibInjectStructG.f59665t = k1Var != null ? k1Var.flatJSCompileCost : 0L;
            weAppQualityLibInjectStructG.f59667v = k1Var != null ? k1Var.f230025c : 0;
            if (k1Var != null) {
                j17 = k1Var.f230023a;
            }
            weAppQualityLibInjectStructG.f59656k = j17;
            if (k1Var != null) {
                j18 = k1Var.f230024b;
            }
            weAppQualityLibInjectStructG.f59657l = j18;
            weAppQualityLibInjectStructG.f59654i = j18 - j17;
            weAppQualityLibInjectStructG.f59666u = weAppQualityLibInjectStructG.b("engineVersion", V8.getV8Version(), true);
            weAppQualityLibInjectStructG.k();
        }
    }

    public final void c(String str, String str2, WeAppQualityCGISpeedStruct weAppQualityCGISpeedStruct, String instanceId) {
        kotlin.jvm.internal.o.g(weAppQualityCGISpeedStruct, "weAppQualityCGISpeedStruct");
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        if (str == null) {
            str = "";
        }
        weAppQualityCGISpeedStruct.f59521e = weAppQualityCGISpeedStruct.b("appid", str, true);
        weAppQualityCGISpeedStruct.f59520d = weAppQualityCGISpeedStruct.b("instanceId", instanceId, true);
        if (str2 == null) {
            str2 = "";
        }
        weAppQualityCGISpeedStruct.f59522f = weAppQualityCGISpeedStruct.b(d4.COL_USERNAME, str2, true);
        weAppQualityCGISpeedStruct.k();
    }

    public final long d() {
        try {
            com.tencent.xweb.f1 currentModuleWebCoreType = WebView.getCurrentModuleWebCoreType();
            int i16 = currentModuleWebCoreType == null ? -1 : j.f83121a[currentModuleWebCoreType.ordinal()];
            int iE = 0;
            if (i16 != -1 && i16 != 1) {
                if (i16 == 2) {
                    iE = gg5.f.e();
                } else if (i16 != 3) {
                    if (i16 != 4 && i16 != 5) {
                        throw new oh5.j();
                    }
                    iE = XWalkEnvironment.d();
                }
            }
            return iE;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public final long e(h7 h7Var) {
        p9 p9VarJ2 = h7Var != null ? h7Var.j2() : null;
        int i16 = -1;
        if (p9VarJ2 != null) {
            if (p9VarJ2.isSysKernel()) {
                i16 = 4;
            } else if (p9VarJ2.isXWalkKernel()) {
                i16 = 3;
            }
        }
        return i16;
    }
}
