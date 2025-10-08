package pv3;

import bv3.s0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;
import pw3.x0;

/* loaded from: classes4.dex */
public class b extends s0 {

    /* renamed from: a */
    public final SnsInfo f331137a;

    /* renamed from: b */
    public final int f331138b;

    /* renamed from: c */
    public final a f331139c;

    public b(SnsInfo snsInfo, int i16, a aVar) {
        this.f331137a = snsInfo;
        this.f331138b = i16 == 0 ? 1 : 2;
        this.f331139c = aVar;
    }

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsInfo snsInfo = this.f331137a;
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragReportData");
        try {
            jSONObject.putOpt("snsid", x0.t0(snsInfo.field_snsId));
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
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f331138b));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragReportData");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        a aVar = this.f331139c;
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragReportData");
        try {
            jSONObject.put("dragDuration", aVar.f331133a);
            jSONObject.put("dragCount", aVar.f331134b);
            jSONObject.put("jumpCount", aVar.f331135c);
            jSONObject.put("firstPlaybackTime", aVar.f331136d);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragReportData");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragReportData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragReportData");
        return "sns_ad_full_card_drag_image_report";
    }
}
