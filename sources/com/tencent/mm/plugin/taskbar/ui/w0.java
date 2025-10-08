package com.tencent.mm.plugin.taskbar.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class w0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h3 f162831d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f162832e;

    /* renamed from: f */
    public final /* synthetic */ View f162833f;

    /* renamed from: g */
    public final /* synthetic */ d1 f162834g;

    public w0(d1 d1Var, h3 h3Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f162834g = d1Var;
        this.f162831d = h3Var;
        this.f162832e = viewPropertyAnimator;
        this.f162833f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f162832e.setListener(null);
        View view = this.f162833f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        d1 d1Var = this.f162834g;
        h3 h3Var = this.f162831d;
        d1Var.y(h3Var);
        d1Var.f162694q.remove(h3Var);
        d1Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f162834g.C(this.f162831d);
    }
}
