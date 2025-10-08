package pr3;

import com.tencent.mm.plugin.appbrand.jsapi.media.e6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class p0 extends bv3.s0 {

    /* renamed from: a, reason: collision with root package name */
    public int f330334a;

    /* renamed from: e, reason: collision with root package name */
    public long f330338e;

    /* renamed from: f, reason: collision with root package name */
    public int f330339f;

    /* renamed from: g, reason: collision with root package name */
    public int f330340g;

    /* renamed from: h, reason: collision with root package name */
    public int f330341h;

    /* renamed from: j, reason: collision with root package name */
    public o0 f330343j;

    /* renamed from: b, reason: collision with root package name */
    public String f330335b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f330336c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f330337d = "";

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f330342i = new ArrayList();

    @Override // bv3.s0
    public void a(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic");
        if (jSONObject != null) {
            jSONObject.putOpt("snsid", this.f330336c);
        }
        if (jSONObject != null) {
            jSONObject.putOpt("uxinfo", this.f330337d);
        }
        if (jSONObject != null) {
            jSONObject.putOpt("aid", this.f330335b);
        }
        if (jSONObject != null) {
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f330334a));
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    @Override // bv3.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(org.json.JSONObject r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pr3.p0.b(org.json.JSONObject):void");
    }

    public final o0 c() {
        SnsMethodCalculate.markStartTimeMs(e6.NAME, "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic");
        o0 o0Var = this.f330343j;
        SnsMethodCalculate.markEndTimeMs(e6.NAME, "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic");
        return o0Var;
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic");
        return "sns_ad_conventional_half_screen_report";
    }
}
