package gw4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class h implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ ValueAnimator f256662d;

    /* renamed from: e */
    public final /* synthetic */ j f256663e;

    public h(j jVar, ValueAnimator valueAnimator) {
        this.f256663e = jVar;
        this.f256662d = valueAnimator;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        j jVar = this.f256663e;
        Animator.AnimatorListener animatorListener = jVar.f256666h;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(null);
        }
        jVar.f256667i = null;
        HashMap map = jVar.f256639b;
        if (map != null) {
            map.remove(this.f256662d);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        j jVar = this.f256663e;
        jVar.getClass();
        jVar.f256667i = null;
        Animator.AnimatorListener animatorListener = jVar.f256666h;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(null);
        }
        HashMap map = jVar.f256639b;
        if (map != null) {
            ValueAnimator valueAnimator = this.f256662d;
            Runnable runnable = (Runnable) map.get(valueAnimator);
            if (runnable != null) {
                runnable.run();
            }
            jVar.f256639b.remove(valueAnimator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        Animator.AnimatorListener animatorListener = this.f256663e.f256666h;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        j jVar = this.f256663e;
        Animator.AnimatorListener animatorListener = jVar.f256666h;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(null);
        }
        HashMap map = jVar.f256638a;
        if (map != null) {
            ValueAnimator valueAnimator = this.f256662d;
            Runnable runnable = (Runnable) map.get(valueAnimator);
            if (runnable != null) {
                runnable.run();
            }
            jVar.f256638a.remove(valueAnimator);
        }
        jVar.getClass();
    }
}
