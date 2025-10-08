package wz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f418280d;

    public a1(c2 c2Var) {
        this.f418280d = c2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/IpInteractScheduleVideoController$startProcessCommandFlow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c2 c2Var = this.f418280d;
        mt3.a1 a1VarH = c2Var.h();
        int i16 = (a1VarH != null ? a1VarH.f306594j : 0) == 0 ? 1 : 2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("snsid", pw3.x0.t0(c2Var.i().field_snsId));
        jSONObject.put("uxinfo", c2Var.i().getUxinfo());
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        String str = c2Var.i().getAdXml().adExtInfo;
        if (str == null) {
            str = "";
        }
        jSONObject.put("adExtInfo", str);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        m2.j("IpInteractScheduleVideoController", "sns_ad_ip_interact_tag_click_report:".concat(string), null);
        pw3.l0.a("sns_ad_ip_interact_tag_click_report", string);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/IpInteractScheduleVideoController$startProcessCommandFlow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$1");
    }
}
