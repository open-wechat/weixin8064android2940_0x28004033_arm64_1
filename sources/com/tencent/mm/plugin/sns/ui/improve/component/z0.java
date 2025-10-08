package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class z0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159160d;

    public z0(ImproveMainUIC improveMainUIC) {
        this.f159160d = improveMainUIC;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$handleToolBarDoubleClick$1$1");
        m2.j("MicroMsg.Improve.MainUIC", "changeToNormalData onGlobalLayout", null);
        ImproveMainUIC improveMainUIC = this.f159160d;
        improveMainUIC.getRecycleView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ImproveRecyclerView recycleView = improveMainUIC.getRecycleView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recycleView, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC$handleToolBarDoubleClick$1$1", "onGlobalLayout", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recycleView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recycleView, "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC$handleToolBarDoubleClick$1$1", "onGlobalLayout", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$handleToolBarDoubleClick$1$1");
    }
}
