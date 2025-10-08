package wz3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class y0 {
    public y0(kotlin.jvm.internal.i iVar) {
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getSTATE_STOP", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getSTATE_STOP$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("access$getSTATE_STOP$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getSTATE_STOP", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        return 1;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        return "IpInteractScheduleVideoController";
    }

    public final void c(SnsInfo snsInfo, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("reportAction", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("snsid", pw3.x0.t0(snsInfo.field_snsId));
        jSONObject.put("uxinfo", snsInfo.getUxinfo());
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i17);
        String str = snsInfo.getAdXml().adExtInfo;
        if (str == null) {
            str = "";
        }
        jSONObject.put("adExtInfo", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("actionType", i16);
        jSONObject.put("extInfo", jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        b();
        m2.j("IpInteractScheduleVideoController", "sns_ad_ip_interact_user_action_report:".concat(string), null);
        pw3.l0.a("sns_ad_ip_interact_user_action_report", string);
        SnsMethodCalculate.markEndTimeMs("reportAction", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
    }
}
