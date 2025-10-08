package el5;

import android.animation.Animator;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes14.dex */
public class a implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwipeBackLayout f222015d;

    public a(SwipeBackLayout swipeBackLayout) {
        this.f222015d = swipeBackLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f222015d.invalidate();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
