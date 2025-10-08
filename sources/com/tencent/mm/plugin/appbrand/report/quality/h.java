package com.tencent.mm.plugin.appbrand.report.quality;

import com.eclipsesource.mmv8.V8;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityAndroidMagicBrushCreateCostStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityAppServiceInitStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityLibInjectStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityRuntimeStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemGetDownloadCGIStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityWebviewInitStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.AbsReader;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.AppStartupPerformanceReportBundle;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.report.model.kv_14609;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h extends l {
    public final void f(WeAppQualityLibInjectStruct weAppQualityLibInjectStruct, com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        int i16;
        if (tVar != null) {
            com.tencent.mm.plugin.appbrand.report.j0 j0VarA = com.tencent.mm.plugin.appbrand.report.j0.a(tVar);
            switch (j0VarA.ordinal()) {
                case 0:
                    i16 = 1;
                    break;
                case 1:
                    i16 = 2;
                    break;
                case 2:
                    i16 = 3;
                    break;
                case 3:
                    i16 = 4;
                    break;
                case 4:
                    i16 = 6;
                    break;
                case 5:
                    i16 = 5;
                    break;
                case 6:
                    i16 = 102;
                    break;
                case 7:
                    i16 = 103;
                    break;
                case 8:
                    i16 = 104;
                    break;
                default:
                    i16 = 0;
                    break;
            }
            weAppQualityLibInjectStruct.f59662q = i16;
            if (!(tVar instanceof za)) {
                if (ym5.a.b(com.tencent.mm.plugin.appbrand.report.j0.f82807m, j0VarA)) {
                    weAppQualityLibInjectStruct.f59666u = weAppQualityLibInjectStruct.b("engineVersion", V8.getV8Version(), true);
                }
            } else {
                weAppQualityLibInjectStruct.f59666u = weAppQualityLibInjectStruct.b("engineVersion", d() + "", true);
            }
        }
    }

    public WeAppQualityLibInjectStruct g(com.tencent.mm.plugin.appbrand.y yVar) {
        WeAppQualityLibInjectStruct weAppQualityLibInjectStructH = h(yVar.a0(), yVar.getRuntime(), yVar.getF139120e());
        if (weAppQualityLibInjectStructH == null) {
            return null;
        }
        weAppQualityLibInjectStructH.f59660o = weAppQualityLibInjectStructH.b("libVersion", yVar.z().Z0(), true);
        if (yVar.z() instanceof AbsReader) {
            weAppQualityLibInjectStructH.f59668w = weAppQualityLibInjectStructH.b("expt", ((AbsReader) yVar.z()).M1().a(), true);
        }
        return weAppQualityLibInjectStructH;
    }

    public final WeAppQualityLibInjectStruct h(boolean z16, AppBrandRuntime appBrandRuntime, com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        WeAppQualityLibInjectStruct weAppQualityLibInjectStruct = new WeAppQualityLibInjectStruct();
        if (z16) {
            weAppQualityLibInjectStruct.f59658m = 1L;
        } else {
            QualitySessionRuntime qualitySessionRuntimeA = c.a(appBrandRuntime);
            if (qualitySessionRuntimeA == null) {
                return null;
            }
            weAppQualityLibInjectStruct.f59650e = weAppQualityLibInjectStruct.b("AppId", qualitySessionRuntimeA.f83043e, true);
            weAppQualityLibInjectStruct.f59649d = weAppQualityLibInjectStruct.b("InstanceId", qualitySessionRuntimeA.f83042d, true);
            weAppQualityLibInjectStruct.f59652g = qualitySessionRuntimeA.f83044f;
            weAppQualityLibInjectStruct.f59653h = qualitySessionRuntimeA.f83045g;
            weAppQualityLibInjectStruct.f59651f = qualitySessionRuntimeA.f83047i;
            weAppQualityLibInjectStruct.f59655j = qualitySessionRuntimeA.f83046h;
            weAppQualityLibInjectStruct.f59658m = qualitySessionRuntimeA.a();
        }
        f(weAppQualityLibInjectStruct, tVar);
        return weAppQualityLibInjectStruct;
    }

    public void i(boolean z16, String str, long j16) {
        WeAppQualityAndroidMagicBrushCreateCostStruct weAppQualityAndroidMagicBrushCreateCostStruct = new WeAppQualityAndroidMagicBrushCreateCostStruct();
        if (!z16) {
            QualitySessionRuntime qualitySessionRuntimeB = c.b(str, true);
            if (qualitySessionRuntimeB == null) {
                return;
            }
            weAppQualityAndroidMagicBrushCreateCostStruct.f59461e = weAppQualityAndroidMagicBrushCreateCostStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
            weAppQualityAndroidMagicBrushCreateCostStruct.f59460d = weAppQualityAndroidMagicBrushCreateCostStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
            int i16 = qualitySessionRuntimeB.f83044f;
            weAppQualityAndroidMagicBrushCreateCostStruct.f59462f = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.o.demo : fl.o.debug : fl.o.release;
            weAppQualityAndroidMagicBrushCreateCostStruct.f59463g = qualitySessionRuntimeB.f83045g;
            weAppQualityAndroidMagicBrushCreateCostStruct.f59465i = qualitySessionRuntimeB.f83046h;
        }
        weAppQualityAndroidMagicBrushCreateCostStruct.f59466j = j16;
        long jI = weAppQualityAndroidMagicBrushCreateCostStruct.i();
        weAppQualityAndroidMagicBrushCreateCostStruct.f59467k = jI;
        weAppQualityAndroidMagicBrushCreateCostStruct.f59464h = jI - weAppQualityAndroidMagicBrushCreateCostStruct.f59466j;
        weAppQualityAndroidMagicBrushCreateCostStruct.f59468l = z16 ? 1L : 0L;
        weAppQualityAndroidMagicBrushCreateCostStruct.k();
    }

    public void j(String str, r1 r1Var) {
        QualitySessionRuntime qualitySessionRuntimeB = c.b(str, true);
        if (qualitySessionRuntimeB == null) {
            return;
        }
        WeAppQualityRuntimeStruct weAppQualityRuntimeStruct = new WeAppQualityRuntimeStruct();
        weAppQualityRuntimeStruct.f59751e = weAppQualityRuntimeStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
        weAppQualityRuntimeStruct.f59750d = weAppQualityRuntimeStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
        int i16 = qualitySessionRuntimeB.f83044f;
        weAppQualityRuntimeStruct.f59753g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.d0.demo : fl.d0.debug : fl.d0.release;
        weAppQualityRuntimeStruct.f59754h = qualitySessionRuntimeB.f83045g;
        weAppQualityRuntimeStruct.f59752f = qualitySessionRuntimeB.f83047i;
        weAppQualityRuntimeStruct.f59756j = qualitySessionRuntimeB.f83046h;
        weAppQualityRuntimeStruct.A = qualitySessionRuntimeB.B.get();
        weAppQualityRuntimeStruct.f59757k = 0L;
        weAppQualityRuntimeStruct.f59758l = 0L;
        weAppQualityRuntimeStruct.f59755i = 0L;
        weAppQualityRuntimeStruct.f59759m = r1Var.f83231a;
        weAppQualityRuntimeStruct.f59760n = Math.round(r1Var.f83232b);
        if (r1Var.f83233c != null) {
            weAppQualityRuntimeStruct.f59768v = r4.ordinal();
        } else {
            weAppQualityRuntimeStruct.f59768v = 0L;
        }
        weAppQualityRuntimeStruct.f59769w = r1Var.f83234d;
        weAppQualityRuntimeStruct.f59770x = r1Var.f83235e;
        weAppQualityRuntimeStruct.f59771y = r1Var.f83236f;
        weAppQualityRuntimeStruct.f59764r = r1Var.f83237g;
        weAppQualityRuntimeStruct.f59765s = r1Var.f83238h;
        weAppQualityRuntimeStruct.f59762p = r1Var.f83239i;
        weAppQualityRuntimeStruct.f59763q = r1Var.f83240j;
        weAppQualityRuntimeStruct.f59766t = r1Var.f83241k / 1000;
        weAppQualityRuntimeStruct.f59767u = r1Var.f83242l;
        weAppQualityRuntimeStruct.f59761o = r1Var.f83243m;
        weAppQualityRuntimeStruct.f59772z = r1Var.f83244n;
        weAppQualityRuntimeStruct.B = r1Var.f83245o;
        weAppQualityRuntimeStruct.C = r1Var.f83246p;
        weAppQualityRuntimeStruct.D = r1Var.f83247q;
        weAppQualityRuntimeStruct.E = r1Var.f83248r;
        weAppQualityRuntimeStruct.F = r1Var.f83249s;
        weAppQualityRuntimeStruct.G = r1Var.f83250t;
        weAppQualityRuntimeStruct.H = r1Var.f83251u;
        weAppQualityRuntimeStruct.I = r1Var.f83252v;
        ICommLibReader iCommLibReaderL2 = qualitySessionRuntimeB.f83052p.l2(false);
        weAppQualityRuntimeStruct.f59749J = weAppQualityRuntimeStruct.b("libVersion", iCommLibReaderL2 == null ? "" : iCommLibReaderL2.Z0(), true);
        weAppQualityRuntimeStruct.k();
    }

    public void k(com.tencent.mm.plugin.appbrand.y yVar, String str, long j16, long j17, boolean z16, long j18) {
        if (yVar.isRunning()) {
            WeAppQualityLibInjectStruct weAppQualityLibInjectStruct = new WeAppQualityLibInjectStruct();
            QualitySessionRuntime qualitySessionRuntimeB = c.b(yVar.getAppId(), true);
            if (qualitySessionRuntimeB == null) {
                return;
            }
            weAppQualityLibInjectStruct.f59650e = weAppQualityLibInjectStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
            weAppQualityLibInjectStruct.f59649d = weAppQualityLibInjectStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
            weAppQualityLibInjectStruct.f59652g = qualitySessionRuntimeB.f83044f;
            weAppQualityLibInjectStruct.f59653h = qualitySessionRuntimeB.f83045g;
            weAppQualityLibInjectStruct.f59651f = qualitySessionRuntimeB.f83047i;
            weAppQualityLibInjectStruct.f59655j = qualitySessionRuntimeB.f83046h;
            f(weAppQualityLibInjectStruct, yVar.getF139120e());
            String str2 = yVar instanceof p5 ? "WebView-wxConfigReady" : ((k6) yVar.getRuntime()).L1() ? "GameMainContext-wxConfigReady" : "MainContext-wxConfigReady";
            weAppQualityLibInjectStruct.p(str2);
            weAppQualityLibInjectStruct.f59661p = (str == null ? "" : str).length();
            weAppQualityLibInjectStruct.f59660o = weAppQualityLibInjectStruct.b("libVersion", yVar.z().Z0(), true);
            weAppQualityLibInjectStruct.f59664s = z16 ? 1L : 0L;
            weAppQualityLibInjectStruct.f59656k = j16;
            weAppQualityLibInjectStruct.f59657l = j17;
            weAppQualityLibInjectStruct.f59654i = j17 - j16;
            weAppQualityLibInjectStruct.f59665t = j18;
            if (yVar.z() instanceof AbsReader) {
                weAppQualityLibInjectStruct.f59668w = weAppQualityLibInjectStruct.b("expt", ((AbsReader) yVar.z()).M1().a(), true);
            }
            weAppQualityLibInjectStruct.k();
            com.tencent.mm.plugin.appbrand.performance.m.f(qualitySessionRuntimeB.f83043e, "JsInject", j16, j17, String.format("{ \"fileName\": \"%s\", \"fileSize\": %d }", str2, Long.valueOf(weAppQualityLibInjectStruct.f59661p)));
        }
    }

    public void l(com.tencent.mm.plugin.appbrand.task.v0 v0Var, String str, long j16, com.tencent.mm.plugin.appbrand.report.j0 j0Var) {
        WeAppQualityAppServiceInitStruct weAppQualityAppServiceInitStruct = new WeAppQualityAppServiceInitStruct();
        if (v0Var != null) {
            weAppQualityAppServiceInitStruct.f59508m = 1L;
            weAppQualityAppServiceInitStruct.f59510o = v0Var == com.tencent.mm.plugin.appbrand.task.v0.WAGAME ? 1L : 0L;
        } else {
            QualitySessionRuntime qualitySessionRuntimeB = c.b(str, true);
            if (qualitySessionRuntimeB == null) {
                return;
            }
            weAppQualityAppServiceInitStruct.f59500e = weAppQualityAppServiceInitStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
            weAppQualityAppServiceInitStruct.f59499d = weAppQualityAppServiceInitStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
            int i16 = qualitySessionRuntimeB.f83044f;
            weAppQualityAppServiceInitStruct.f59502g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.s.demo : fl.s.debug : fl.s.release;
            weAppQualityAppServiceInitStruct.f59503h = qualitySessionRuntimeB.f83045g;
            weAppQualityAppServiceInitStruct.f59501f = qualitySessionRuntimeB.f83047i;
            weAppQualityAppServiceInitStruct.f59505j = qualitySessionRuntimeB.f83046h;
            weAppQualityAppServiceInitStruct.f59508m = qualitySessionRuntimeB.a();
            weAppQualityAppServiceInitStruct.f59510o = qualitySessionRuntimeB.A ? 1L : 0L;
        }
        weAppQualityAppServiceInitStruct.f59506k = j16;
        long jI = weAppQualityAppServiceInitStruct.i();
        weAppQualityAppServiceInitStruct.f59507l = jI;
        weAppQualityAppServiceInitStruct.f59504i = jI - j16;
        int iOrdinal = j0Var.ordinal();
        if (iOrdinal == 0) {
            weAppQualityAppServiceInitStruct.f59509n = 1L;
        } else if (iOrdinal == 1) {
            weAppQualityAppServiceInitStruct.f59509n = 2L;
        } else if (iOrdinal == 2) {
            weAppQualityAppServiceInitStruct.f59509n = 3L;
        } else if (iOrdinal == 3) {
            weAppQualityAppServiceInitStruct.f59509n = 4L;
        } else if (iOrdinal == 4) {
            weAppQualityAppServiceInitStruct.f59509n = 6L;
        } else if (iOrdinal != 5) {
            weAppQualityAppServiceInitStruct.f59509n = 2147483647L;
        } else {
            weAppQualityAppServiceInitStruct.f59509n = 5L;
        }
        weAppQualityAppServiceInitStruct.f59511p = weAppQualityAppServiceInitStruct.b("engineVersion", V8.getV8Version(), true);
        weAppQualityAppServiceInitStruct.k();
        r31.b.f341769a.a(weAppQualityAppServiceInitStruct.f59499d, weAppQualityAppServiceInitStruct.f59500e, "JSVMInit", weAppQualityAppServiceInitStruct.f59506k, weAppQualityAppServiceInitStruct.f59507l, null);
    }

    public void m(k6 k6Var, QualitySessionRuntime qualitySessionRuntime, AppStartupPerformanceReportBundle appStartupPerformanceReportBundle) {
        if (appStartupPerformanceReportBundle == null) {
            m2.j("MicroMsg.AppBrandQualitySystem", "reportAppStartupPerformanceReportBundle, but bundle == null", null);
            return;
        }
        if (qualitySessionRuntime == null) {
            return;
        }
        if (appStartupPerformanceReportBundle.f79547u) {
            qualitySessionRuntime.K = true;
        }
        if (appStartupPerformanceReportBundle.f79548v) {
            qualitySessionRuntime.M = true;
        }
        if (appStartupPerformanceReportBundle.f79549w) {
            qualitySessionRuntime.N = true;
        }
        for (kv_14609 kv_14609Var : appStartupPerformanceReportBundle.f79535f) {
            kv_14609Var.getClass();
            String str = qualitySessionRuntime.f83042d;
            kv_14609Var.B = qualitySessionRuntime.f83045g;
            kv_14609Var.C = qualitySessionRuntime.f83046h;
            kv_14609Var.f82933e = qualitySessionRuntime;
            kv_14609Var.A = str;
            m2.j("MicroMsg.AppBrandQualitySystem", "reportKv14609 %s", kv_14609Var.toString());
            kv_14609Var.c();
        }
        for (WeAppQualitySystemGetDownloadCGIStruct weAppQualitySystemGetDownloadCGIStruct : appStartupPerformanceReportBundle.f79534e) {
            weAppQualitySystemGetDownloadCGIStruct.f59831e = weAppQualitySystemGetDownloadCGIStruct.b("AppId", qualitySessionRuntime.f83043e, true);
            weAppQualitySystemGetDownloadCGIStruct.f59830d = weAppQualitySystemGetDownloadCGIStruct.b("InstanceId", qualitySessionRuntime.f83042d, true);
            weAppQualitySystemGetDownloadCGIStruct.f59833g = fl.j0.a(qualitySessionRuntime.f83044f);
            weAppQualitySystemGetDownloadCGIStruct.f59834h = qualitySessionRuntime.f83045g;
            weAppQualitySystemGetDownloadCGIStruct.f59836j = qualitySessionRuntime.f83046h;
            weAppQualitySystemGetDownloadCGIStruct.f59832f = qualitySessionRuntime.f83047i;
            weAppQualitySystemGetDownloadCGIStruct.k();
        }
        k6Var.e1(new g(this, k6Var, appStartupPerformanceReportBundle));
    }

    public final void n(boolean z16, String str, long j16, com.tencent.mm.plugin.appbrand.report.i1 i1Var) {
        WeAppQualityWebviewInitStruct weAppQualityWebviewInitStruct = new WeAppQualityWebviewInitStruct();
        if (z16) {
            weAppQualityWebviewInitStruct.f59930m = 1L;
        } else {
            QualitySessionRuntime qualitySessionRuntimeB = c.b(str, true);
            if (qualitySessionRuntimeB == null) {
                return;
            }
            weAppQualityWebviewInitStruct.f59922e = weAppQualityWebviewInitStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
            weAppQualityWebviewInitStruct.f59921d = weAppQualityWebviewInitStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
            int i16 = qualitySessionRuntimeB.f83044f;
            weAppQualityWebviewInitStruct.f59924g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.w0.demo : fl.w0.debug : fl.w0.release;
            weAppQualityWebviewInitStruct.f59925h = qualitySessionRuntimeB.f83045g;
            weAppQualityWebviewInitStruct.f59923f = qualitySessionRuntimeB.f83047i;
            weAppQualityWebviewInitStruct.f59927j = qualitySessionRuntimeB.f83046h;
            weAppQualityWebviewInitStruct.f59930m = qualitySessionRuntimeB.a();
        }
        weAppQualityWebviewInitStruct.f59928k = j16;
        long jI = weAppQualityWebviewInitStruct.i();
        weAppQualityWebviewInitStruct.f59929l = jI;
        weAppQualityWebviewInitStruct.f59926i = jI - j16;
        int iOrdinal = i1Var.ordinal();
        if (iOrdinal == 0) {
            weAppQualityWebviewInitStruct.f59931n = 2L;
        } else if (iOrdinal == 1) {
            weAppQualityWebviewInitStruct.f59931n = 4L;
        } else if (iOrdinal == 2) {
            weAppQualityWebviewInitStruct.f59931n = 3L;
        } else if (iOrdinal != 3) {
            weAppQualityWebviewInitStruct.f59931n = 2147483647L;
        } else {
            weAppQualityWebviewInitStruct.f59931n = 5L;
        }
        weAppQualityWebviewInitStruct.f59932o = d();
        weAppQualityWebviewInitStruct.f59933p = weAppQualityWebviewInitStruct.b("engineVersionStr", d() + "", true);
        weAppQualityWebviewInitStruct.k();
    }
}
