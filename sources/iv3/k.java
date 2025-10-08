package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class k extends bv3.s0 {

    /* renamed from: a, reason: collision with root package name */
    public String f272848a;

    /* renamed from: b, reason: collision with root package name */
    public String f272849b;

    /* renamed from: c, reason: collision with root package name */
    public int f272850c;

    /* renamed from: d, reason: collision with root package name */
    public int f272851d;

    /* renamed from: e, reason: collision with root package name */
    public int f272852e;

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttractAnimationChannel");
        try {
            jSONObject.putOpt("snsid", this.f272848a);
            jSONObject.putOpt("uxinfo", this.f272849b);
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f272850c == 0 ? 1 : 2));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttractAnimationChannel");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttractAnimationChannel");
        try {
            jSONObject.putOpt("playCount", Integer.valueOf(this.f272851d));
            jSONObject.putOpt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, Integer.valueOf(this.f272852e));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttractAnimationChannel");
    }

    public void c(String str, String str2, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttractAnimationChannel");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.f272848a = str;
        if (str2 == null) {
            str2 = "";
        }
        this.f272849b = str2;
        this.f272850c = i16;
        this.f272851d = i17;
        this.f272852e = i18;
        SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttractAnimationChannel");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttractAnimationChannel");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttractAnimationChannel");
        return "sns_ad_card_like_attracting_animation_played";
    }
}
