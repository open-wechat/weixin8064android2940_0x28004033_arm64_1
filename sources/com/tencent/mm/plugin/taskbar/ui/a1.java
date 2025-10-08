package com.tencent.mm.plugin.taskbar.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class a1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f162654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f162655e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f162656f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d1 f162657g;

    public a1(d1 d1Var, b1 b1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f162657g = d1Var;
        this.f162654d = b1Var;
        this.f162655e = viewPropertyAnimator;
        this.f162656f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f162655e.setListener(null);
        View view = this.f162656f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f162656f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        b1 b1Var = this.f162654d;
        h3 h3Var = b1Var.f162661b;
        d1 d1Var = this.f162657g;
        d1Var.h(h3Var);
        d1Var.f162695r.remove(b1Var.f162661b);
        d1Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h3 h3Var = this.f162654d.f162661b;
        this.f162657g.getClass();
    }
}
