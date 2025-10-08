package tz3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f368352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlexibleLivePhotoView f368353e;

    public i(View view, FlexibleLivePhotoView flexibleLivePhotoView) {
        this.f368352d = view;
        this.f368353e = flexibleLivePhotoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$aniToThumb$1");
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f368352d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.05f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 1.05f, 1.0f);
        StringBuilder sb6 = new StringBuilder("aniToThumb >> centerWidth: ");
        FlexibleLivePhotoView flexibleLivePhotoView = this.f368353e;
        sb6.append(FlexibleLivePhotoView.g(flexibleLivePhotoView).getWidth() / 2.0f);
        sb6.append(" centerHeight: ");
        sb6.append(FlexibleLivePhotoView.g(flexibleLivePhotoView).getHeight() / 2.0f);
        flexibleLivePhotoView.m(sb6.toString());
        view.setPivotX(FlexibleLivePhotoView.g(flexibleLivePhotoView).getWidth() / 2.0f);
        view.setPivotY(FlexibleLivePhotoView.g(flexibleLivePhotoView).getHeight() / 2.0f);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new h(flexibleLivePhotoView));
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat);
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$aniToThumb$1");
    }
}
