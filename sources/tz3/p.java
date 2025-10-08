package tz3;

import android.animation.AnimatorSet;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleLivePhotoView f368379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(FlexibleLivePhotoView flexibleLivePhotoView) {
        super(0);
        this.f368379d = flexibleLivePhotoView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$prepareLivePhotoVideoView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$prepareLivePhotoVideoView$2");
        FlexibleLivePhotoView flexibleLivePhotoView = this.f368379d;
        flexibleLivePhotoView.m("onFirstFrameAvailable");
        RelativeLayout videoContainer = FlexibleLivePhotoView.g(flexibleLivePhotoView).getVideoContainer();
        SnsMethodCalculate.markStartTimeMs("access$aniToPlayView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        SnsMethodCalculate.markStartTimeMs("aniToPlayView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        flexibleLivePhotoView.f159282g.post(new g(videoContainer, flexibleLivePhotoView, new AnimatorSet()));
        SnsMethodCalculate.markEndTimeMs("aniToPlayView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        SnsMethodCalculate.markEndTimeMs("access$aniToPlayView", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        FlexibleLivePhotoView.g(flexibleLivePhotoView).getVideoContainer().performHapticFeedback(4);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$prepareLivePhotoVideoView$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$prepareLivePhotoVideoView$2");
        return f0Var;
    }
}
