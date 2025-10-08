package w13;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShuffleView f388359d;

    public h0(ShuffleView shuffleView) {
        this.f388359d = shuffleView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ShuffleView shuffleView = this.f388359d;
        ((ArrayList) shuffleView.f136449d).remove(shuffleView.f136458p);
        ValueAnimator valueAnimator = shuffleView.f136451f;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        shuffleView.i(shuffleView.f136461s);
        if (shuffleView.f136464v <= 0) {
            shuffleView.f136460r = null;
            shuffleView.f136461s = 0;
        } else {
            int iRandom = (int) (Math.random() * shuffleView.f136464v);
            shuffleView.f136461s = iRandom;
            shuffleView.f136460r = (View) ((ArrayList) shuffleView.f136449d).get(iRandom);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
