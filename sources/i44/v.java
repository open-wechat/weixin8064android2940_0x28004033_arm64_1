package i44;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public class v extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f266845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f266846e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f266847f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f266848g;

    public v(b0 b0Var, h3 h3Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f266848g = b0Var;
        this.f266845d = h3Var;
        this.f266846e = view;
        this.f266847f = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        View view = this.f266846e;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f266847f.setListener(null);
        b0 b0Var = this.f266848g;
        h3 h3Var = this.f266845d;
        b0Var.h(h3Var);
        b0Var.f266755o.remove(h3Var);
        b0Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f266848g.getClass();
    }
}
