package g23;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.RelativeLayout;

/* loaded from: classes2.dex */
public final class m extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f235205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f235206e;

    public m(kotlin.jvm.internal.c0 c0Var, RelativeLayout relativeLayout) {
        this.f235205d = c0Var;
        this.f235206e = relativeLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f235205d.f292771d) {
            return;
        }
        this.f235206e.setVisibility(8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
