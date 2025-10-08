package tz3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes4.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(FlexibleVideoView flexibleVideoView) {
        super(1);
        this.f368380d = flexibleVideoView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestFullDownload$path$1");
        float fFloatValue = ((Number) obj).floatValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestFullDownload$path$1");
        int i16 = FlexibleVideoView.f159310J;
        SnsMethodCalculate.markStartTimeMs("access$getProgressView$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        MMPinProgressBtn mMPinProgressBtn = this.f368380d.f159317m;
        SnsMethodCalculate.markEndTimeMs("access$getProgressView$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
        mMPinProgressBtn.setProgress((int) fFloatValue);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestFullDownload$path$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestFullDownload$path$1");
        return f0Var;
    }
}
