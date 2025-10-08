package cs3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class g extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        data.optInt("reasonCode");
        data.optString("reasonMsg");
        String strF = env.b().F();
        Activity activityA = env.a();
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.Downgrade", "the activity is null in downgrade method!!", null);
            b(g("the activity is null!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 10);
        env.b().getClass();
        SnsMethodCalculate.markStartTimeMs("setDowngradeCode", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        SnsMethodCalculate.markEndTimeMs("setDowngradeCode", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        env.b().getClass();
        SnsMethodCalculate.markStartTimeMs("setDowngradeMsg", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        SnsMethodCalculate.markEndTimeMs("setDowngradeMsg", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        if (qs3.c0.f339534a.a(activityA, strF, env.b())) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.Downgrade", "the downgrade has been handled", null);
            b(l());
            activityA.finish();
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
            return;
        }
        qs3.y yVarC = qs3.j.f339563a.c(strF);
        String strB = yVarC.b();
        boolean z16 = false;
        if (strB == null || strB.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.Downgrade", "the old canvas data is empty, don't jump!!!", null);
            b(bs3.d.k(this, -1, "the old canvas xml is empty", null, 4, null));
            activityA.finish();
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
            return;
        }
        if (!mx3.z0.u(yVarC.b())) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.Downgrade", "the old canvas xml is invalid, don't jump!!!", null);
            b(bs3.d.k(this, -1, "the canvas xml is invalid!", null, 4, null));
            activityA.finish();
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
            return;
        }
        qs3.l lVarB = env.b();
        SnsMethodCalculate.markStartTimeMs("makeIntent", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
        Intent intent = new Intent();
        intent.putExtra("sns_landig_pages_from_source", lVarB.l());
        intent.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
        if (!x8.K0(lVarB.k())) {
            intent.putExtra("sns_landing_pages_share_sns_id", lVarB.k());
        }
        if (!x8.K0(lVarB.i())) {
            intent.putExtra("sns_landing_pages_pageid", lVarB.i());
        }
        intent.putExtra("sns_landing_is_native_sight_ad", lVarB.t());
        if (!x8.K0(lVarB.B())) {
            intent.putExtra("sns_landing_pages_ad_info", lVarB.B());
        }
        if (!x8.K0(fs3.h.a(lVarB))) {
            intent.putExtra("sns_landing_pages_ux_info", fs3.h.a(lVarB));
        }
        if (!x8.K0(lVarB.j())) {
            intent.putExtra("sns_landing_pages_rawSnsId", lVarB.j());
        }
        if (!x8.K0(lVarB.c())) {
            intent.putExtra("sns_landing_pages_aid", lVarB.c());
        }
        if (!x8.K0(lVarB.m())) {
            intent.putExtra("sns_landing_pages_traceid", lVarB.m());
        }
        SnsMethodCalculate.markEndTimeMs("makeIntent", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
        Activity activityA2 = env.a();
        String strB2 = yVarC.b();
        SnsMethodCalculate.markStartTimeMs("toOnetimeCanvas", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
        fs3.g.b(activityA2, intent, strB2);
        intent.putExtra("sns_landing_pages_xml", strB2);
        SnsMethodCalculate.markStartTimeMs("preCheckIsXmlOverSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        if (strB2 != null && strB2.length() >= 102400) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("preCheckIsXmlOverSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        if (z16) {
            String strH = ka.h(strB2);
            if (!x8.K0(strH)) {
                intent.putExtra("sns_landing_pages_xml", "");
                intent.putExtra("sns_landing_pages_too_large_xml_path", strH);
            }
        }
        bv3.d0.d(activityA2, intent);
        SnsMethodCalculate.markEndTimeMs("toOnetimeCanvas", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
        b(l());
        activityA.finish();
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.Downgrade");
    }
}
