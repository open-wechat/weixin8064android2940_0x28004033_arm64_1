package kw4;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f294412d;

    public e(g gVar) {
        this.f294412d = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f294412d.e(animation);
    }
}
