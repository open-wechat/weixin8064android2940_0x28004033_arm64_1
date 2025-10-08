package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class ob0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pb0 f107713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob0(ViewGroup viewGroup, pb0 pb0Var) {
        super(0);
        this.f107712d = viewGroup;
        this.f107713e = pb0Var;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f107712d, "alpha", 1.0f, 0.0f);
        h0Var.f292782d = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(300L);
        ((ObjectAnimator) h0Var.f292782d).setInterpolator(new DecelerateInterpolator());
        ((ObjectAnimator) h0Var.f292782d).addListener(new nb0(h0Var, this.f107713e));
        return (ObjectAnimator) h0Var.f292782d;
    }
}
