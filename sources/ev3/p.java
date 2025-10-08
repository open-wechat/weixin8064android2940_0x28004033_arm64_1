package ev3;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class p extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f224255d;

    public p(u uVar) {
        this.f224255d = uVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mOnScrollListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        boolean zCanScrollHorizontally = recyclerView.canScrollHorizontally(1);
        boolean zCanScrollHorizontally2 = recyclerView.canScrollHorizontally(-1);
        u uVar = this.f224255d;
        uVar.j();
        if (i16 == 0) {
            m2.j(uVar.j(), "onScrollStateChanged, idle", null);
            if (!zCanScrollHorizontally) {
                SnsMethodCalculate.markStartTimeMs("access$setMInStayLeft$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                uVar.H = true;
                SnsMethodCalculate.markEndTimeMs("access$setMInStayLeft$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                SnsMethodCalculate.markStartTimeMs("access$getMRightMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                View viewD = uVar.D();
                SnsMethodCalculate.markEndTimeMs("access$getMRightMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                if (viewD != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewD, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewD.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewD, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            if (!zCanScrollHorizontally2) {
                SnsMethodCalculate.markStartTimeMs("access$setMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                uVar.I = true;
                SnsMethodCalculate.markEndTimeMs("access$setMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                View viewX = u.x(uVar);
                if (viewX != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewX, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewX.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewX, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mOnScrollListener$1");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mOnScrollListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        boolean zCanScrollHorizontally = recyclerView.canScrollHorizontally(1);
        boolean zCanScrollHorizontally2 = recyclerView.canScrollHorizontally(-1);
        u uVar = this.f224255d;
        uVar.j();
        SnsMethodCalculate.markStartTimeMs("access$getMInStayLeft$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMInStayLeft$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markStartTimeMs("access$getMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        if (zCanScrollHorizontally) {
            SnsMethodCalculate.markStartTimeMs("access$getMInStayLeft$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            boolean z16 = uVar.H;
            SnsMethodCalculate.markEndTimeMs("access$getMInStayLeft$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("access$setMInStayLeft$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                uVar.H = false;
                SnsMethodCalculate.markEndTimeMs("access$setMInStayLeft$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                SnsMethodCalculate.markStartTimeMs("access$getMRightMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                View viewD = uVar.D();
                SnsMethodCalculate.markEndTimeMs("access$getMRightMaskView", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                if (viewD != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewD, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewD.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewD, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        if (zCanScrollHorizontally2) {
            SnsMethodCalculate.markStartTimeMs("access$getMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            boolean z17 = uVar.I;
            SnsMethodCalculate.markEndTimeMs("access$getMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            if (z17) {
                SnsMethodCalculate.markStartTimeMs("access$setMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                uVar.I = false;
                SnsMethodCalculate.markEndTimeMs("access$setMInStayRight$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
                View viewX = u.x(uVar);
                if (viewX != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewX, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewX.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewX, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/adbrandtopic/AdBrandTopicComponent$mOnScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mOnScrollListener$1");
    }
}
