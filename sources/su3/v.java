package su3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class v extends bv3.s0 {

    /* renamed from: a */
    public final SnsInfo f359188a;

    /* renamed from: b */
    public final int f359189b;

    /* renamed from: c */
    public final int f359190c;

    /* renamed from: d */
    public final int f359191d;

    /* renamed from: e */
    public final boolean f359192e;

    public v(SnsInfo snsInfo, int i16, int i17, int i18, boolean z16) {
        this.f359188a = snsInfo;
        this.f359189b = i16;
        this.f359190c = i17;
        this.f359191d = i18;
        this.f359192e = z16;
    }

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsInfo snsInfo = this.f359188a;
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdTouchChannelData");
        try {
            jSONObject.putOpt("snsid", pw3.x0.t0(snsInfo.field_snsId));
            String uxinfo = snsInfo.getUxinfo();
            boolean z16 = x8.f182599a;
            String str = "";
            if (uxinfo == null) {
                uxinfo = "";
            }
            jSONObject.putOpt("uxinfo", uxinfo);
            String str2 = snsInfo.getAdXml().adExtInfo;
            if (str2 != null) {
                str = str2;
            }
            jSONObject.putOpt("adExtInfo", str);
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f359189b));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdTouchChannelData");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdTouchChannelData");
        try {
            jSONObject.put("touchDuraion", this.f359190c);
            jSONObject.put("touchCount", this.f359191d);
            jSONObject.put("hasParticleAnim", this.f359192e ? 1 : 0);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdTouchChannelData");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdTouchChannelData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdTouchChannelData");
        return "sns_ad_slider_card_touch_duration_report";
    }
}
