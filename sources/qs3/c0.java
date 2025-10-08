package qs3;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;

/* loaded from: classes4.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f339534a = new c0();

    public final boolean a(Context context, String canvasKey, l pageParameter) {
        boolean z16;
        String strOptString;
        SnsMethodCalculate.markStartTimeMs("doDowngradeWithCanvasKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(canvasKey, "canvasKey");
        kotlin.jvm.internal.o.g(pageParameter, "pageParameter");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 40);
        y yVarC = j.f339563a.c(canvasKey);
        if (!j.i(yVarC)) {
            m2.e("SnsAd.VangoghDowngrade", "there is no vangogh page with the canvas key, ".concat(canvasKey), null);
            SnsMethodCalculate.markEndTimeMs("doDowngradeWithCanvasKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
            return false;
        }
        String strA = yVarC.a();
        SnsMethodCalculate.markStartTimeMs("analyzeVangoghData", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
        String str = "";
        b0 b0Var = new b0(0, "");
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(strA).optJSONObject("fallback");
            if (jSONObjectOptJSONObject != null) {
                SnsMethodCalculate.markStartTimeMs("parseDowngradeConfig", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
                int iOptInt = jSONObjectOptJSONObject.optInt("type", 0);
                if (iOptInt == 1 && (strOptString = jSONObjectOptJSONObject.optString("url")) != null) {
                    str = strOptString;
                }
                b0 b0Var2 = new b0(iOptInt, str);
                SnsMethodCalculate.markEndTimeMs("parseDowngradeConfig", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
                b0Var = b0Var2;
            }
        } catch (JSONException unused) {
            m2.e("SnsAd.VangoghDowngrade", "the vangogh data is invalid json object, please check it!", null);
            if (l0.V()) {
                m2.j("SnsAd.VangoghDowngrade", "the vangogh data is " + strA, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("analyzeVangoghData", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
        SnsMethodCalculate.markStartTimeMs("doDowngradeAction", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
        if (b0Var.f339532a == 1) {
            SnsMethodCalculate.markStartTimeMs("downgradeToWeb", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
            SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
            SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
            Object obj = b0Var.f339533b;
            if (obj instanceof String) {
                SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
                SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
                if (((CharSequence) obj).length() > 0) {
                    SnsMethodCalculate.markStartTimeMs("getValue", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
                    SnsMethodCalculate.markEndTimeMs("getValue", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport$VangoghDowngradeData");
                    bv3.a0.b(context, (String) obj, pageParameter, pageParameter.l(), 0L, "", true);
                    SnsMethodCalculate.markEndTimeMs("downgradeToWeb", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
                    z16 = true;
                }
            }
            SnsMethodCalculate.markEndTimeMs("downgradeToWeb", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
            z16 = false;
        } else {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("doDowngradeAction", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 41);
        }
        SnsMethodCalculate.markEndTimeMs("doDowngradeWithCanvasKey", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
        return z16;
    }

    public final void b(Context context, String query, Bundle extraData) {
        String strOptString;
        SnsMethodCalculate.markStartTimeMs("doDowngradeWithQuery", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        try {
            strOptString = new JSONObject(query).optString("canvasKey");
        } catch (JSONException unused) {
            m2.e("SnsAd.VangoghDowngrade", "the query is invalid!!!", null);
            strOptString = "";
        }
        kotlin.jvm.internal.o.d(strOptString);
        if (strOptString.length() == 0) {
            m2.e("SnsAd.VangoghDowngrade", "the canvas key is empty!!!", null);
            SnsMethodCalculate.markEndTimeMs("doDowngradeWithQuery", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
            return;
        }
        l lVar = new l();
        i0.c(lVar, extraData);
        i0.a(lVar);
        if (!a(context, strOptString, lVar)) {
            m2.s("SnsAd.VangoghDowngrade", "the canvasKey's downgrade don't be handled.", null);
        }
        SnsMethodCalculate.markEndTimeMs("doDowngradeWithQuery", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghDowngradeSupport");
    }
}
