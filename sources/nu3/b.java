package nu3;

import android.view.View;
import bv3.r0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.AdFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import mt3.a1;
import org.json.JSONObject;
import pw3.b0;

/* loaded from: classes4.dex */
public class b implements r0 {

    /* renamed from: a */
    public long f314762a;

    /* renamed from: b */
    public String f314763b;

    /* renamed from: c */
    public int f314764c;

    /* renamed from: d */
    public String f314765d;

    /* renamed from: e */
    public int f314766e;

    /* renamed from: f */
    public int f314767f;

    /* renamed from: g */
    public int f314768g;

    /* renamed from: h */
    public Long f314769h;

    /* renamed from: i */
    public int f314770i;

    public static r0 b(SnsInfo snsInfo, ADInfo aDInfo, ADXml aDXml, boolean z16, boolean z17, View view, a1 a1Var) {
        View viewE;
        SnsMethodCalculate.markStartTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        if (snsInfo == null || aDInfo == null || aDXml == null || view == null) {
            SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            return null;
        }
        if (!snsInfo.isAd()) {
            SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            return null;
        }
        b bVar = new b();
        bVar.f314762a = snsInfo.field_snsId;
        bVar.f314763b = b0.a(aDInfo.uxInfo);
        bVar.f314764c = z16 ? 2 : 1;
        bVar.f314765d = aDXml.adExtInfo;
        bVar.f314770i = z17 ? 2 : 1;
        SnsMethodCalculate.markStartTimeMs("computeAdOffsetScreenTop", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        SnsMethodCalculate.markStartTimeMs("findAdItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("findCommentDetailAdItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            viewE = bVar.e(view, R.id.p7);
            SnsMethodCalculate.markEndTimeMs("findCommentDetailAdItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            SnsMethodCalculate.markEndTimeMs("findAdItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        } else {
            SnsMethodCalculate.markStartTimeMs("findTimelineAdItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            viewE = bVar.e(view, R.id.n9g);
            if (viewE instanceof AdFrameLayout) {
                SnsMethodCalculate.markEndTimeMs("findTimelineAdItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            } else {
                SnsMethodCalculate.markEndTimeMs("findTimelineAdItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
                viewE = view;
            }
            SnsMethodCalculate.markEndTimeMs("findAdItemView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        }
        if (viewE != null) {
            int[] iArr = new int[2];
            viewE.getLocationOnScreen(iArr);
            bVar.f314766e = iArr[1];
        }
        SnsMethodCalculate.markEndTimeMs("computeAdOffsetScreenTop", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        SnsMethodCalculate.markStartTimeMs("computeClickPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int width = view.getWidth();
        int height = view.getHeight();
        bVar.f314767f = iArr2[0] + (width / 2);
        bVar.f314768g = iArr2[1] + (height / 2);
        SnsMethodCalculate.markEndTimeMs("computeClickPosition", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        if (a1Var != null && snsInfo.getTimeLine() != null && snsInfo.getTimeLine().ContentObj != null && snsInfo.getTimeLine().ContentObj.f408747e == 15) {
            bVar.f314769h = Long.valueOf(a1Var.i(bVar.f314762a));
        }
        SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        return bVar;
    }

    public static r0 c(SnsInfo snsInfo, boolean z16, View view, a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        if (snsInfo == null || view == null) {
            SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            return null;
        }
        try {
            if (!snsInfo.isAd()) {
                SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
                return null;
            }
            r0 r0VarB = b(snsInfo, snsInfo.getAdInfo(), snsInfo.getAdXml(), (a1Var == null || a1Var.f306594j == 0) ? false : true, z16, view, a1Var);
            SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            return r0VarB;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("createFeedbackReportData", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            return null;
        }
    }

    public final JSONObject a() {
        SnsMethodCalculate.markStartTimeMs("baseInfo", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("snsid", String.valueOf(this.f314762a));
            String str = this.f314763b;
            boolean z16 = x8.f182599a;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("uxinfo", str);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f314764c);
            String str3 = this.f314765d;
            if (str3 != null) {
                str2 = str3;
            }
            jSONObject.put("adExtInfo", str2);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("baseInfo", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        return jSONObject;
    }

    public final JSONObject d() {
        SnsMethodCalculate.markStartTimeMs("extInfo", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adOffSetTop", this.f314766e);
            jSONObject.put("clickPosX", this.f314767f);
            jSONObject.put("clickPosY", this.f314768g);
            Long l16 = this.f314769h;
            if (l16 != null) {
                jSONObject.put("videoPlayTime", l16.longValue());
            }
            jSONObject.put("buttonType", this.f314770i);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("extInfo", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        return jSONObject;
    }

    public final View e(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("findTargetUpperLevelView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        if (view != null) {
            do {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } while (view.getId() != i16);
        }
        SnsMethodCalculate.markEndTimeMs("findTargetUpperLevelView", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        return view;
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        return "timeline_ad_feedback_and_sns_button_click";
    }

    @Override // bv3.r0
    public String j() {
        String string;
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
        try {
            SnsMethodCalculate.markStartTimeMs("toContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            try {
                JSONObject jSONObjectA = a();
                jSONObjectA.put("extInfo", d());
                string = jSONObjectA.toString();
                SnsMethodCalculate.markEndTimeMs("toContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            } catch (Throwable unused) {
                SnsMethodCalculate.markEndTimeMs("toContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
                string = "{}";
            }
            SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            return string;
        } catch (Throwable unused2) {
            SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.ad.timeline.feedback.data.AdFeedbackChannelData");
            return "";
        }
    }
}
