package fi2;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.FrameworkCircleAnimView;

/* loaded from: classes3.dex */
public final class h implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ FrameworkCircleAnimView f229530d;

    public h(FrameworkCircleAnimView frameworkCircleAnimView) {
        this.f229530d = frameworkCircleAnimView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        FrameworkCircleAnimView frameworkCircleAnimView = this.f229530d;
        if (frameworkCircleAnimView.f115190r) {
            frameworkCircleAnimView.a();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
