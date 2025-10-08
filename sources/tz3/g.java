package tz3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f368346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlexibleLivePhotoView f368347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f368348f;

    public g(View view, FlexibleLivePhotoView flexibleLivePhotoView, AnimatorSet animatorSet) {
        this.f368346d = view;
        this.f368347e = flexibleLivePhotoView;
        this.f368348f = animatorSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$aniToPlayView$1");
        View view = this.f368346d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.05f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.05f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        StringBuilder sb6 = new StringBuilder("aniToPlayView >> centerWidth: ");
        FlexibleLivePhotoView flexibleLivePhotoView = this.f368347e;
        sb6.append(FlexibleLivePhotoView.g(flexibleLivePhotoView).getWidth() / 2.0f);
        sb6.append(" centerHeight: ");
        sb6.append(FlexibleLivePhotoView.g(flexibleLivePhotoView).getHeight() / 2.0f);
        flexibleLivePhotoView.m(sb6.toString());
        view.setPivotX(FlexibleLivePhotoView.g(flexibleLivePhotoView).getWidth() / 2.0f);
        view.setPivotY(FlexibleLivePhotoView.g(flexibleLivePhotoView).getHeight() / 2.0f);
        AnimatorSet animatorSet = this.f368348f;
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.start();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$aniToPlayView$1");
    }
}
