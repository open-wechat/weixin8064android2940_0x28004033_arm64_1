package qs3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a */
    public static final f f339548a = new f();

    public static final void a(long j16, String str, String str2, Context context, y yVar, Intent intent, di5.l lVar) {
        long j17;
        SnsMethodCalculate.markStartTimeMs("launch", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        if (str == null || context == null || intent == null) {
            m2.e("SnsAd.LandPageLauncher", "the dynamicCanvasInfo, context is null ", null);
            SnsMethodCalculate.markEndTimeMs("launch", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
            return;
        }
        try {
            String str3 = "";
            String strE = j.e(j.f339563a, j16, str, str2 == null ? "" : str2, null, 8, null);
            f fVar = f339548a;
            String strE2 = fVar.e(j16, str, str2 == null ? "" : str2, strE);
            intent.putExtra("sns_landing_page_dynamic_canvas_query_key", strE);
            intent.putExtra("sns_landing_page_canvas_dynamicinfo", str);
            if (str2 != null) {
                str3 = str2;
            }
            intent.putExtra("sns_landing_pages_ux_info", str3);
            intent.putExtra("sns_landing_pages_pageid", j16);
            intent.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
            if (yVar != null) {
                SnsMethodCalculate.markStartTimeMs("getLocalCacheTime", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
                SnsMethodCalculate.markEndTimeMs("getLocalCacheTime", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
                j17 = yVar.f339596c;
            } else {
                j17 = 0;
            }
            intent.putExtra("sns_landing_pages_local_cache_time", j17);
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            fVar.c(context, true, false, extras, strE2, lVar);
        } catch (Throwable th6) {
            m2.e("SnsAd.LandPageLauncher", "launch canvas: there is an exception " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("launch", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
    }

    public final void b(MMActivity mMActivity, long j16, String str, String str2, int i16, Intent intent, di5.l lVar) {
        SnsMethodCalculate.markStartTimeMs("launchDynamicPage", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        j jVar = j.f339563a;
        String strE = j.e(jVar, j16, str, str2, null, 8, null);
        String strE2 = e(j16, str, str2, strE);
        y yVarC = jVar.c(strE);
        intent.putExtra("sns_landing_page_dynamic_canvas_query_key", strE);
        intent.putExtra("sns_landing_page_canvas_dynamicinfo", str);
        intent.putExtra("sns_landing_pages_ux_info", str2);
        intent.putExtra("sns_landing_pages_pageid", j16);
        intent.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
        SnsMethodCalculate.markStartTimeMs("getLocalCacheTime", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        SnsMethodCalculate.markEndTimeMs("getLocalCacheTime", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        intent.putExtra("sns_landing_pages_local_cache_time", Long.valueOf(yVarC.f339596c));
        if (j.h(yVarC)) {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            d(mMActivity, yVarC, extras, strE2, lVar);
        } else {
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                extras2 = new Bundle();
            }
            SnsMethodCalculate.markStartTimeMs("launchDynamicPageSky", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
            x0 x0VarB = us4.m.b(mMActivity);
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            o0 o0Var = p1.f293214a;
            ((b3) kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a.plus(new c(p0.f293213d)), null, new d(h0Var, mMActivity, j16, str, str2, i16, extras2, strE2, lVar, null), 2, null)).N(new e(h0Var));
            SnsMethodCalculate.markEndTimeMs("launchDynamicPageSky", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        }
        SnsMethodCalculate.markEndTimeMs("launchDynamicPage", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.content.Context r15, boolean r16, boolean r17, android.os.Bundle r18, java.lang.String r19, di5.l r20) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qs3.f.c(android.content.Context, boolean, boolean, android.os.Bundle, java.lang.String, di5.l):void");
    }

    public final void d(MMActivity mMActivity, y yVar, Bundle bundle, String str, di5.l lVar) {
        SnsMethodCalculate.markStartTimeMs("launchDynamicPageWithDefaultCall", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        if (j.i(yVar)) {
            SnsMethodCalculate.markStartTimeMs("launchDynamicPageReally$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
            c(mMActivity, true, false, bundle, str, null);
            SnsMethodCalculate.markEndTimeMs("launchDynamicPageReally$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        } else if (lVar != null) {
            lVar.invoke(yVar);
        }
        SnsMethodCalculate.markEndTimeMs("launchDynamicPageWithDefaultCall", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
    }

    public final String e(long j16, String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("makeQueryJson", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        lf0.g gVar = new lf0.g();
        gVar.h("canvasId", String.valueOf(j16));
        gVar.h("dynamicInfo", str);
        gVar.h("uxInfo", str2);
        gVar.h("canvasKey", str3);
        gVar.p("startTime", System.currentTimeMillis());
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        SnsMethodCalculate.markEndTimeMs("makeQueryJson", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        return string;
    }
}
