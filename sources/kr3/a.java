package kr3;

import bv3.s0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a extends s0 {

    /* renamed from: a, reason: collision with root package name */
    public String f293759a;

    /* renamed from: b, reason: collision with root package name */
    public String f293760b;

    /* renamed from: c, reason: collision with root package name */
    public int f293761c;

    /* renamed from: d, reason: collision with root package name */
    public String f293762d;

    /* renamed from: e, reason: collision with root package name */
    public int f293763e;

    /* renamed from: f, reason: collision with root package name */
    public int f293764f;

    /* renamed from: g, reason: collision with root package name */
    public int f293765g;

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.halfscreen.report.AdDownloadHalfScreenChannel");
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("snsid", this.f293759a);
            } catch (Throwable unused) {
            }
        }
        if (jSONObject != null) {
            jSONObject.putOpt("uxinfo", this.f293760b);
        }
        if (jSONObject != null) {
            jSONObject.putOpt("adExtInfo", this.f293762d);
        }
        if (jSONObject != null) {
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f293761c));
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.halfscreen.report.AdDownloadHalfScreenChannel");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.halfscreen.report.AdDownloadHalfScreenChannel");
        if (jSONObject != null) {
            jSONObject.putOpt("clickAction", Integer.valueOf(this.f293763e));
        }
        if (jSONObject != null) {
            jSONObject.putOpt("downloadStatus", Integer.valueOf(this.f293764f));
        }
        if (jSONObject != null) {
            jSONObject.putOpt("autoDownload", Integer.valueOf(this.f293765g));
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.halfscreen.report.AdDownloadHalfScreenChannel");
    }

    public final void c(String str, String str2, int i16, String str3, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.ad.halfscreen.report.AdDownloadHalfScreenChannel");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.f293759a = str;
        if (str2 == null) {
            str2 = "";
        }
        this.f293760b = str2;
        this.f293761c = i16;
        this.f293762d = str3;
        this.f293763e = i17;
        this.f293764f = i18;
        this.f293765g = i19;
        SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.ad.halfscreen.report.AdDownloadHalfScreenChannel");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.halfscreen.report.AdDownloadHalfScreenChannel");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.halfscreen.report.AdDownloadHalfScreenChannel");
        return "sns_ad_half_screen_download_report";
    }
}
