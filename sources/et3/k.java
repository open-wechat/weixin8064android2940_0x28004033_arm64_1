package et3;

import android.view.View;
import bu3.u;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.l0;

/* loaded from: classes4.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f223919d;

    public k(l lVar) {
        this.f223919d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC$refreshView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/ui/uic/AdKefuBottomComponentUIC$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("AdKefuBottomComponentUIC", "do click, jump to kefu page", null);
        l lVar = this.f223919d;
        int i16 = lVar.D3() ? 1554 : 1555;
        SnsMethodCalculate.markStartTimeMs("access$doClickReport", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        SnsMethodCalculate.markStartTimeMs("doClickReport", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        if (lVar.D3()) {
            g0.INSTANCE.y(2040, 100);
        } else {
            g0.INSTANCE.y(2040, 101);
        }
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        int i17 = lVar.f223908h;
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        int i18 = i17 == 0 ? 1 : 2;
        JSONObject jSONObject = new JSONObject();
        SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        Object obj = lVar.f223906f;
        SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        jSONObject.put("uxinfo", obj);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i18);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("act_type", i16);
        jSONObject2.put("act_cnt", 1);
        jSONObject2.put("tag", "clk");
        jSONArray.put(jSONObject2);
        jSONObject.put("ad_trace_msg", jSONArray);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        l0.a("sns_ad_customer_service_confirm_click_report", string);
        SnsMethodCalculate.markEndTimeMs("doClickReport", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        SnsMethodCalculate.markEndTimeMs("access$doClickReport", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        u uVar = u.f18155a;
        SnsMethodCalculate.markStartTimeMs("getJumpKefuUrl", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        String str = lVar.f223921s;
        SnsMethodCalculate.markEndTimeMs("getJumpKefuUrl", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        String str2 = lVar.f223906f;
        SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBaseGeneralPageUIC");
        uVar.d(str, str2, lVar.getActivity());
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/ui/uic/AdKefuBottomComponentUIC$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC$refreshView$1");
    }
}
