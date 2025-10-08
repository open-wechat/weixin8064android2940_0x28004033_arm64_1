package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class w5 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f125240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f125241e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f125242f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f125243g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f125244h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f125245i;

    public w5(kotlin.jvm.internal.g0 g0Var, di5.a aVar, View view, di5.a aVar2, View view2, kotlin.jvm.internal.g0 g0Var2) {
        this.f125240d = g0Var;
        this.f125241e = aVar;
        this.f125242f = view;
        this.f125243g = aVar2;
        this.f125244h = view2;
        this.f125245i = g0Var2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f125243g.invoke();
        this.f125244h.setScaleX(1.0f);
        View view = this.f125244h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter$getSwitchAvatarAnimatorSet$lambda$15$$inlined$addListener$default$1", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$getSwitchAvatarAnimatorSet$lambda$15$$inlined$addListener$default$1", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        System.currentTimeMillis();
        long j16 = this.f125240d.f292780d;
        this.f125241e.invoke();
        this.f125242f.setScaleX(1.0f);
        View view = this.f125242f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderCommentFooter$getSwitchAvatarAnimatorSet$lambda$15$$inlined$addListener$default$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$getSwitchAvatarAnimatorSet$lambda$15$$inlined$addListener$default$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        System.currentTimeMillis();
        kotlin.jvm.internal.g0 g0Var = this.f125245i;
        long j16 = g0Var.f292780d;
        g0Var.f292780d = System.currentTimeMillis();
    }
}
