package wu3;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f417358d;

    public d(g gVar) {
        this.f417358d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$mOnClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookAdapter$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMRecyclerView$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            g gVar = this.f417358d;
            RecyclerView recyclerView = gVar.f417375h;
            SnsMethodCalculate.markEndTimeMs("access$getMRecyclerView$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            int iT0 = recyclerView != null ? recyclerView.t0(view) : -1;
            StringBuilder sb6 = new StringBuilder("onClick, pos=");
            sb6.append(iT0);
            sb6.append(", itemCount=");
            SnsMethodCalculate.markStartTimeMs("access$getMLookbookCardInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            SnsMethodCalculate.markEndTimeMs("access$getMLookbookCardInfo$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
            sb6.append(gVar.f417374g.c().size());
            m2.j("AdLookbookLogic", sb6.toString(), null);
            if (gVar.v(iT0) != null) {
                SnsMethodCalculate.markStartTimeMs("access$getMOnItemClickListener$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
                c cVar = gVar.f417381q;
                SnsMethodCalculate.markEndTimeMs("access$getMOnItemClickListener$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter");
                if (cVar != null) {
                    SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$mOnItemClickListener$1");
                    m2.j("AdLookbookLogic", "onItemClick, pos=" + iT0, null);
                    k0 k0Var = ((z) cVar).f417532a;
                    if (k0Var.h(view, iT0)) {
                        v0 v0VarA = k0.a(k0Var);
                        v0VarA.getClass();
                        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
                        u0 u0VarD = v0VarA.d(iT0);
                        int iA = u0VarD.a() + 1;
                        SnsMethodCalculate.markStartTimeMs("setClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                        u0VarD.f417515h = iA;
                        SnsMethodCalculate.markEndTimeMs("setClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic$ItemData");
                        m2.j("AdLookbookStatistic", "onItemClick, pos=" + iT0 + ", total=" + v0VarA.d(iT0).a(), null);
                        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookStatistic");
                    } else {
                        m2.e("AdLookbookLogic", "onItemClick failed, pos=" + iT0, null);
                    }
                    SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$mOnItemClickListener$1");
                }
            } else {
                m2.e("AdLookbookLogic", "onClick, itemInfo==null", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookAdapter$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookAdapter$mOnClickListener$1");
    }
}
