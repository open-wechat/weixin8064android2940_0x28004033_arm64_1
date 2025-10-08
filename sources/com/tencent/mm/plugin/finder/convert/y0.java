package com.tencent.mm.plugin.finder.convert;

import android.animation.Animator;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class y0 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f99284d;

    public y0(ViewGroup viewGroup) {
        this.f99284d = viewGroup;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ViewGroup viewGroup = this.f99284d;
        viewGroup.setAlpha(1.0f);
        viewGroup.setTranslationY(0.0f);
    }
}
