package pn2;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f329021d;

    public h(di5.a aVar) {
        this.f329021d = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(it, "it");
        if (!kotlin.jvm.internal.o.b(it.getAnimatedValue(), Float.valueOf(0.0f)) || (aVar = this.f329021d) == null) {
            return;
        }
        aVar.invoke();
    }
}
