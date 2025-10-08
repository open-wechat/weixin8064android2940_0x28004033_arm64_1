package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159100d;

    public u0(ImproveMainUIC improveMainUIC) {
        this.f159100d = improveMainUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$forceSmoothToPositionWithOffset$1");
        ImproveMainUIC improveMainUIC = this.f159100d;
        ImproveRecyclerView recycleView = improveMainUIC.getRecycleView();
        int iJ = fz3.d.f234378a.j(improveMainUIC.getContext());
        recycleView.getClass();
        SnsMethodCalculate.markStartTimeMs("forceScrollToPosition", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView");
        recycleView.e1();
        recycleView.q0(0, 0);
        recycleView.f1(1, iJ, 0);
        SnsMethodCalculate.markEndTimeMs("forceScrollToPosition", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$forceSmoothToPositionWithOffset$1");
    }
}
