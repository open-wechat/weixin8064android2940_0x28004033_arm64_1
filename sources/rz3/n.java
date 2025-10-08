package rz3;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImproveContentView f351205d;

    public n(ImproveContentView improveContentView) {
        this.f351205d = improveContentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$shrinkContent$1");
        ImproveContentView improveContentView = this.f351205d;
        int height = improveContentView.getContentTv().getHeight();
        SnsMethodCalculate.markStartTimeMs("access$setContentShrinkHeight$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        improveContentView.f159226w = height;
        SnsMethodCalculate.markEndTimeMs("access$setContentShrinkHeight$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$shrinkContent$1");
    }
}
