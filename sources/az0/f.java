package az0;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerViewContainer f10396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f10397e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f10398f;

    public f(ThumbPlayerViewContainer thumbPlayerViewContainer, g gVar, FrameLayout frameLayout) {
        this.f10396d = thumbPlayerViewContainer;
        this.f10397e = gVar;
        this.f10398f = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderWith;
        ThumbPlayerViewContainer thumbPlayerViewContainer = this.f10396d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(thumbPlayerViewContainer, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(thumbPlayerViewContainer, "scaleX", 1.05f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(thumbPlayerViewContainer, "scaleY", 1.05f, 1.0f);
        StringBuilder sb6 = new StringBuilder("aniToThumbView >> centerWidth: ");
        FrameLayout frameLayout = this.f10398f;
        sb6.append(frameLayout.getWidth() / 2.0f);
        sb6.append(" centerHeight: ");
        sb6.append(frameLayout.getHeight() / 2.0f);
        String string = sb6.toString();
        g gVar = this.f10397e;
        gVar.f(string);
        thumbPlayerViewContainer.setPivotX(frameLayout.getWidth() / 2.0f);
        thumbPlayerViewContainer.setPivotY(frameLayout.getHeight() / 2.0f);
        AnimatorSet animatorSet = gVar.f10400g;
        if (animatorSet != null) {
            animatorSet.setDuration(300L);
        }
        AnimatorSet animatorSet2 = gVar.f10400g;
        if (animatorSet2 != null) {
            animatorSet2.setInterpolator(new DecelerateInterpolator());
        }
        AnimatorSet animatorSet3 = gVar.f10400g;
        if (animatorSet3 != null) {
            animatorSet3.addListener(new e(thumbPlayerViewContainer));
        }
        AnimatorSet animatorSet4 = gVar.f10400g;
        if (animatorSet4 != null && (builderPlay = animatorSet4.play(objectAnimatorOfFloat2)) != null && (builderWith = builderPlay.with(objectAnimatorOfFloat3)) != null) {
            builderWith.with(objectAnimatorOfFloat);
        }
        AnimatorSet animatorSet5 = gVar.f10400g;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }
}
