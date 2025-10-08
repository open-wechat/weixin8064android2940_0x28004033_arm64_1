package su3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import uq3.i1;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f359095d;

    public f(t tVar) {
        this.f359095d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ADXml adXml;
        uq3.x0 x0Var;
        ADXml adXml2;
        uq3.x0 x0Var2;
        uq3.w0 w0Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f359095d;
        SnsInfo snsInfoJ = t.j(tVar);
        List listC = (snsInfoJ == null || (adXml2 = snsInfoJ.getAdXml()) == null || (x0Var2 = adXml2.adSliderFullCardInfo) == null || (w0Var = x0Var2.f375057e) == null) ? null : w0Var.c();
        boolean z16 = listC == null || listC.isEmpty();
        vv3.h hVar = tVar.f359162d;
        if (!z16 && t.e(tVar) < listC.size() && ((i1) listC.get(t.e(tVar))).a() != null) {
            AdClickActionInfo adClickActionInfoA = ((i1) listC.get(t.e(tVar))).a();
            if (adClickActionInfoA != null) {
                adClickActionInfoA.f152819a = 24;
            }
            au3.n nVarU = tVar.u();
            if (nVarU != null) {
                nVarU.p(adClickActionInfoA, t.j(tVar), t.e(tVar));
            }
            au3.n nVarU2 = tVar.u();
            if (nVarU2 != null) {
                nVarU2.k(view);
            }
            SnsMethodCalculate.markStartTimeMs("getMProductItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            SnsMethodCalculate.markEndTimeMs("getMProductItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            if (hVar != null) {
                hVar.f(view, t.e(tVar));
            }
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$1");
            return;
        }
        SnsInfo snsInfoJ2 = t.j(tVar);
        List<uq3.u0> list = (snsInfoJ2 == null || (adXml = snsInfoJ2.getAdXml()) == null || (x0Var = adXml.adSliderFullCardInfo) == null) ? null : x0Var.resInfoList;
        if (list == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$1");
            return;
        }
        if (list.isEmpty()) {
            m2.e("AdSlideProductItemViewLogic", "doClick adSliderFullCardInfoList is empty", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$1");
            return;
        }
        uq3.u0 u0Var = list.get(t.e(tVar));
        if (u0Var == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$1");
            return;
        }
        AdClickActionInfo adClickActionInfo = u0Var.clickActionInfo;
        if (adClickActionInfo == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$1");
            return;
        }
        adClickActionInfo.f152819a = 24;
        au3.n nVarU3 = tVar.u();
        if (nVarU3 != null) {
            nVarU3.p(adClickActionInfo, t.j(tVar), t.e(tVar));
        }
        au3.n nVarU4 = tVar.u();
        if (nVarU4 != null) {
            nVarU4.k(view);
        }
        SnsMethodCalculate.markStartTimeMs("getMProductItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        SnsMethodCalculate.markEndTimeMs("getMProductItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        if (hVar != null) {
            hVar.f(view, t.e(tVar));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/AdSlideProductItemViewLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic$1");
    }
}
