package k83;

import android.animation.Animator;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;

/* loaded from: classes10.dex */
public class n implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ CollapseView f287517d;

    public n(CollapseView collapseView) {
        this.f287517d = collapseView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f287517d.f141507o.post(new m(this));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
