package com.tencent.mm.plugin.sns.ui;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f160453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f160454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f160455f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f160456g;

    public rd(SnsInfo snsInfo, int i16, int i17, int i18) {
        this.f160453d = snsInfo;
        this.f160454e = i16;
        this.f160455f = i17;
        this.f160456g = i18;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        long jElapsedRealtime;
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$4");
        SnsInfo snsInfo = this.f160453d;
        int i16 = this.f160454e;
        int i17 = this.f160455f;
        int i18 = this.f160456g;
        String str5 = "";
        SnsMethodCalculate.markStartTimeMs("doReportVideoPlay", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        try {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            jSONObject = new JSONObject();
            str = "run";
        } catch (Exception e16) {
            e = e16;
            str = "run";
        }
        try {
            StringBuilder sb6 = new StringBuilder();
            str2 = "doReportVideoPlay";
            str3 = "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl";
            try {
                sb6.append(snsInfo.field_snsId);
                sb6.append("");
                jSONObject.put("snsid", sb6.toString());
                String str6 = snsInfo.getAdInfo().uxInfo;
                if (str6 != null) {
                    str5 = str6;
                }
                jSONObject.put("uxinfo", str5);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i18);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playCount", i16);
                jSONObject2.put("playTotalTime", i17);
                jSONObject.put("extInfo", jSONObject2);
                String string = jSONObject.toString();
                pw3.l0.a("timeline_fullcard_longpress_exposure", string);
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "reportVideoPlay, content=" + string + ", channel=timeline_fullcard_longpress_exposure, cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                str4 = str2;
            } catch (Exception e17) {
                e = e17;
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "reportVideoPlay, exp=" + e.toString(), null);
                str4 = str2;
                pw3.p.c(str4, e);
                SnsMethodCalculate.markEndTimeMs(str4, str3);
                SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$4");
            }
        } catch (Exception e18) {
            e = e18;
            str2 = "doReportVideoPlay";
            str3 = "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl";
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "reportVideoPlay, exp=" + e.toString(), null);
            str4 = str2;
            pw3.p.c(str4, e);
            SnsMethodCalculate.markEndTimeMs(str4, str3);
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$4");
        }
        SnsMethodCalculate.markEndTimeMs(str4, str3);
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl$4");
    }
}
