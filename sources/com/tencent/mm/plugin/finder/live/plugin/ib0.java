package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class ib0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pb0 f106988e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib0(ViewGroup viewGroup, pb0 pb0Var) {
        super(0);
        this.f106987d = viewGroup;
        this.f106988e = pb0Var;
    }

    @Override // di5.a
    public Object invoke() {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f106987d, "alpha", 0.0f, 1.0f);
        h0Var.f292782d = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(300L);
        ((ObjectAnimator) h0Var.f292782d).setInterpolator(new DecelerateInterpolator());
        ((ObjectAnimator) h0Var.f292782d).addListener(new hb0(h0Var, this.f106988e));
        return (ObjectAnimator) h0Var.f292782d;
    }
}
