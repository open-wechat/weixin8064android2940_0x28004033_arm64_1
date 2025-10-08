package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes2.dex */
public final class kd extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f126895d;

    public kd(View view) {
        this.f126895d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("onAnimationEnd: check bg status, width = ");
        View view = this.f126895d;
        sb6.append(view.getWidth());
        sb6.append(", color = ");
        Drawable background = view.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        sb6.append(colorDrawable != null ? Integer.toHexString(colorDrawable.getColor()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMegaVideoBtnAnimUIC", sb6.toString(), null);
    }
}
