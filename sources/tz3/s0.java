package tz3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368401d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(FlexibleVideoView flexibleVideoView) {
        super(0);
        this.f368401d = flexibleVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$textureDisPlay$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$textureDisPlay$2");
        FlexibleScaleTextureView flexibleScaleTextureView = new FlexibleScaleTextureView(this.f368401d.getContext());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$textureDisPlay$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$textureDisPlay$2");
        return flexibleScaleTextureView;
    }
}
