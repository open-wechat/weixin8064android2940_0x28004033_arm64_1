package qr3;

import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import js3.o;
import nx3.n0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f339373a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public int f339374b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final SnsAdNativeLandingPagesUI f339375c;

    /* renamed from: d, reason: collision with root package name */
    public final o f339376d;

    /* renamed from: e, reason: collision with root package name */
    public final AdLandingHBCardComponent f339377e;

    public b(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI, AdLandingHBCardComponent adLandingHBCardComponent, o oVar) {
        this.f339375c = snsAdNativeLandingPagesUI;
        this.f339377e = adLandingHBCardComponent;
        this.f339376d = oVar;
    }

    public JSONArray a() {
        SnsMethodCalculate.markStartTimeMs("getCardCompStatJsonStr", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectB = b(1, false);
        if (jSONObjectB != null) {
            jSONArray.put(jSONObjectB);
        }
        JSONObject jSONObjectB2 = b(2, false);
        if (jSONObjectB2 != null) {
            jSONArray.put(jSONObjectB2);
        }
        JSONObject jSONObjectB3 = b(1, true);
        if (jSONObjectB3 != null) {
            jSONArray.put(jSONObjectB3);
        }
        JSONObject jSONObjectB4 = b(2, true);
        if (jSONObjectB4 != null) {
            jSONArray.put(jSONObjectB4);
        }
        JSONObject jSONObjectB5 = b(4, false);
        if (jSONObjectB5 != null) {
            jSONArray.put(jSONObjectB5);
        }
        if (jSONArray.length() > 0) {
            SnsMethodCalculate.markEndTimeMs("getCardCompStatJsonStr", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
            return jSONArray;
        }
        SnsMethodCalculate.markEndTimeMs("getCardCompStatJsonStr", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        return null;
    }

    public final JSONObject b(int i16, boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("getCardStatInfo", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        a aVar = (a) this.f339373a.get(c(i16, z16));
        JSONObject jSONObject = null;
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("getCardStatInfo", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("toJsonObject", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper$CardStatInfo");
        try {
        } catch (Exception e16) {
            m2.e("HBCardStatistics", "toJsonObject exp=" + e16.toString(), null);
        }
        if (aVar.f339369c > 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("subType", aVar.f339367a);
            jSONObject2.put("isDoubleCard", aVar.f339368b ? 1 : 0);
            int i17 = aVar.f339369c;
            if (i17 > 0) {
                jSONObject2.put("expCnt", i17);
            }
            int i18 = aVar.f339370d;
            if (i18 > 0) {
                jSONObject2.put("btnClkCnt", i18);
            }
            int i19 = aVar.f339371e;
            if (i19 > 0) {
                jSONObject2.put("linkClkCnt", i19);
            }
            if (aVar.f339367a != 1) {
                String str = aVar.f339372f;
                boolean z17 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                jSONObject2.put("giveCardId", str);
            }
            SnsMethodCalculate.markEndTimeMs("toJsonObject", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper$CardStatInfo");
            jSONObject = jSONObject2;
        } else {
            SnsMethodCalculate.markEndTimeMs("toJsonObject", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper$CardStatInfo");
        }
        SnsMethodCalculate.markEndTimeMs("getCardStatInfo", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        return jSONObject;
    }

    public final String c(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z16 ? "3" : "");
        sb6.append(i16);
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        return string;
    }

    public void d(int i16, boolean z16, int i17) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onCardBtnClick", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        String strC = c(i16, z16);
        HashMap map = this.f339373a;
        a aVar = (a) map.get(strC);
        if (aVar == null) {
            aVar = new a(this);
            aVar.f339368b = z16;
            aVar.f339367a = i16;
            aVar.f339372f = this.f339376d.F;
            map.put(strC, aVar);
        }
        if (i17 != 3) {
            aVar.f339370d++;
        } else {
            aVar.f339371e++;
        }
        AdLandingHBCardComponent adLandingHBCardComponent = this.f339377e;
        SnsMethodCalculate.markStartTimeMs("adChannelClickReport", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        try {
            n0 n0VarR7 = this.f339375c.r7();
            String strJ = n0VarR7.j();
            String strO = n0VarR7.o();
            int iL = n0VarR7.l();
            String strE = n0VarR7.e();
            JSONObject jSONObject = new JSONObject();
            if (strJ == null) {
                strJ = "";
            }
            jSONObject.put("snsid", strJ);
            if (strO == null) {
                strO = "";
            }
            jSONObject.put("uxinfo", strO);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, iL);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("btnType", i17);
            if (strE == null) {
                strE = "";
            }
            jSONObject2.put("canvasId", strE);
            adLandingHBCardComponent.getClass();
            SnsMethodCalculate.markStartTimeMs("getTwistCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            String str = adLandingHBCardComponent.f153008x;
            SnsMethodCalculate.markEndTimeMs("getTwistCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent");
            jSONObject2.put("twistCardId", str);
            JSONObject jSONObjectT = adLandingHBCardComponent.T();
            if (jSONObjectT != null) {
                jSONObject2.put("hbCard", jSONObjectT);
            }
            jSONObject.put("extInfo", jSONObject2);
            l0.a("canvas_hb_card_btn_click", jSONObject.toString());
        } catch (Exception e16) {
            m2.e("HBCardStatistics", "reportShakeActionResult, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("adChannelClickReport", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        SnsMethodCalculate.markEndTimeMs("onCardBtnClick", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
    }

    public void e(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onCardExposure", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
        String strC = c(i16, z16);
        HashMap map = this.f339373a;
        a aVar = (a) map.get(strC);
        if (aVar == null) {
            aVar = new a(this);
            aVar.f339368b = z16;
            aVar.f339367a = i16;
            aVar.f339372f = this.f339376d.F;
            map.put(strC, aVar);
        }
        aVar.f339369c++;
        this.f339374b++;
        SnsMethodCalculate.markEndTimeMs("onCardExposure", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardStatHelper");
    }
}
