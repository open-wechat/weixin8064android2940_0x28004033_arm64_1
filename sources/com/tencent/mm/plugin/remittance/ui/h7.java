package com.tencent.mm.plugin.remittance.ui;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public final class h7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148436d;

    public h7(com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f148436d = o3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        View view = this.f148436d.f198538g;
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.setPadding(0, 0, 0, ((Integer) animatedValue).intValue());
    }
}
