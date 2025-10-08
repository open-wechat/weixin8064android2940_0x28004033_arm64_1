package pr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f330344d;

    public q(r rVar) {
        this.f330344d = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        int i16;
        Object obj;
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper$createHalfScreen$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/helper/halfscreen/AdHalfScreenKefuConfirmHelper$createHalfScreen$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("AdHalfScreenKefuConfirmHelper", "do click, jump to kefu page", null);
        SnsMethodCalculate.markStartTimeMs("access$doClickReport", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        r rVar = this.f330344d;
        rVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doClickReport", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2040, 100);
        mt3.y yVarG = rVar.g();
        if (yVarG != null) {
            SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
            i16 = yVarG.f306866f;
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        } else {
            i16 = 0;
        }
        int i17 = i16 == 0 ? 1 : 2;
        JSONObject jSONObject = new JSONObject();
        mt3.y yVarG2 = rVar.g();
        if (yVarG2 != null) {
            SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
            obj = yVarG2.f306864d;
            SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        } else {
            obj = null;
        }
        jSONObject.put("uxinfo", obj);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i17);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("act_type", 1554);
        jSONObject2.put("act_cnt", 1);
        jSONObject2.put("tag", "clk");
        jSONArray.put(jSONObject2);
        jSONObject.put("ad_trace_msg", jSONArray);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        pw3.l0.a("sns_ad_customer_service_confirm_click_report", string);
        SnsMethodCalculate.markEndTimeMs("doClickReport", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        SnsMethodCalculate.markEndTimeMs("access$doClickReport", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper");
        bu3.u uVar = bu3.u.f18155a;
        mt3.y yVarG3 = rVar.g();
        if (yVarG3 != null) {
            SnsMethodCalculate.markStartTimeMs("getJumpKefuUrl", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
            str = yVarG3.f306879s;
            SnsMethodCalculate.markEndTimeMs("getJumpKefuUrl", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        } else {
            str = null;
        }
        mt3.y yVarG4 = rVar.g();
        if (yVarG4 != null) {
            SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
            str2 = yVarG4.f306864d;
            SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        } else {
            str2 = null;
        }
        View viewH = rVar.h();
        uVar.d(str, str2, viewH != null ? viewH.getContext() : null);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/halfscreen/AdHalfScreenKefuConfirmHelper$createHalfScreen$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenKefuConfirmHelper$createHalfScreen$1");
    }
}
