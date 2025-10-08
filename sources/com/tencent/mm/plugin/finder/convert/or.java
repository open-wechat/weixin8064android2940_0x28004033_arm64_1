package com.tencent.mm.plugin.finder.convert;

import android.animation.ValueAnimator;
import com.tencent.mm.view.RingProgressView;

/* loaded from: classes2.dex */
public final class or implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ qr f98516d;

    public or(qr qrVar) {
        this.f98516d = qrVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        qr qrVar = this.f98516d;
        RingProgressView ringProgressViewT = qrVar.t();
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ringProgressViewT.setProgress(((Integer) animatedValue).intValue());
        qrVar.t().invalidate();
    }
}
