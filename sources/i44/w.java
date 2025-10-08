package i44;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public class w extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f266849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f266850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f266851f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f266852g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f266853h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f266854i;

    public w(b0 b0Var, h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f266854i = b0Var;
        this.f266849d = h3Var;
        this.f266850e = i16;
        this.f266851f = view;
        this.f266852g = i17;
        this.f266853h = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i16 = this.f266850e;
        View view = this.f266851f;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f266852g != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f266853h.setListener(null);
        b0 b0Var = this.f266854i;
        h3 h3Var = this.f266849d;
        b0Var.x(h3Var);
        b0Var.f266756p.remove(h3Var);
        b0Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f266854i.A(this.f266849d);
    }
}
