package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigAdLandingPageHalfScreen;
import com.tencent.mm.ui.MMActivity;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes4.dex */
public class SnsAdNativeLandingPagesPreviewUI extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f156939i = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f156940e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f156941f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f156942g = false;

    /* renamed from: h, reason: collision with root package name */
    public String f156943h = "";

    public static String K6(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getXmlValueByTag", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            SnsMethodCalculate.markEndTimeMs("getXmlValueByTag", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return "";
        }
        try {
            String str4 = (String) com.tencent.mm.sdk.platformtools.da.c(str, str2, null).get(str3);
            SnsMethodCalculate.markEndTimeMs("getXmlValueByTag", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return str4;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "getXmlValueByTag exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getXmlValueByTag", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L6(android.content.Intent r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI.L6(android.content.Intent, java.lang.String):void");
    }

    public final boolean M6(String str) {
        com.tencent.mm.plugin.report.service.g0 g0Var;
        SnsMethodCalculate.markStartTimeMs("jumpWebPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        try {
            g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1898, 18);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "jump WebViewUI exp=" + th6.toString(), null);
            finish();
        }
        if (this.f156941f) {
            com.tencent.mm.sdk.platformtools.m2.s("SnsAdNativeLandingPagesPreviewUI", "unknown canvas halfScreenMode, showTip", null);
            if (!this.f156942g) {
                rs3.i.d(false);
            }
            tw4.u7.m(com.tencent.mm.sdk.platformtools.a3.f181960a, getString(R.string.j7a));
            finish();
            SnsMethodCalculate.markEndTimeMs("jumpWebPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "unknown canvas goto webview, " + str, null);
        String strK6 = K6(str, gl.m.COL_ADXML, ".adxml.adCanvasInfo.shareWebUrl");
        if (TextUtils.isEmpty(strK6)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "shareWebUrl is empty", null);
            strK6 = K6(str, gl.m.COL_ADXML, ".adxml.adActionLink");
        }
        String strK62 = K6(str, gl.m.COL_ADXML, ".adxml.originUxInfo");
        if (TextUtils.isEmpty(strK62)) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "originUxInfo is empty, use param uxInfo", null);
            strK62 = this.f156943h;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "jumpUrl=" + strK6 + ", uxInfo=" + strK62, null);
        String strB = pw3.x0.b(strK6, strK62);
        if (TextUtils.isEmpty(strB)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "error jumpUrl, finish", null);
            g0Var.y(1898, 30);
            finish();
            SnsMethodCalculate.markEndTimeMs("jumpWebPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "jump WebViewUI, url=" + strB, null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strB);
        intent.putExtra("showShare", true);
        pw3.x0.a(intent, 84);
        oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent, null);
        finish();
        overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
        SnsMethodCalculate.markEndTimeMs("jumpWebPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        return true;
    }

    public final boolean N6(Intent intent, String str) {
        SnsMethodCalculate.markStartTimeMs("openCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        String stringExtra = intent.getStringExtra("sns_landing_pages_extra_param");
        if (pt3.a.c(this.f156940e)) {
            pt3.a.d(stringExtra, 6);
        }
        boolean z16 = bv3.o0.d() && this.f156940e == 5;
        String strK6 = K6(str, gl.m.COL_ADXML, ".adxml.canvasShareInfo.canvasId");
        if (z16 && !com.tencent.mm.sdk.platformtools.x8.K0(strK6)) {
            bv3.o0.b(com.tencent.mm.sdk.platformtools.x8.E1(strK6), this.f156940e, K6(str, gl.m.COL_ADXML, ".adxml.canvasShareInfo.uxInfo"), K6(str, gl.m.COL_ADXML, ".adxml.canvasShareInfo.canvasDynamicInfo"), this, str, new va(this, intent), new wa(this, str));
            SnsMethodCalculate.markEndTimeMs("openCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return true;
        }
        if (mx3.z0.u(str)) {
            if (pt3.a.c(this.f156940e)) {
                pt3.a.d(stringExtra, 7);
            }
            L6(intent, str);
            SnsMethodCalculate.markEndTimeMs("openCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return true;
        }
        if (M6(str)) {
            SnsMethodCalculate.markEndTimeMs("openCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("openCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        return false;
    }

    public void O6(Intent intent, String str) {
        SnsMethodCalculate.markStartTimeMs("openCanvasOnly", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        intent.putExtra("sns_landing_pages_xml", str);
        if (!Q6(intent, str)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "protectOverSizeXml failed_4", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 21);
            finish();
            SnsMethodCalculate.markEndTimeMs("openCanvasOnly", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return;
        }
        String stringExtra = intent.getStringExtra("sns_landing_pages_extra_param");
        if (pt3.a.c(this.f156940e)) {
            pt3.a.d(stringExtra, 6);
        }
        if (mx3.z0.u(str)) {
            if (pt3.a.c(this.f156940e)) {
                pt3.a.d(stringExtra, 7);
            }
            L6(intent, str);
        } else {
            M6(str);
        }
        SnsMethodCalculate.markEndTimeMs("openCanvasOnly", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
    }

    public void P6(long j16, String str, String str2, Intent intent, qs3.y yVar, String str3) {
        SnsMethodCalculate.markStartTimeMs("openCanvasWithPageElement", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        if (!TextUtils.isEmpty(yVar.a())) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1898, 19);
            SnsMethodCalculate.markStartTimeMs("supportWithoutEngineGroup", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            int iL0 = pw3.l0.l0(iw1.c0.clicfg_sns_ad_vangogh_without_liteapp_engine_group, 0);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.DynamicCanvas", "without engine group: the switch value is " + iL0, null);
            boolean z16 = iL0 > 0;
            SnsMethodCalculate.markEndTimeMs("supportWithoutEngineGroup", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            if (z16) {
                com.tencent.mm.sdk.platformtools.c2.m(intent, "forbidSharedEngineGroup", true);
            }
            SnsMethodCalculate.markStartTimeMs("supportNewOpenVangoghMethod", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            int iL02 = pw3.l0.l0(iw1.c0.clicfg_sns_ad_vangogh_new_launch_method, 0);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.DynamicCanvas", "use new open vangogh method is " + iL02, null);
            boolean z17 = iL02 > 0;
            SnsMethodCalculate.markEndTimeMs("supportNewOpenVangoghMethod", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
            if (z17 && TextUtils.isEmpty(qs3.j.f())) {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "use new open vangogh method, and the lib version doesn't exist", null);
                g0Var.y(1898, 40);
                qs3.f.a(j16, str, str2, this, yVar, intent, new ya(this));
                SnsMethodCalculate.markEndTimeMs("openCanvasWithPageElement", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("launch", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
            SnsMethodCalculate.markStartTimeMs("launch$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
            qs3.f.a(j16, str, str2, this, yVar, intent, null);
            SnsMethodCalculate.markEndTimeMs("launch$default", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
            SnsMethodCalculate.markEndTimeMs("launch", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
            finish();
        } else if (TextUtils.isEmpty(yVar.b())) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "oh, ha, it reaches this statement, but should not!!! ", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 21);
            finish();
        } else {
            String strB = yVar.b();
            if (!TextUtils.isEmpty(str3)) {
                strB = bv3.o0.h(strB, str3);
                if (TextUtils.isEmpty(strB)) {
                    strB = str3;
                }
            }
            O6(intent, strB);
        }
        SnsMethodCalculate.markEndTimeMs("openCanvasWithPageElement", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
    }

    public final boolean Q6(Intent intent, String str) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("protectOverSizeXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("preCheckIsXmlOverSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            boolean z16 = str != null && str.length() >= 102400;
            SnsMethodCalculate.markEndTimeMs("preCheckIsXmlOverSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1676, 17);
                String strH = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.h(str);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strH)) {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "protectOverSizeXml failed", null);
                    if (this.f156941f && !this.f156942g) {
                        rs3.i.d(false);
                    }
                    SnsMethodCalculate.markEndTimeMs("protectOverSizeXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                    return false;
                }
                intent.putExtra("sns_landing_pages_xml", "");
                intent.putExtra("sns_landing_pages_too_large_xml_path", strH);
            }
        }
        SnsMethodCalculate.markEndTimeMs("protectOverSizeXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        return true;
    }

    public void R6(final long j16, final String str, final String str2, final Intent intent, final String str3) {
        String str4;
        SnsMethodCalculate.markStartTimeMs("requestAndOpenCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        final View viewFindViewById = findViewById(R.id.lc6);
        bv3.y0.o(viewFindViewById, true);
        int i16 = this.f156940e;
        di5.p pVar = new di5.p() { // from class: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$$a
            @Override // di5.p
            public final Object invoke(Object obj, Object obj2) {
                long j17 = j16;
                String str5 = str;
                String str6 = str2;
                Intent intent2 = intent;
                String str7 = str3;
                int i17 = SnsAdNativeLandingPagesPreviewUI.f156939i;
                SnsAdNativeLandingPagesPreviewUI snsAdNativeLandingPagesPreviewUI = this.f156944d;
                snsAdNativeLandingPagesPreviewUI.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$requestAndOpenCanvas$0", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                bv3.y0.o(viewFindViewById, false);
                snsAdNativeLandingPagesPreviewUI.P6(j17, str5, str6, intent2, (qs3.y) obj2, str7);
                SnsMethodCalculate.markEndTimeMs("lambda$requestAndOpenCanvas$0", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                return oh5.f0.f319900a;
            }
        };
        qs3.j jVar = qs3.j.f339563a;
        SnsMethodCalculate.markStartTimeMs("requestCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        try {
            str4 = "";
        } catch (Throwable th6) {
            th = th6;
            str4 = "";
        }
        try {
            qs3.j.f339563a.k(j16, str == null ? "" : str, str2 == null ? "" : str2, i16, this, intent, pVar);
        } catch (Throwable th7) {
            th = th7;
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.VangoghPageLoader", "requestCanvas has some exception " + th.getMessage(), null);
            try {
                Result.Companion companion = Result.INSTANCE;
                pVar.invoke(Boolean.FALSE, qs3.k.a(str4, str4));
                Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th8) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th8));
            }
            SnsMethodCalculate.markEndTimeMs("requestCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            SnsMethodCalculate.markEndTimeMs("requestAndOpenCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        }
        SnsMethodCalculate.markEndTimeMs("requestCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
        SnsMethodCalculate.markEndTimeMs("requestAndOpenCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        return R.layout.f45494cq3;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Object[] objArr;
        String str;
        boolean z16;
        String str2;
        String str3;
        String str4;
        String strC;
        String str5;
        String str6;
        String str7;
        String str8;
        qs3.y yVarB;
        String string;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        super.onCreate(bundle);
        Intent intent = getIntent();
        String str9 = "SnsAdNativeLandingPagesPreviewUI";
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "onCreate, intent==null, hash=" + hashCode(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 21);
            finish();
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1898, 17);
        boolean booleanExtra = intent.getBooleanExtra("sns_landing_page_is_preview_page_fullscreen", true);
        if (booleanExtra) {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.f(this);
        }
        String stringExtra = intent.getStringExtra("sns_landing_pages_xml");
        boolean zHasExtra = intent.hasExtra("sns_landing_pages_canvasid");
        long longExtra = intent.getLongExtra("sns_landing_pages_pageid", 0L);
        String stringExtra2 = intent.getStringExtra("sns_landing_pages_canvasid");
        String stringExtra3 = intent.getStringExtra("sns_landing_pages_canvas_ext");
        int intExtra = intent.getIntExtra("sns_landing_pages_no_store", 0);
        this.f156941f = intent.getBooleanExtra("sns_landing_page_half_screen_mode", false);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "onCreate, pageId=" + longExtra + ", canvasId=" + stringExtra2 + ", noStore=" + intExtra + ", isHalf=" + this.f156941f + ", isFullScreen=" + booleanExtra + ", hash=" + hashCode(), null);
        if (!this.f156941f && pw3.l0.V()) {
            this.f156941f = v55.c1.f378898a.g(new RepairerConfigAdLandingPageHalfScreen()) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "debugEnv, mIsHalfScreenMode=" + this.f156941f, null);
        }
        this.f156942g = intent.getBooleanExtra("sns_landing_page_open_from_half_screen_mode", false);
        if (this.f156941f) {
            rs3.f.d(this);
            g0Var.y(1898, 7);
        }
        String stringExtra4 = intent.getStringExtra("sns_landing_page_canvas_dynamicinfo");
        String stringExtra5 = intent.getStringExtra("sns_landing_pages_ad_info");
        this.f156940e = intent.getIntExtra("sns_landig_pages_from_source", 0);
        String strJ = pw3.l0.J(stringExtra5);
        if (TextUtils.isEmpty(strJ)) {
            strJ = intent.getStringExtra("sns_landing_pages_ux_info");
            if (strJ == null) {
                strJ = "";
            }
            objArr = null;
            com.tencent.mm.sdk.platformtools.m2.s("SnsAdNativeLandingPagesPreviewUI", "parse uxInfo from adInfoXml failed, source=" + this.f156940e, null);
        } else {
            objArr = null;
        }
        String str10 = strJ;
        this.f156943h = str10;
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "paramUxInfo=".concat(str10), objArr);
        int i16 = this.f156940e;
        SnsMethodCalculate.markStartTimeMs("updagteStateBarColor", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        if (i16 == 24 || i16 == 30) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "updagteStateBarColor\uff0c source=" + i16, null);
                getWindow().setStatusBarColor(0);
                getController().W0(this, 0);
                getController().O0(true);
                getController().F0(-16777216);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "updagteStateBarColor, exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updagteStateBarColor", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        if (pt3.a.c(this.f156940e)) {
            pt3.a.d(intent.getStringExtra("sns_landing_pages_extra_param"), 5);
        }
        mx3.a aVar = new mx3.a();
        aVar.f307504d = false;
        aVar.f307506f = intent.getIntExtra("sns_landing_page_is_direct_download", 0);
        if (!qs3.v.a() || zHasExtra) {
            str = str10;
            z16 = zHasExtra;
        } else {
            if (this.f156941f) {
                SnsMethodCalculate.markStartTimeMs("supportVangoghHalfScreen", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
                iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
                if (e0Var == null) {
                    SnsMethodCalculate.markEndTimeMs("supportVangoghHalfScreen", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
                    str5 = str10;
                    str6 = "SnsAdNativeLandingPagesPreviewUI";
                    z16 = zHasExtra;
                    z17 = false;
                } else {
                    z16 = zHasExtra;
                    str6 = "SnsAdNativeLandingPagesPreviewUI";
                    int iSa = ((oy1.e) e0Var).sa(iw1.c0.clicfg_ad_vangogh_page_half_screen, 1);
                    str5 = str10;
                    com.tencent.mm.sdk.platformtools.m2.j("SnsAd.DynamicCanvas", "Vangogh Half Screen: the switch value is " + iSa, null);
                    z17 = iSa > 0;
                    SnsMethodCalculate.markEndTimeMs("supportVangoghHalfScreen", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasSwitch");
                }
                if (!z17) {
                    str = str5;
                    str9 = str6;
                }
            } else {
                str5 = str10;
                str6 = "SnsAdNativeLandingPagesPreviewUI";
                z16 = zHasExtra;
            }
            if (!TextUtils.isEmpty(stringExtra) && longExtra == 0) {
                String strK6 = K6(stringExtra, gl.m.COL_ADXML, ".adxml.canvasShareInfo.canvasId");
                if (TextUtils.isEmpty(strK6)) {
                    O6(intent, stringExtra);
                } else {
                    long jE1 = com.tencent.mm.sdk.platformtools.x8.E1(strK6);
                    String strK62 = K6(stringExtra, gl.m.COL_ADXML, ".adxml.canvasShareInfo.uxInfo");
                    String strK63 = K6(stringExtra, gl.m.COL_ADXML, ".adxml.canvasShareInfo.canvasDynamicInfo");
                    qs3.y yVarB2 = qs3.j.b(jE1, strK63, strK62);
                    if (yVarB2 == null || !qs3.j.h(yVarB2)) {
                        R6(jE1, strK63, strK62, intent, stringExtra);
                    } else {
                        P6(jE1, strK63, strK62, intent, yVarB2, stringExtra);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                return;
            }
            Integer numValueOf = Integer.valueOf(aVar.f307506f);
            SnsMethodCalculate.markStartTimeMs("setIsDirectDownload", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDownloadUtil");
            if (stringExtra4 == null || numValueOf == null || numValueOf.intValue() <= 0) {
                SnsMethodCalculate.markEndTimeMs("setIsDirectDownload", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDownloadUtil");
                str7 = stringExtra4;
            } else {
                try {
                    string = new JSONObject(stringExtra4).put("is_direct_download", numValueOf.intValue()).toString();
                } catch (JSONException unused) {
                    string = stringExtra4;
                }
                SnsMethodCalculate.markEndTimeMs("setIsDirectDownload", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDownloadUtil");
                str7 = string;
            }
            pw3.l0.a0();
            if (longExtra > 0) {
                if (intExtra != 1) {
                    str8 = str5;
                    yVarB = qs3.j.b(longExtra, str7, str8);
                } else {
                    str8 = str5;
                    yVarB = null;
                }
                if (yVarB == null || !qs3.j.h(yVarB)) {
                    R6(longExtra, str7, str8, intent, stringExtra);
                } else {
                    P6(longExtra, str7, str8, intent, yVarB, stringExtra);
                }
                SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                return;
            }
            str = str5;
            str9 = str6;
            com.tencent.mm.sdk.platformtools.m2.s(str9, "there is no canvas and page id, do default operation!", null);
        }
        if (TextUtils.isEmpty(stringExtra)) {
            if (intExtra != 1) {
                boolean z18 = z16;
                if (z18) {
                    mx3.s1 s1VarB = mx3.s1.b();
                    s1VarB.getClass();
                    SnsMethodCalculate.markStartTimeMs("openForUx", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
                    z16 = z18;
                    str2 = stringExtra2;
                    str3 = stringExtra3;
                    str4 = "onCreate";
                    strC = s1VarB.d(str2, str3, 0, 0);
                    SnsMethodCalculate.markEndTimeMs("openForUx", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.OpenCanvasMgr");
                } else {
                    z16 = z18;
                    str2 = stringExtra2;
                    str3 = stringExtra3;
                    str4 = "onCreate";
                    strC = mx3.s1.b().c(longExtra, 0, 0, 0, this.f156940e, str, stringExtra4, aVar);
                }
                intent.putExtra("sns_landing_pages_xml", strC);
                stringExtra = strC;
            } else {
                str2 = stringExtra2;
                str3 = stringExtra3;
                str4 = "onCreate";
            }
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.y(1676, 15);
            if (!TextUtils.isEmpty(stringExtra)) {
                g0Var2.y(1676, 16);
            }
            if (intExtra == 1) {
                g0Var2.y(1676, 18);
            }
        } else {
            str2 = stringExtra2;
            str3 = stringExtra3;
            str4 = "onCreate";
            if (!Q6(intent, stringExtra)) {
                com.tencent.mm.sdk.platformtools.m2.e(str9, "protectOverSizeXml failed_1", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 21);
                finish();
                SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                return;
            }
        }
        String str11 = str4;
        if (TextUtils.isEmpty(stringExtra)) {
            View viewFindViewById = findViewById(R.id.lc6);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!z16 && longExtra > 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str9, "getAdCanvasInfo, pageId=" + longExtra + ", source=" + this.f156940e + ",canvasDynamicInfo=" + stringExtra4 + ", uxInfo=" + str + ", adCanvasParams = " + aVar, null);
                mx3.s1.e(longExtra, 0, 0, this.f156940e, str, stringExtra4, aVar, new ta(this, longExtra, viewFindViewById, intent), this);
            } else {
                if (!z16 || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.e(str9, "intent without canvas xml, or pageId!", null);
                    if (this.f156941f && !this.f156942g) {
                        rs3.i.d(false);
                    }
                    finish();
                    SnsMethodCalculate.markEndTimeMs(str11, "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str9, "getUxCanvasInfo, canvasId=" + str2 + ", source=" + this.f156940e + ",canvasExt=" + str3, null);
                mx3.s1.f(str2, str3, 0, new ua(this, viewFindViewById, intent), this);
            }
        } else {
            if (N6(intent, stringExtra)) {
                SnsMethodCalculate.markEndTimeMs(str11, "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                return;
            }
            finish();
        }
        SnsMethodCalculate.markEndTimeMs(str11, "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "onDestroy, hash=" + hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        super.onNewIntent(intent);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", "onNewIntent, hash=" + hashCode() + ", intent=" + intent, null);
        SnsMethodCalculate.markEndTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
    }
}
