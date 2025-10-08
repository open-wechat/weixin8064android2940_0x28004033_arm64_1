package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes3.dex */
public class u extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f7914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7915e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f7916f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f7917g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f7918h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z f7919i;

    public u(z zVar, h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f7919i = zVar;
        this.f7914d = h3Var;
        this.f7915e = i16;
        this.f7916f = view;
        this.f7917g = i17;
        this.f7918h = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i16 = this.f7915e;
        View view = this.f7916f;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f7917g != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f7918h.setListener(null);
        z zVar = this.f7919i;
        h3 h3Var = this.f7914d;
        zVar.x(h3Var);
        zVar.f7994p.remove(h3Var);
        zVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f7919i.A(this.f7914d);
    }
}
