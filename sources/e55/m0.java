package e55;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.ui.widget.imageview.WeImageButton;

/* loaded from: classes3.dex */
public final class m0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f218839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f218840e;

    public m0(ViewPropertyAnimator viewPropertyAnimator, c1 c1Var) {
        this.f218839d = viewPropertyAnimator;
        this.f218840e = c1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        ViewPropertyAnimator viewPropertyAnimator = this.f218839d;
        viewPropertyAnimator.setListener(null);
        viewPropertyAnimator.setUpdateListener(null);
        c1 c1Var = this.f218840e;
        View viewD = c1Var.d();
        viewD.setOutlineProvider(new t55.a(true, false, 0.0f));
        viewD.setClipToOutline(true);
        c1.a(c1Var);
        Object value = ((oh5.n) c1Var.f218734p).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((WeImageButton) value).setVisibility(0);
    }
}
