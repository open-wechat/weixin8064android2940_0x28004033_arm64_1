package fa;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import com.google.android.material.transformation.FabTransformationBehavior;
import s9.j;

/* loaded from: classes12.dex */
public class e extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ j f227580d;

    /* renamed from: e */
    public final /* synthetic */ Drawable f227581e;

    public e(FabTransformationBehavior fabTransformationBehavior, j jVar, Drawable drawable) {
        this.f227580d = jVar;
        this.f227581e = drawable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f227580d.setCircularRevealOverlayDrawable(null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f227580d.setCircularRevealOverlayDrawable(this.f227581e);
    }
}
