package vy3;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a extends t2 {

    /* renamed from: d */
    public final /* synthetic */ ImproveSnsJankUI f387204d;

    public a(ImproveSnsJankUI improveSnsJankUI) {
        this.f387204d = improveSnsJankUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$onCreate$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/ImproveSnsJankUI$onCreate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        int i17 = ImproveSnsJankUI.f158840s;
        SnsMethodCalculate.markStartTimeMs("access$onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        ImproveSnsJankUI improveSnsJankUI = this.f387204d;
        improveSnsJankUI.getClass();
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        if (i16 != 0) {
            if ((i16 == 1 || i16 == 2) && !improveSnsJankUI.f158850q) {
                improveSnsJankUI.f158850q = true;
                improveSnsJankUI.f158849p = System.currentTimeMillis();
            }
        } else if (improveSnsJankUI.f158850q) {
            improveSnsJankUI.f158850q = false;
            e eVar = improveSnsJankUI.f158847n;
            eVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            long j16 = eVar.f387210c;
            SnsMethodCalculate.markEndTimeMs("getPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            long jCurrentTimeMillis = j16 + (System.currentTimeMillis() - improveSnsJankUI.f158849p);
            SnsMethodCalculate.markStartTimeMs("setPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
            eVar.f387210c = jCurrentTimeMillis;
            SnsMethodCalculate.markEndTimeMs("setPageScrollTimeMs", "com.tencent.mm.plugin.sns.ui.improve.JankModel");
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        SnsMethodCalculate.markEndTimeMs("access$onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/ImproveSnsJankUI$onCreate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$onCreate$1");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$onCreate$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/ImproveSnsJankUI$onCreate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/ImproveSnsJankUI$onCreate$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsJankUI$onCreate$1");
    }
}
