package w13;

import android.animation.Animator;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;

/* loaded from: classes13.dex */
public class e0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ShuffleView f388352d;

    public e0(ShuffleView shuffleView) {
        this.f388352d = shuffleView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ShuffleView shuffleView = this.f388352d;
        shuffleView.A = false;
        shuffleView.f136462t = null;
        shuffleView.f136463u = -1;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f388352d.A = true;
    }
}
