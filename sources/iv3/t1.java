package iv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f273017d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(s1 s1Var) {
        super(0);
        this.f273017d = s1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        zx3.p pVar;
        zx3.t tVarJ;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$1");
        r1 r1Var = d4.V;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion");
        s1 dataRef = this.f273017d;
        kotlin.jvm.internal.o.g(dataRef, "dataRef");
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$ReportStruct");
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$ReportStruct");
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$ReportStruct");
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$ReportStruct");
        SnsInfo snsInfo = dataRef.f272999b;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion");
        } else {
            SnsMethodCalculate.markStartTimeMs("getTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$ReportStruct");
            int i16 = dataRef.f273000c;
            SnsMethodCalculate.markEndTimeMs("getTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$ReportStruct");
            r1Var.c(3);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", pw3.x0.t0(snsInfo.field_snsId));
            jSONObject.put("uxinfo", snsInfo.getUxinfo());
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, dataRef.f272998a);
            String str = snsInfo.getAdXml().adExtInfo;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("adExtInfo", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("extInfo", jSONObject2);
            zx3.c cVar = snsInfo.getAdXml().adSocialInfo;
            if (cVar != null && (pVar = cVar.f447926m) != null && (tVarJ = pVar.j()) != null) {
                SnsMethodCalculate.markStartTimeMs("getNumberRequestId", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
                String str3 = tVarJ.f448007a;
                SnsMethodCalculate.markEndTimeMs("getNumberRequestId", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
                if (str3 != null) {
                    str2 = str3;
                }
            }
            jSONObject2.put("numberRequestId", str2);
            jSONObject2.put("totalLikeCount", i16);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            com.tencent.mm.sdk.platformtools.m2.j("AdFireworkCheerComponent", "sns_ad_firework_cheer_report:".concat(string), null);
            pw3.l0.a("sns_ad_firework_cheer_report", string);
            SnsMethodCalculate.markStartTimeMs("setTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$ReportStruct");
            dataRef.f273000c = 0;
            SnsMethodCalculate.markEndTimeMs("setTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$ReportStruct");
            SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$1");
        return f0Var;
    }
}
