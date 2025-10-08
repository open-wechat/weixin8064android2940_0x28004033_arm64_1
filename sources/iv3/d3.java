package iv3;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class d3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f272759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f272760e;

    public d3(d4 d4Var, Context context) {
        this.f272759d = d4Var;
        this.f272760e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.plugin.sns.ui.l1 l1Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setUIForNoAnim$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adsocial/AdFireworkCheerComponent$setUIForNoAnim$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d4 d4Var = this.f272759d;
        SnsInfo snsInfo = (SnsInfo) d4Var.i();
        Object objT0 = pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L);
        SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        mt3.a1 a1Var = d4Var.f272768u;
        int i16 = a1Var != null && a1Var.f306594j == 0 ? 1 : 2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("snsid", objT0);
        SnsInfo snsInfo2 = (SnsInfo) d4Var.i();
        jSONObject.put("uxinfo", snsInfo2 != null ? snsInfo2.getUxinfo() : null);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("act_type", 1417);
        jSONObject2.put("act_cnt", 1);
        jSONObject2.put("tag", "clk");
        jSONArray.put(jSONObject2);
        jSONObject.put("ad_trace_msg", jSONArray);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        pw3.l0.a("sns_ad_firework_cheer_btn_clk_report", string);
        if (d4Var.S() != null) {
            SnsMethodCalculate.markStartTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            pp ppVar = d4Var.f272770w;
            if (ppVar != null && (l1Var = ppVar.f160244b) != null) {
                BaseTimeLineItem.BaseViewHolder baseViewHolderS = d4Var.S();
                SnsMethodCalculate.markStartTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
                SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
                l1Var.i(baseViewHolderS, ppVar.i(d4Var.S().f159358c), new mv5());
            }
        }
        Intent intent = new Intent();
        intent.putExtra("list_attr", 16391);
        intent.putExtra("block_contact", nt0.w1.s());
        intent.putExtra("max_limit_num", 1);
        Context context = this.f272760e;
        intent.putExtra("titile", context.getString(R.string.j6l));
        oq4.l.v(context, ".ui.contact.SelectContactUI", intent, 2333);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adsocial/AdFireworkCheerComponent$setUIForNoAnim$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setUIForNoAnim$1");
    }
}
