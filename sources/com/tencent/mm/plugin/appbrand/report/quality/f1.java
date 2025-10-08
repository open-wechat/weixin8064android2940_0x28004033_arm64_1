package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.appbrand.commonjni.CheckBitmapIsBlankResultDetails;
import com.tencent.mm.autogen.mmdata.rpt.WAQualityReportStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.e4;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.y5;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class f1 implements j21.g {

    /* renamed from: a */
    public final AppBrandRuntime f83104a;

    /* renamed from: b */
    public String f83105b;

    /* renamed from: c */
    public String f83106c;

    /* renamed from: d */
    public final b1 f83107d;

    public f1(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f83104a = runtime;
        j21.j jVar = j21.j.f276192a;
        j21.j.f276193b.add(this);
        this.f83107d = new b1(this);
    }

    public static void d(f1 f1Var, p5 page, h0 scene, boolean z16, j0 j0Var, CheckBitmapIsBlankResultDetails checkBitmapIsBlankResultDetails, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        boolean z17 = z16;
        CheckBitmapIsBlankResultDetails checkBitmapIsBlankResultDetails2 = (i16 & 16) != 0 ? null : checkBitmapIsBlankResultDetails;
        f1Var.getClass();
        kotlin.jvm.internal.o.g(page, "page");
        kotlin.jvm.internal.o.g(scene, "scene");
        if (!z17 && !z17) {
            h0 h0Var = h0.f83114d;
        }
        if (page.Z && z17) {
            AppBrandRuntime runtime = page.getRuntime();
            AppBrandInitConfig appBrandInitConfigA0 = runtime != null ? runtime.a0() : null;
            kotlin.jvm.internal.o.e(appBrandInitConfigA0, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC");
            y5.a(52, (AppBrandInitConfigWC) appBrandInitConfigA0);
        }
        ah0.v.V(new e1(f1Var, scene, z17, j0Var, page, checkBitmapIsBlankResultDetails2));
    }

    public final List a() {
        LinkedList linkedList = new LinkedList();
        g3 g3VarD0 = this.f83104a.d0();
        if (g3VarD0 != null) {
            Iterator itH0 = g3VarD0.h0(true);
            while (true) {
                e4 e4Var = (e4) itH0;
                if (!e4Var.hasNext()) {
                    break;
                }
                linkedList.addLast(((u2) e4Var.next()).getCurrentUrl());
            }
        }
        return linkedList;
    }

    public final WAQualityReportStruct b() {
        ICommLibReader iCommLibReaderL2;
        String strA;
        WAQualityReportStruct wAQualityReportStruct = new WAQualityReportStruct();
        wAQualityReportStruct.f59102e = wAQualityReportStruct.b("Appid", this.f83104a.f70470m, true);
        AppBrandInitConfig appBrandInitConfigA0 = this.f83104a.a0();
        AppBrandInitConfigLU appBrandInitConfigLU = appBrandInitConfigA0 instanceof AppBrandInitConfigLU ? (AppBrandInitConfigLU) appBrandInitConfigA0 : null;
        if (appBrandInitConfigLU != null) {
            wAQualityReportStruct.f59101d = wAQualityReportStruct.b("InstanceId", appBrandInitConfigLU.f28808w, true);
            wAQualityReportStruct.f59103f = wAQualityReportStruct.b("Username", appBrandInitConfigLU.f28810x, true);
            wAQualityReportStruct.f59104g = appBrandInitConfigLU.f28816z + 1000;
            AppBrandStatObject appBrandStatObject = appBrandInitConfigLU.R1;
            wAQualityReportStruct.f59105h = appBrandStatObject.f82713f;
            String str = appBrandStatObject.f82714g;
            wAQualityReportStruct.f59106i = wAQualityReportStruct.b("SceneNote", (str == null || (strA = eo.r0.a(str)) == null) ? null : ym5.l.t(strA, 0, 1024), true);
            wAQualityReportStruct.f59107j = appBrandInitConfigLU.L;
        }
        AppBrandRuntime appBrandRuntime = this.f83104a;
        k6 k6Var = appBrandRuntime instanceof k6 ? (k6) appBrandRuntime : null;
        wAQualityReportStruct.f59108k = wAQualityReportStruct.b("PublibVersionStr", (k6Var == null || (iCommLibReaderL2 = k6Var.l2(false)) == null) ? null : iCommLibReaderL2.Z0(), true);
        wAQualityReportStruct.f59109l = wAQualityReportStruct.b("NetWorkType", n2.c(null, 1, null), true);
        wAQualityReportStruct.f59112o = System.currentTimeMillis();
        wAQualityReportStruct.f59115r = wAQualityReportStruct.b("QualityIssuePageLastError", null, true);
        String str2 = this.f83106c;
        wAQualityReportStruct.f59116s = wAQualityReportStruct.b("QualityIssueServiceLastError", str2 != null ? ym5.l.t(str2, 0, 1024) : null, true);
        wAQualityReportStruct.f59117t = wAQualityReportStruct.b("ServiceRuntimeContext", this.f83105b, true);
        String str3 = this.f83104a.a0().f72849e;
        if (str3 == null) {
            str3 = "";
        }
        wAQualityReportStruct.B = wAQualityReportStruct.b("NickName", eo.r0.a(str3), true);
        return wAQualityReportStruct;
    }

    public final void c(WAQualityReportStruct wAQualityReportStruct, List list) {
        wAQualityReportStruct.f59113p = list.size();
        wAQualityReportStruct.f59114q = wAQualityReportStruct.b("LastNPagePath", ym5.l.t(ph5.n0.e0(list, "#", null, null, 0, null, c1.f83085d, 30, null), 0, 1024), true);
    }
}
