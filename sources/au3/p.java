package au3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import e64.r0;
import org.json.JSONObject;
import pw3.l0;
import s44.g1;

/* loaded from: classes4.dex */
public final class p implements g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f9357a;

    public p(o oVar) {
        this.f9357a = oVar;
    }

    @Override // s44.g1
    public final void onFinishAction(int i16, String str, r0 r0Var) {
        o oVar = this.f9357a;
        SnsMethodCalculate.markStartTimeMs("onFinishAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$jumpToTextStatus$1");
        m2.j("AdJumpTextStatusUIHelper", "callback:  result = " + i16 + ", errMsg = " + str + ",  info = " + r0Var, null);
        if (i16 == 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                oVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$ReportInfo");
                SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$ReportInfo");
                jSONObject.put("snsid", oVar.f9354e);
                oVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$ReportInfo");
                SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$ReportInfo");
                jSONObject.put("uxinfo", oVar.f9353d);
                oVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$ReportInfo");
                SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$ReportInfo");
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, oVar.f9355f);
                oVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getAdExtInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$ReportInfo");
                SnsMethodCalculate.markEndTimeMs("getAdExtInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$ReportInfo");
                jSONObject.put("adExtInfo", oVar.f9356g);
                l0.a("sns_ad_state_publish_user_confirm", jSONObject.toString());
            } catch (Throwable th6) {
                m2.n("AdJumpTextStatusUIHelper", th6, "adChannelCgiReport error!", new Object[0]);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFinishAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdJumpTextStatusUIHelper$jumpToTextStatus$1");
    }
}
