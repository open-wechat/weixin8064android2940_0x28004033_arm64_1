package kr;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public class f extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f293665d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f293666e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f293667f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f293668g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f293669h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f293670i;

    public f(k kVar, h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f293670i = kVar;
        this.f293665d = h3Var;
        this.f293666e = i16;
        this.f293667f = view;
        this.f293668g = i17;
        this.f293669h = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i16 = this.f293666e;
        View view = this.f293667f;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f293668g != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f293669h.setListener(null);
        k kVar = this.f293670i;
        h3 h3Var = this.f293665d;
        kVar.x(h3Var);
        kVar.f293699p.remove(h3Var);
        kVar.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f293670i.A(this.f293665d);
    }
}
