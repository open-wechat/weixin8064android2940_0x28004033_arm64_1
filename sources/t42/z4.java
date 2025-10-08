package t42;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class z4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f361401d;

    public z4(View view) {
        this.f361401d = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        ah0.v.V(new y4(it, this.f361401d));
    }
}
