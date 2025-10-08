package bd4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes3.dex */
public final class r0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f14604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f14605f;

    public r0(int i16, View view, z0 z0Var) {
        this.f14603d = i16;
        this.f14604e = view;
        this.f14605f = z0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = this.f14603d;
        if (i16 >= 0 || Math.abs(i16) <= ViewConfiguration.get(this.f14604e.getContext()).getScaledTouchSlop()) {
            return;
        }
        this.f14605f.q();
    }
}
