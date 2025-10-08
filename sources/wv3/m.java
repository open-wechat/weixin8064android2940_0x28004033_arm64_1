package wv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import nx3.n0;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;
import pw3.x0;

/* loaded from: classes4.dex */
public abstract class m {
    public static void a(n0 n0Var, int i16, boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportGetShakeCardIdResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeAdReporter");
        if (n0Var == null) {
            m2.e("ShakeAdReporter", "reportGetShakeCardIdResult, landingPageData==null", null);
            SnsMethodCalculate.markEndTimeMs("reportGetShakeCardIdResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeAdReporter");
            return;
        }
        String strK = n0Var.k();
        String strO = n0Var.o();
        int iL = n0Var.l();
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z17 = x8.f182599a;
            if (strK == null) {
                strK = "";
            }
            jSONObject.put("snsid", strK);
            if (strO == null) {
                strO = "";
            }
            jSONObject.put("uxinfo", strO);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, iL);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", i16);
            jSONObject2.put("encoreShake", z16 ? 1 : 0);
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            l0.a("timeline_shakead_canvas_get_cardId_result", string);
            m2.j("ShakeAdReporter", "reportGetShakeCardIdResult, content=" + string, null);
        } catch (Exception e16) {
            m2.e("ShakeAdReporter", "reportGetShakeCardIdResult exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportGetShakeCardIdResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeAdReporter");
    }

    public static void b(SnsInfo snsInfo, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("reportShakeActionResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeAdReporter");
        if (snsInfo == null) {
            m2.e("ShakeAdReporter", "reportShakeActionResult, landingPageData==null", null);
            SnsMethodCalculate.markEndTimeMs("reportShakeActionResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeAdReporter");
            return;
        }
        String strT0 = x0.t0(snsInfo.field_snsId);
        String uxinfo = snsInfo.getUxinfo();
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z16 = x8.f182599a;
            if (strT0 == null) {
                strT0 = "";
            }
            jSONObject.put("snsid", strT0);
            if (uxinfo == null) {
                uxinfo = "";
            }
            jSONObject.put("uxinfo", uxinfo);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i17);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", i16);
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            l0.a("timeline_shakead_shake_result", string);
            m2.j("ShakeAdReporter", "reportShakeActionResult, content=" + string, null);
        } catch (Exception e16) {
            m2.e("ShakeAdReporter", "reportShakeActionResult exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportShakeActionResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeAdReporter");
    }
}
