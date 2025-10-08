package rz3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImproveLoadingMoreView f351173d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ImproveLoadingMoreView improveLoadingMoreView) {
        super(0);
        this.f351173d = improveLoadingMoreView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView$loadLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView$loadLayout$2");
        View viewFindViewById = this.f351173d.findViewById(R.id.im9);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView$loadLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView$loadLayout$2");
        return viewFindViewById;
    }
}
