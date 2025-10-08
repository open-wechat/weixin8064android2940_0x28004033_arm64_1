package bz3;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(ImproveHeaderUIC improveHeaderUIC) {
        super(0);
        this.f18803d = improveHeaderUIC;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$unreadLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$unreadLayout$2");
        ImproveHeaderUIC improveHeaderUIC = this.f18803d;
        ViewGroup viewGroup = (ViewGroup) ImproveHeaderUIC.access$getHeadLayout(improveHeaderUIC).findViewById(R.id.f43657q25);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = s65.x.a(improveHeaderUIC.getContext(), 64.0f) + ImproveHeaderUIC.access$getStatusBarHeight(improveHeaderUIC) + ImproveHeaderUIC.access$getActionBarHeight(improveHeaderUIC);
        viewGroup.setLayoutParams(layoutParams2);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$unreadLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$unreadLayout$2");
        return viewGroup;
    }
}
