package rz3;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImproveContentView f351203d;

    public m(ImproveContentView improveContentView) {
        this.f351203d = improveContentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$shrinkActionTask$1");
        int i16 = ImproveContentView.f159215y;
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        ImproveContentView improveContentView = this.f351203d;
        String str = improveContentView.f159216m;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markStartTimeMs("access$shrinkContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        improveContentView.p();
        SnsMethodCalculate.markEndTimeMs("access$shrinkContent", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$shrinkActionTask$1");
    }
}
