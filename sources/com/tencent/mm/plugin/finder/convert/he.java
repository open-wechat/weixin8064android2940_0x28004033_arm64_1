package com.tencent.mm.plugin.finder.convert;

import android.animation.Animator;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class he extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f97940d;

    public he(ImageView imageView) {
        this.f97940d = imageView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ImageView imageView = this.f97940d;
        imageView.setVisibility(8);
        imageView.setAlpha(1.0f);
        imageView.setTag(Boolean.FALSE);
    }
}
