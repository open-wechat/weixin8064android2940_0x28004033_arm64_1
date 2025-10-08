package w13;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class g0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ShuffleView f388357d;

    public g0(ShuffleView shuffleView) {
        this.f388357d = shuffleView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ShuffleView shuffleView = this.f388357d;
        shuffleView.A = false;
        View view = shuffleView.f136459q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView$12", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView$12", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ValueAnimator valueAnimator = shuffleView.f136452g;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f388357d.A = true;
    }
}
