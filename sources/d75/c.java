package d75;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f208659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f208660e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f208661f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f208662g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f208663h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f208664i;

    public c(i iVar, h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f208659d = iVar;
        this.f208660e = h3Var;
        this.f208661f = i16;
        this.f208662g = view;
        this.f208663h = i17;
        this.f208664i = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        o.g(animator, "animator");
        super.onAnimationCancel(animator);
        int i16 = this.f208661f;
        View view = this.f208662g;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f208663h != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        o.g(animator, "animator");
        ViewPropertyAnimator viewPropertyAnimator = this.f208664i;
        viewPropertyAnimator.setUpdateListener(null);
        viewPropertyAnimator.setListener(null);
        this.f208659d.x(this.f208660e);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        o.g(animator, "animator");
        super.onAnimationStart(animator);
        this.f208659d.A(this.f208660e);
    }
}
