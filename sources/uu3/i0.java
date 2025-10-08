package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d3 f375833d;

    /* renamed from: e */
    public final /* synthetic */ o0 f375834e;

    /* renamed from: f */
    public final /* synthetic */ SnsInfo f375835f;

    /* renamed from: g */
    public final /* synthetic */ JSONObject f375836g;

    public i0(d3 d3Var, o0 o0Var, SnsInfo snsInfo, JSONObject jSONObject) {
        this.f375833d = d3Var;
        this.f375834e = o0Var;
        this.f375835f = snsInfo;
        this.f375836g = jSONObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        List list;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$9");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d3 d3Var = this.f375833d;
        uq3.e eVar = d3Var.d().f306790b.adConsultBarCarouselInfo;
        AdClickActionInfo adClickActionInfoA = null;
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("getAdConsultBarInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo");
            SnsMethodCalculate.markEndTimeMs("getAdConsultBarInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarCarouselInfo");
            list = eVar.f374884b;
        } else {
            list = null;
        }
        int i16 = 0;
        if (list == null || list.isEmpty()) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$9");
            return;
        }
        o0 o0Var = this.f375834e;
        au3.n nVar = new au3.n(o0Var.D(), o0Var.G(), o0Var.F(), null, null);
        nr3.i4 i4Var = nr3.i4.f313689a;
        SnsInfo snsInfo = this.f375835f;
        com.tencent.mm.plugin.sns.ui.listener.i iVarF = o0Var.B().f();
        ph5.p0 p0Var = ph5.p0.f327427d;
        nVar.x(nr3.i4.c(i4Var, snsInfo, 1, iVarF, null, p0Var, p0Var, null, null, 128, null));
        SnsMethodCalculate.markStartTimeMs("getCurrentClickIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        int i17 = d3Var.W;
        SnsMethodCalculate.markEndTimeMs("getCurrentClickIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        if (i17 < list.size()) {
            SnsMethodCalculate.markStartTimeMs("getCurrentClickIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            i16 = d3Var.W;
            SnsMethodCalculate.markEndTimeMs("getCurrentClickIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        }
        JSONObject jSONObject = this.f375836g;
        if (kotlin.jvm.internal.o.b(jSONObject.optString("click-type"), "consultBarTitleClick")) {
            AdClickActionInfo adClickActionInfoB = ((uq3.g) list.get(i16)).b();
            if (adClickActionInfoB != null) {
                adClickActionInfoB.f152819a = 25;
            }
            adClickActionInfoA = ((uq3.g) list.get(i16)).b();
        } else if (kotlin.jvm.internal.o.b(jSONObject.optString("click-type"), "consultBarButtonClick")) {
            AdClickActionInfo adClickActionInfoA2 = ((uq3.g) list.get(i16)).a();
            if (adClickActionInfoA2 != null) {
                adClickActionInfoA2.f152819a = 26;
            }
            adClickActionInfoA = ((uq3.g) list.get(i16)).a();
        }
        AdClickActionInfo adClickActionInfo = adClickActionInfoA;
        if (adClickActionInfo != null) {
            nVar.n(new au3.c(adClickActionInfo, this.f375835f, 0, null, false, 0, false, null, 248, null));
            nVar.k(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$9");
    }
}
