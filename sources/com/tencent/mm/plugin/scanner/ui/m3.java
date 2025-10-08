package com.tencent.mm.plugin.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class m3 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationResultUI f150254d;

    public m3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150254d = scanTranslationResultUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ImageView imageView = this.f150254d.f150032m;
        if (imageView != null) {
            imageView.setAlpha(0.0f);
        } else {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ImageView imageView = this.f150254d.f150032m;
        if (imageView != null) {
            imageView.setAlpha(0.0f);
        } else {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
    }
}
