package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

/* loaded from: classes3.dex */
public final class e40 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f106467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f106468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ul0 f106469f;

    public e40(v40 v40Var, View view, ul0 ul0Var) {
        this.f106467d = v40Var;
        this.f106468e = view;
        this.f106469f = ul0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        v40 v40Var = this.f106467d;
        v40Var.C1("onAnimationEnd", this.f106468e);
        ViewGroup.LayoutParams layoutParams = v40Var.f108628q.getLayoutParams();
        layoutParams.height = -2;
        v40Var.f108628q.setLayoutParams(layoutParams);
        ScrollView scrollView = v40Var.f108635x;
        if (scrollView == null) {
            kotlin.jvm.internal.o.o("promoteBubbleContainerScrollView");
            throw null;
        }
        scrollView.setScrollY(0);
        this.f106469f.U();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
