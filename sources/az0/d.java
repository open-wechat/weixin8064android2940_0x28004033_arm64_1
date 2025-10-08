package az0;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f10392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerViewContainer f10393e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f10394f;

    public d(g gVar, ThumbPlayerViewContainer thumbPlayerViewContainer, FrameLayout frameLayout) {
        this.f10392d = gVar;
        this.f10393e = thumbPlayerViewContainer;
        this.f10394f = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderWith;
        AnimatorSet animatorSet = new AnimatorSet();
        g gVar = this.f10392d;
        gVar.f10399f = animatorSet;
        ThumbPlayerViewContainer thumbPlayerViewContainer = this.f10393e;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(thumbPlayerViewContainer, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(thumbPlayerViewContainer, "scaleX", 1.0f, 1.05f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(thumbPlayerViewContainer, "scaleY", 1.0f, 1.05f);
        StringBuilder sb6 = new StringBuilder("aniToPlayView >> centerWidth: ");
        FrameLayout frameLayout = this.f10394f;
        sb6.append(frameLayout.getWidth() / 2.0f);
        sb6.append(" centerHeight: ");
        sb6.append(frameLayout.getHeight() / 2.0f);
        gVar.f(sb6.toString());
        thumbPlayerViewContainer.setPivotX(frameLayout.getWidth() / 2.0f);
        thumbPlayerViewContainer.setPivotY(frameLayout.getHeight() / 2.0f);
        AnimatorSet animatorSet2 = gVar.f10399f;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(300L);
        }
        AnimatorSet animatorSet3 = gVar.f10399f;
        if (animatorSet3 != null) {
            animatorSet3.setInterpolator(new DecelerateInterpolator());
        }
        AnimatorSet animatorSet4 = gVar.f10399f;
        if (animatorSet4 != null && (builderPlay = animatorSet4.play(objectAnimatorOfFloat2)) != null && (builderWith = builderPlay.with(objectAnimatorOfFloat3)) != null) {
            builderWith.with(objectAnimatorOfFloat);
        }
        AnimatorSet animatorSet5 = gVar.f10399f;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }
}
