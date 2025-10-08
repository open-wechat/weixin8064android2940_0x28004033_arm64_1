package y62;

import android.animation.Animator;
import android.widget.ScrollView;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class s6 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f431679d;

    public s6(j7 j7Var) {
        this.f431679d = j7Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        j7 j7Var = this.f431679d;
        TextView textView = j7Var.f430976q;
        CharSequence text = textView != null ? textView.getText() : null;
        TextView textView2 = j7Var.f430973p;
        if (textView2 != null) {
            textView2.setText(text);
        }
        ScrollView scrollView = j7Var.f430978r;
        if (scrollView == null) {
            return;
        }
        scrollView.setScrollY(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
