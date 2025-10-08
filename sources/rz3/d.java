package rz3;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImproveCommentView f351175d;

    public d(ImproveCommentView improveCommentView) {
        this.f351175d = improveCommentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView$loadContent$2");
        ImproveCommentView improveCommentView = this.f351175d;
        improveCommentView.requestLayout();
        improveCommentView.invalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveCommentView$loadContent$2");
    }
}
