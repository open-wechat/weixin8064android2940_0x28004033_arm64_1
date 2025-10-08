package tz3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleLivePhotoView f368350d;

    public h(FlexibleLivePhotoView flexibleLivePhotoView) {
        this.f368350d = flexibleLivePhotoView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$aniToThumb$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        FlexibleLivePhotoView flexibleLivePhotoView = this.f368350d;
        FlexibleLivePhotoView.g(flexibleLivePhotoView).setVisibility(8);
        FlexibleLivePhotoView.g(flexibleLivePhotoView).k(false);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$aniToThumb$1$1");
    }
}
