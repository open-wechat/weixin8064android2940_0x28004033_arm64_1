package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class pe {
    public static final void a(LaunchParcel launchParcel, String sourceInstanceId, String migrateTargetAppId) {
        kotlin.jvm.internal.o.g(launchParcel, "<this>");
        kotlin.jvm.internal.o.g(sourceInstanceId, "sourceInstanceId");
        kotlin.jvm.internal.o.g(migrateTargetAppId, "migrateTargetAppId");
        AppBrandStatObject appBrandStatObject = launchParcel.f80024o;
        boolean z16 = appBrandStatObject != null && appBrandStatObject.f82715h == 1;
        if (appBrandStatObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RuntimeMigrateRestartHelper", "resetForMigrateStart, sourceInstanceId:" + sourceInstanceId + ", migrateTargetAppId:" + migrateTargetAppId + ", missing statObj in old LaunchParcel", null);
            AppBrandStatObject appBrandStatObject2 = new AppBrandStatObject();
            launchParcel.f80024o = appBrandStatObject2;
            appBrandStatObject2.f82713f = 1000;
        }
        HashMap map = new HashMap();
        String str = launchParcel.f80016e;
        if (str == null || str.length() == 0) {
            launchParcel.f80016e = com.tencent.mm.plugin.appbrand.launching.precondition.e0.f(launchParcel);
        }
        String str2 = launchParcel.f80016e;
        if (!(str2 == null || str2.length() == 0)) {
            String appId = launchParcel.f80016e;
            kotlin.jvm.internal.o.f(appId, "appId");
            map.put("migrateSourceAppId", appId);
        }
        String str3 = launchParcel.f80020i;
        if (str3 == null) {
            str3 = "";
        }
        if (wk5.n0.q0(str3).toString().length() > 0) {
            String strA = ue.a0.a(launchParcel.f80020i);
            String strN = ym5.l.n(strA != null ? strA : "", ".html");
            String strE0 = ph5.n0.e0(((HashMap) ue.a0.c(launchParcel.f80020i)).entrySet(), "&", null, null, 0, null, oe.f81206d, 30, null);
            String strA2 = eo.r0.a(strN);
            kotlin.jvm.internal.o.f(strA2, "encode(...)");
            map.put("migrateSourcePath", strA2);
            String strA3 = eo.r0.a(strE0);
            kotlin.jvm.internal.o.f(strA3, "encode(...)");
            map.put("migrateSourceQuery", strA3);
        }
        map.put("migrateSourceScene", String.valueOf(launchParcel.f80024o.f82713f));
        map.put("migrateSourceAppIdIsStared", z16 ? "1" : "0");
        launchParcel.f80015d = null;
        launchParcel.f80016e = migrateTargetAppId;
        launchParcel.f80026p0 = true;
        launchParcel.M = new AppBrandRuntimeReloadReportBundle(sourceInstanceId, k91.b.f287803g.h());
        launchParcel.f80024o.f82713f = 1248;
        Set setEntrySet = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        launchParcel.f80020i = "?".concat(ph5.n0.e0(setEntrySet, "&", null, null, 0, null, ne.f81089d, 30, null));
    }
}
