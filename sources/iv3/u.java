package iv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f273031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(n nVar) {
        super(0);
        this.f273031d = nVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        String str;
        zx3.n nVar;
        zx3.e0 e0VarC;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$1");
        l lVar = q1.Y;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
        n dataRef = this.f273031d;
        kotlin.jvm.internal.o.g(dataRef, "dataRef");
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
        SnsInfo snsInfo = dataRef.f272897b;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
        } else {
            SnsMethodCalculate.markStartTimeMs("getTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            int i16 = dataRef.f272898c;
            SnsMethodCalculate.markEndTimeMs("getTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            SnsMethodCalculate.markStartTimeMs("getContinuousLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            int i17 = dataRef.f272899d;
            SnsMethodCalculate.markEndTimeMs("getContinuousLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            SnsMethodCalculate.markStartTimeMs("getBannerPlayCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            int i18 = dataRef.f272900e;
            SnsMethodCalculate.markEndTimeMs("getBannerPlayCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", pw3.x0.t0(snsInfo.field_snsId));
            jSONObject.put("uxinfo", snsInfo.getUxinfo());
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, dataRef.f272896a);
            String str2 = snsInfo.getAdXml().adExtInfo;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("adExtInfo", str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("extInfo", jSONObject2);
            zx3.c cVar = snsInfo.getAdXml().adSocialInfo;
            if (cVar == null || (nVar = cVar.f447925l) == null || (e0VarC = nVar.c()) == null) {
                str = null;
            } else {
                SnsMethodCalculate.markStartTimeMs("getRequestId", "com.tencent.mm.plugin.sns.storage.adsocial.TagInfo");
                str = e0VarC.f447940a;
                SnsMethodCalculate.markEndTimeMs("getRequestId", "com.tencent.mm.plugin.sns.storage.adsocial.TagInfo");
            }
            jSONObject2.put("numberRequestId", str);
            jSONObject2.put("totalLikeCount", i16);
            jSONObject2.put("continuousLikeCount", i17);
            jSONObject2.put("bannerPlayCount", i18);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
            com.tencent.mm.sdk.platformtools.m2.j("AdContinuousLikeComponent", "sns_ad_continuous_like_report:".concat(string), null);
            pw3.l0.a("sns_ad_continuous_like_report", string);
            SnsMethodCalculate.markStartTimeMs("setTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            dataRef.f272898c = 0;
            SnsMethodCalculate.markEndTimeMs("setTotalLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            SnsMethodCalculate.markStartTimeMs("setContinuousLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            dataRef.f272899d = 0;
            SnsMethodCalculate.markEndTimeMs("setContinuousLikeCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            SnsMethodCalculate.markStartTimeMs("setBannerPlayCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            dataRef.f272900e = 0;
            SnsMethodCalculate.markEndTimeMs("setBannerPlayCount", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$ReportStruct");
            SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$1");
        return f0Var;
    }
}
