package tz3;

import android.widget.RelativeLayout;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleLivePhotoView f368374d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(FlexibleLivePhotoView flexibleLivePhotoView) {
        super(0);
        this.f368374d = flexibleLivePhotoView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$prepareLivePhotoVideoView$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$prepareLivePhotoVideoView$1");
        FlexibleLivePhotoView flexibleLivePhotoView = this.f368374d;
        flexibleLivePhotoView.m("playComplete");
        RelativeLayout videoContainer = FlexibleLivePhotoView.g(flexibleLivePhotoView).getVideoContainer();
        SnsMethodCalculate.markStartTimeMs("access$aniToThumb", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        SnsMethodCalculate.markStartTimeMs("aniToThumb", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        flexibleLivePhotoView.f159282g.post(new i(videoContainer, flexibleLivePhotoView));
        SnsMethodCalculate.markEndTimeMs("aniToThumb", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        SnsMethodCalculate.markEndTimeMs("access$aniToThumb", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$prepareLivePhotoVideoView$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$prepareLivePhotoVideoView$1");
        return f0Var;
    }
}
