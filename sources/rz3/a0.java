package rz3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.EndMaskView;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveLoadingMoreView f351171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ImproveLoadingMoreView improveLoadingMoreView) {
        super(0);
        this.f351171d = improveLoadingMoreView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView$endLineLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView$endLineLayout$2");
        EndMaskView endMaskView = (EndMaskView) this.f351171d.findViewById(R.id.qij);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView$endLineLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView$endLineLayout$2");
        return endMaskView;
    }
}
