package tz3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368388d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(FlexibleVideoView flexibleVideoView) {
        super(0);
        this.f368388d = flexibleVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$surfaceDisplay$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$surfaceDisplay$2");
        FlexibleScaleSurfaceView flexibleScaleSurfaceView = new FlexibleScaleSurfaceView(this.f368388d.getContext());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$surfaceDisplay$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$surfaceDisplay$2");
        return flexibleScaleSurfaceView;
    }
}
