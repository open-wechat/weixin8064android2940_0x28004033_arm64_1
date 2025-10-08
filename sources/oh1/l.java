package oh1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class l extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f319554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f319555e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f319556f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f319557g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f319558h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f319559i;

    public l(q qVar, h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f319554d = qVar;
        this.f319555e = h3Var;
        this.f319556f = i16;
        this.f319557g = view;
        this.f319558h = i17;
        this.f319559i = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        int i16 = this.f319556f;
        View view = this.f319557g;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f319558h != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f319559i.setListener(null);
        q qVar = this.f319554d;
        h3 h3Var = this.f319555e;
        qVar.x(h3Var);
        qVar.f319580p.remove(h3Var);
        qVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f319554d.A(this.f319555e);
    }
}
