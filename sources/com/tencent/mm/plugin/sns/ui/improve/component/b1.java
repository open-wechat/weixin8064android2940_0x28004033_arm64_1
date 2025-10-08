package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLayoutManager;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f158965d;

    public b1(ImproveMainUIC improveMainUIC) {
        this.f158965d = improveMainUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$handleToolBarDoubleClick$1");
        ImproveMainUIC improveMainUIC = this.f158965d;
        if (improveMainUIC.O3()) {
            SnsMethodCalculate.markStartTimeMs("access$getHeaderUIC$p", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            SnsMethodCalculate.markEndTimeMs("access$getHeaderUIC$p", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            improveMainUIC.f158916q.showNormalHeader();
            SnsMethodCalculate.markStartTimeMs("access$getDataUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            ImproveDataUIC improveDataUICL3 = improveMainUIC.L3();
            SnsMethodCalculate.markEndTimeMs("access$getDataUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            improveDataUICL3.getClass();
            SnsMethodCalculate.markStartTimeMs("changeToNormalData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            improveDataUICL3.G3().R3(h0.f159022d, false);
            MvvmList mvvmListF3 = improveDataUICL3.F3();
            zy3.e eVar = zy3.e.f448246d;
            mvvmListF3.getClass();
            us4.i.d(mvvmListF3.f143234g, null, new pb3.i0(eVar, mvvmListF3, false, null), 1, null);
            SnsMethodCalculate.markEndTimeMs("changeToNormalData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            improveMainUIC.getRecycleView().getViewTreeObserver().addOnGlobalLayoutListener(new z0(improveMainUIC));
        } else {
            if (improveMainUIC.getLayoutManager().w() > 5) {
                ImproveLayoutManager layoutManager = improveMainUIC.getLayoutManager();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC$handleToolBarDoubleClick$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(layoutManager, "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC$handleToolBarDoubleClick$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
            ImproveRecyclerView recycleView = improveMainUIC.getRecycleView();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(recycleView, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC$handleToolBarDoubleClick$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            recycleView.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recycleView, "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC$handleToolBarDoubleClick$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        improveMainUIC.getRecycleView().f(new a1(improveMainUIC));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$handleToolBarDoubleClick$1");
    }
}
