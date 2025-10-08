package i44;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public class f extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f266771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f266772e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f266773f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f266774g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f266775h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f266776i;

    public f(k kVar, h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f266776i = kVar;
        this.f266771d = h3Var;
        this.f266772e = i16;
        this.f266773f = view;
        this.f266774g = i17;
        this.f266775h = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i16 = this.f266772e;
        View view = this.f266773f;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f266774g != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f266775h.setListener(null);
        k kVar = this.f266776i;
        h3 h3Var = this.f266771d;
        kVar.x(h3Var);
        kVar.f266811p.remove(h3Var);
        kVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f266776i.A(this.f266771d);
    }
}
