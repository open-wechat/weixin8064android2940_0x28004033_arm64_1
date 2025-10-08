package ev3;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f224232d;

    public c(d dVar) {
        this.f224232d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$mOnClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicAdapter$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f224232d;
        if (view != null) {
            try {
                dVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getMRecyclerView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                SnsMethodCalculate.markEndTimeMs("getMRecyclerView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                RecyclerView recyclerView = dVar.f224235f;
                int iT0 = recyclerView != null ? recyclerView.t0(view) : -1;
                StringBuilder sb6 = new StringBuilder("onClick, pos=");
                sb6.append(iT0);
                sb6.append(", itemCount=");
                SnsMethodCalculate.markStartTimeMs("getMAdBrandTopicInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                SnsMethodCalculate.markEndTimeMs("getMAdBrandTopicInfo", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                List listB = dVar.f224234e.b();
                sb6.append(listB != null ? Integer.valueOf(listB.size()) : null);
                m2.j("AdBrandTopicAdapter", sb6.toString(), null);
                SnsMethodCalculate.markStartTimeMs("access$getItemData", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                b0 b0VarV = dVar.v(iT0);
                SnsMethodCalculate.markEndTimeMs("access$getItemData", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                if (b0VarV != null) {
                    SnsMethodCalculate.markStartTimeMs("access$getMOnItemClickListener$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                    b bVar = dVar.f224237h;
                    SnsMethodCalculate.markEndTimeMs("access$getMOnItemClickListener$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter");
                    if (bVar != null) {
                        ((o) bVar).a(view, iT0, b0VarV);
                    }
                } else {
                    m2.e("AdBrandTopicAdapter", "onClick, itemInfo==null", null);
                }
            } catch (Throwable th6) {
                pw3.p.c("AdBrandTopicAdapter", th6);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicAdapter$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicAdapter$mOnClickListener$1");
    }
}
