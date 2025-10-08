package ro2;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.view.whatnews.FinderWhatsNewView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderWhatsNewView f347639d;

    public g(FinderWhatsNewView finderWhatsNewView) {
        this.f347639d = finderWhatsNewView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        this.f347639d.setTranslationX(0.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
    }
}
