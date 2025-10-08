package rz3;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveContentView f351201d;

    public l(ImproveContentView improveContentView) {
        this.f351201d = improveContentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setText$1$1");
        int i16 = ImproveContentView.f159215y;
        SnsMethodCalculate.markStartTimeMs("access$setContentLineCount", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        ImproveContentView improveContentView = this.f351201d;
        improveContentView.getClass();
        SnsMethodCalculate.markStartTimeMs("setContentLineCount", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        kotlinx.coroutines.l.d(y0.b(), p1.f293214a, null, new j(improveContentView, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("setContentLineCount", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markEndTimeMs("access$setContentLineCount", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setText$1$1");
    }
}
