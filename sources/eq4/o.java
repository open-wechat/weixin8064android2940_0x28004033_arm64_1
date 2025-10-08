package eq4;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class o implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f223218e;

    public o(ExpandableHeroSeekBarView expandableHeroSeekBarView, ObjectAnimator objectAnimator) {
        this.f223217d = expandableHeroSeekBarView;
        this.f223218e = objectAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        ObjectAnimator objectAnimator;
        AtomicReference atomicReference = this.f223217d.f180668n;
        do {
            objectAnimator = this.f223218e;
            if (atomicReference.compareAndSet(objectAnimator, null)) {
                return;
            }
        } while (atomicReference.get() == objectAnimator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
