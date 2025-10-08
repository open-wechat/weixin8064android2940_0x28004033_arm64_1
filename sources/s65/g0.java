package s65;

import android.animation.Animator;
import com.tencent.mm.view.ExpandTextView;

/* loaded from: classes3.dex */
public class g0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ExpandTextView f352445d;

    public g0(ExpandTextView expandTextView) {
        this.f352445d = expandTextView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ExpandTextView expandTextView = this.f352445d;
        expandTextView.f199988d.setAlpha(1.0f);
        expandTextView.f199988d.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
