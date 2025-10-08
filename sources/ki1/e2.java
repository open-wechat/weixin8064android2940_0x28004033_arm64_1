package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public class e2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f289721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f289722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f289723f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f289724g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f289725h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k2 f289726i;

    public e2(k2 k2Var, h3 h3Var, int i16, View view, int i17, ViewPropertyAnimator viewPropertyAnimator) {
        this.f289726i = k2Var;
        this.f289721d = h3Var;
        this.f289722e = i16;
        this.f289723f = view;
        this.f289724g = i17;
        this.f289725h = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i16 = this.f289722e;
        View view = this.f289723f;
        if (i16 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f289724g != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f289725h.setListener(null);
        k2 k2Var = this.f289726i;
        h3 h3Var = this.f289721d;
        k2Var.x(h3Var);
        k2Var.f289796p.remove(h3Var);
        k2Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f289726i.A(this.f289721d);
    }
}
