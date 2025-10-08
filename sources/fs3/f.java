package fs3;

import bv3.s0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class f extends s0 {

    /* renamed from: a, reason: collision with root package name */
    public String f233171a;

    /* renamed from: b, reason: collision with root package name */
    public String f233172b;

    /* renamed from: c, reason: collision with root package name */
    public int f233173c;

    /* renamed from: d, reason: collision with root package name */
    public int f233174d;

    /* renamed from: e, reason: collision with root package name */
    public int f233175e;

    @Override // bv3.s0
    public void a(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageShareReportData");
        try {
            String str = this.f233171a;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("snsid", str);
            String str2 = this.f233172b;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("uxinfo", str2);
            jSONObject.put("adExtInfo", "");
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageShareReportData");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageShareReportData");
        try {
            jSONObject.put("reportType", this.f233173c);
            jSONObject.put("shareScene", this.f233174d);
            jSONObject.put("canvasType", this.f233175e);
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageShareReportData");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageShareReportData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageShareReportData");
        return "sns_ad_canvas_share_report";
    }
}
