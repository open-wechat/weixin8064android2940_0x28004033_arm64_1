package gw4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class k implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ValueAnimator f256668d;

    /* renamed from: e */
    public final /* synthetic */ m f256669e;

    public k(m mVar, ValueAnimator valueAnimator) {
        this.f256669e = mVar;
        this.f256668d = valueAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        m mVar = this.f256669e;
        Animator.AnimatorListener animatorListener = mVar.f256666h;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(null);
        }
        HashMap map = mVar.f256639b;
        if (map != null) {
            map.remove(this.f256668d);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        m mVar = this.f256669e;
        mVar.getClass();
        Animator.AnimatorListener animatorListener = mVar.f256666h;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(null);
        }
        HashMap map = mVar.f256639b;
        if (map != null) {
            ValueAnimator valueAnimator = this.f256668d;
            Runnable runnable = (Runnable) map.get(valueAnimator);
            if (runnable != null) {
                runnable.run();
            }
            mVar.f256639b.remove(valueAnimator);
        }
        HashMap map2 = mVar.f256639b;
        if (map2 != null && map2.isEmpty()) {
            mVar.f256666h = null;
        }
        mVar.f256642e = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        Animator.AnimatorListener animatorListener = this.f256669e.f256666h;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        m mVar = this.f256669e;
        Animator.AnimatorListener animatorListener = mVar.f256666h;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(null);
        }
        HashMap map = mVar.f256638a;
        if (map != null) {
            ValueAnimator valueAnimator = this.f256668d;
            Runnable runnable = (Runnable) map.get(valueAnimator);
            if (runnable != null) {
                runnable.run();
            }
            mVar.f256638a.remove(valueAnimator);
        }
        mVar.getClass();
    }
}
