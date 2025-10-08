package com.tencent.mm.ui.chatting.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class f implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ FoldableCellLayout f190341d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f190342e;

    /* renamed from: f */
    public final /* synthetic */ AnimatorSet f190343f;

    public f(FoldableCellLayout foldableCellLayout, di5.a aVar, AnimatorSet animatorSet) {
        this.f190341d = foldableCellLayout;
        this.f190342e = aVar;
        this.f190343f = animatorSet;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FoldableCellLayout foldableCellLayout = this.f190341d;
        m2.j(foldableCellLayout.f190277d, "onAnimationCancel", null);
        foldableCellLayout.f190281h = false;
        foldableCellLayout.f190282i = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FoldableCellLayout foldableCellLayout = this.f190341d;
        m2.j(foldableCellLayout.f190277d, "onAnimationEnd", null);
        foldableCellLayout.f190288r.clear();
        foldableCellLayout.f190289s.clear();
        foldableCellLayout.f190281h = false;
        foldableCellLayout.f190282i = true;
        di5.a aVar = this.f190342e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FoldableCellLayout foldableCellLayout = this.f190341d;
        m2.j(foldableCellLayout.f190277d, "onAnimationStart", null);
        for (View view : foldableCellLayout.f190289s) {
            PorterDuff.Mode tintMode = PorterDuff.Mode.DST;
            foldableCellLayout.getClass();
            kotlin.jvm.internal.o.g(view, "<this>");
            kotlin.jvm.internal.o.g(tintMode, "tintMode");
            Drawable background = view.getBackground();
            if (background != null) {
                background.setTintMode(tintMode);
            }
        }
        foldableCellLayout.f190281h = true;
        foldableCellLayout.f190282i = false;
        foldableCellLayout.postDelayed(new e(foldableCellLayout, this.f190342e), this.f190343f.getDuration() + 100);
    }
}
