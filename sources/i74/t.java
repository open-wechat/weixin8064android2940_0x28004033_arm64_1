package i74;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes2.dex */
public final class t extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f268128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f268129e;

    public t(int i16, View view) {
        this.f268128d = i16;
        this.f268129e = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = this.f268128d;
        if (i16 < 0) {
            Math.abs(i16);
            ViewConfiguration.get(this.f268129e.getContext()).getScaledTouchSlop();
        }
    }
}
