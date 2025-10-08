package cs3;

import android.graphics.Point;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class y extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws JSONException {
        oh5.l lVar;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvas");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("canvasKey");
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.DynamicCanvas", "the dynamic canvas key is empty!!!", null);
            b(g("the key is empty!!!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvas");
            return;
        }
        qs3.l lVarB = env.b();
        String strH = lVarB.h();
        String strA = strH == null || strH.length() == 0 ? "" : pt3.a.a(lVarB.h());
        qs3.j jVar = qs3.j.f339563a;
        kotlin.jvm.internal.o.d(strOptString);
        qs3.y yVarC = jVar.c(strOptString);
        SnsMethodCalculate.markStartTimeMs("getScreenSize", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvas");
        Point pointH = oj.h(com.tencent.mm.sdk.platformtools.a3.f181960a);
        try {
            lVar = new oh5.l(Integer.valueOf(pointH.x), Integer.valueOf(pointH.y));
        } catch (Throwable unused) {
            lVar = new oh5.l(0, 0);
        }
        SnsMethodCalculate.markEndTimeMs("getScreenSize", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvas");
        if (qs3.j.i(yVarC)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dynamicCanvas", yVarC.a());
            jSONObject.put("dynamicInfo", lVarB.D());
            jSONObject.put("adType", lVarB.C());
            SnsMethodCalculate.markStartTimeMs("getOutIndex", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            int i16 = lVarB.D;
            SnsMethodCalculate.markEndTimeMs("getOutIndex", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            jSONObject.put("outIndex", i16);
            jSONObject.put("canvasKey", lVarB.F());
            SnsMethodCalculate.markStartTimeMs("getRecSrc", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            int i17 = lVarB.C;
            SnsMethodCalculate.markEndTimeMs("getRecSrc", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            jSONObject.put("isRecSrc", i17 == 2);
            jSONObject.put("openAudio", lVarB.t());
            jSONObject.put("aid", lVarB.c());
            jSONObject.put("traceId", lVarB.m());
            SnsMethodCalculate.markStartTimeMs("getOriginSource", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            int iG = lVarB.g();
            SnsMethodCalculate.markEndTimeMs("getOriginSource", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            jSONObject.put("originSource", iG);
            jSONObject.put(oa.b.SOURCE, lVarB.l());
            jSONObject.put("uxInfo", fs3.h.a(lVarB));
            SnsMethodCalculate.markStartTimeMs("getUin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            String str = lVarB.f315177f;
            SnsMethodCalculate.markEndTimeMs("getUin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            jSONObject.put("uin", str);
            jSONObject.put("pId", pw3.l0.G(fs3.h.a(lVarB)));
            jSONObject.put("commonDeviceInfo", xq3.b.b());
            jSONObject.put("screenWidth", ((Number) lVar.f319907d).intValue());
            jSONObject.put("screenHeight", ((Number) lVar.f319908e).intValue());
            SnsMethodCalculate.markStartTimeMs("getAdSightVideoSeekTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            long j16 = lVarB.f315189r;
            SnsMethodCalculate.markEndTimeMs("getAdSightVideoSeekTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
            jSONObject.put("outPlaybackTime", j16);
            jSONObject.put("bizAppId", strA);
            if (lVarB.E() == 1) {
                jSONObject.put("halfScreenMode", false);
                jSONObject.put("halfScreenPageHeight", 0);
            } else {
                jSONObject.put("halfScreenMode", lVarB.s());
                SnsMethodCalculate.markStartTimeMs("getHalfScreenHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
                int i18 = lVarB.B;
                SnsMethodCalculate.markEndTimeMs("getHalfScreenHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageData");
                jSONObject.put("halfScreenPageHeight", i18);
            }
            SnsMethodCalculate.markStartTimeMs("getForbidBackToBizApp", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            boolean z16 = lVarB.N;
            SnsMethodCalculate.markEndTimeMs("getForbidBackToBizApp", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
            jSONObject.put("forbidBackToBizApp", z16);
            m(jSONObject);
            b(jSONObject);
        } else {
            b(bs3.d.k(this, -1, "there is no page data", null, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.GetDynamicCanvas");
    }
}
