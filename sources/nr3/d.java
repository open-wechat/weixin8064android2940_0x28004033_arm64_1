package nr3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class d {

    /* renamed from: a */
    public static final HashMap f313585a = new HashMap();

    public static void a(long j16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("doNotifyMsgClickReport", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", "");
            jSONObject.put("uxinfo", str);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 9);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appointmentId", j16);
            jSONObject2.put("type", i16);
            jSONObject.put("extInfo", jSONObject2);
            pw3.l0.a("general_msg_ad_general_service_msg_click", jSONObject.toString());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdAppointmentHelper", "doCancelReport, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doNotifyMsgClickReport", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
    }

    public static void b(Context context, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("doSnsAdNotifyMsgClick", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdAppointmentHelper", "doSnsAdNotifyMsgClick, param=" + str, null);
        if (context == null || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("doSnsAdNotifyMsgClick", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            long jOptLong = jSONObject.optLong("appointmentId");
            String strOptString = jSONObject.optString("uxInfo");
            if (iOptInt == 0) {
                pw3.l0.d0(jSONObject.optLong("canvasId"), pw3.l0.w(strOptString), "", 32);
                a(jOptLong, strOptString, 0);
            } else if (iOptInt == 1) {
                g(context, jSONObject.optString("h5Url"), strOptString);
                a(jOptLong, strOptString, 1);
            } else if (iOptInt == 2) {
                String strOptString2 = jSONObject.optString("weappUserName");
                String strOptString3 = jSONObject.optString("weappPath");
                String strOptString4 = jSONObject.optString("weappVersion");
                jSONObject.optString("miniProgramType");
                f(strOptString2, strOptString3, strOptString4, strOptString, str2);
                a(jOptLong, strOptString, 2);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdAppointmentHelper", "doSnsAdNotifyMsgClick, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doSnsAdNotifyMsgClick", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
    }

    public static boolean c(String str, String str2, long j16, a aVar) {
        SnsMethodCalculate.markStartTimeMs("getAppointmentStatus", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        HashMap map = f313585a;
        long jLongValue = map.containsKey(Long.valueOf(j16)) ? ((Long) map.get(Long.valueOf(j16))).longValue() : 0L;
        if (jLongValue != 0 && System.currentTimeMillis() - jLongValue <= 30000) {
            SnsMethodCalculate.markEndTimeMs("getAppointmentStatus", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
            return false;
        }
        map.put(Long.valueOf(j16), Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdAppointmentHelper", "getAppointmentStatus, id=" + j16 + ", snsId=" + str + ", lastReqTime=" + jLongValue + ", uxInfo=" + str2, null);
        ot3.o oVar = new ot3.o(str2, j16, 2);
        rg0.j1.d().a(5159, new c(str, j16, 2, aVar));
        rg0.j1.d().g(oVar);
        SnsMethodCalculate.markEndTimeMs("getAppointmentStatus", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        return true;
    }

    public static String d(String str, uq3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("getLocalCacheStatus", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        String str2 = "0";
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("getLocalCacheStatus", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
            return "0";
        }
        long jE = kc.e();
        long j16 = aVar.f374840n;
        if (j16 == 0 || j16 >= jE) {
            String strE = e(aVar.f374827a);
            String strD = com.tencent.mm.sdk.platformtools.a3.q() ? rq3.o.d(str, strE) : AdLandingPagesProxy.getInstance().getAdValue(str, strE);
            if (!TextUtils.isEmpty(strD)) {
                str2 = strD;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdAppointmentHelper", "getLocalCacheState, expireTime=" + aVar.f374840n + ", serverTime=" + jE, null);
            str2 = "1000";
        }
        SnsMethodCalculate.markEndTimeMs("getLocalCacheStatus", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        return str2;
    }

    public static String e(long j16) {
        SnsMethodCalculate.markStartTimeMs("getStatusKey", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        String str = "appointment_status_" + j16;
        SnsMethodCalculate.markEndTimeMs("getStatusKey", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        return str;
    }

    public static void f(String str, String str2, String str3, String str4, String str5) {
        SnsMethodCalculate.markStartTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        try {
            String strY = pw3.l0.y(str4);
            String strI = pw3.l0.I(str4);
            String str6 = pw3.x0.t0(0L) + ":" + str4 + ":" + com.tencent.mm.plugin.sns.model.l4.lb() + ":" + System.currentTimeMillis() + ":" + str5;
            String strC = pw3.l0.c(str2, true);
            pw3.x0.r0(str, strC, str3, strY, strI, str6, str4, 1215);
            com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdAppointmentHelper", "jumpWeApp userName=" + str + ", path=" + strC + ", ver=" + str3 + ", scene=1215, uxinfo=" + str4 + ", sceneNote=" + str6, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdAppointmentHelper", "jumpWeApp, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
    }

    public static void g(Context context, String str, String str2) {
        String strB;
        SnsMethodCalculate.markStartTimeMs("jumpWebUI", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
        try {
            Intent intent = new Intent();
            if (TextUtils.isEmpty(str2)) {
                strB = str;
            } else {
                strB = pw3.x0.b(str, str2);
                pw3.x0.c(intent, str2);
            }
            intent.putExtra("KRightBtn", false);
            SnsAdClick snsAdClick = new SnsAdClick(0, 9, 0L, 3, 0);
            Bundle bundle = new Bundle();
            bundle.putParcelable("KSnsAdTag", snsAdClick);
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("KAnsUxInfo", str2);
            }
            intent.putExtra("jsapiargs", bundle);
            intent.putExtra("rawUrl", strB);
            intent.putExtra("useJs", true);
            intent.putExtra("stastic_scene", 15);
            pw3.x0.a(intent, 87);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdAppointmentHelper", "jumpWebUI, url=" + strB, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdAppointmentHelper", "jumpWebUI, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("jumpWebUI", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper");
    }
}
