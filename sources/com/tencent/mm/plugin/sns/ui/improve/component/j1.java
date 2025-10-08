package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.KeyEvent;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159038d;

    public j1(ImproveMainUIC improveMainUIC) {
        this.f159038d = improveMainUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$showEndLineView$1");
        SnsMethodCalculate.markStartTimeMs("access$getAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        ImproveMainUIC improveMainUIC = this.f159038d;
        y1 y1VarI3 = improveMainUIC.I3();
        SnsMethodCalculate.markEndTimeMs("access$getAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        KeyEvent.Callback callbackFindViewByPosition = improveMainUIC.getLayoutManager().findViewByPosition(y1VarI3.getData().size());
        if (callbackFindViewByPosition instanceof jz3.s0) {
            ((jz3.s0) callbackFindViewByPosition).a();
        }
        SnsMethodCalculate.markStartTimeMs("access$getBottomLoadingView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        ImproveLoadingMoreView improveLoadingMoreViewK3 = improveMainUIC.K3();
        SnsMethodCalculate.markEndTimeMs("access$getBottomLoadingView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        int i16 = ImproveLoadingMoreView.f159243g;
        SnsMethodCalculate.markStartTimeMs("showEndLine$default", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        improveLoadingMoreViewK3.a(null);
        SnsMethodCalculate.markEndTimeMs("showEndLine$default", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$showEndLineView$1");
    }
}
