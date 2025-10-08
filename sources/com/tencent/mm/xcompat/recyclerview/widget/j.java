package com.tencent.mm.xcompat.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class j extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f201168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f201169e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f201170f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f201171g;

    public j(q qVar, y1 y1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f201171g = qVar;
        this.f201168d = y1Var;
        this.f201169e = viewPropertyAnimator;
        this.f201170f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f201169e.setListener(null);
        View view = this.f201170f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        q qVar = this.f201171g;
        y1 y1Var = this.f201168d;
        qVar.c(y1Var);
        qVar.f201241q.remove(y1Var);
        qVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f201171g.getClass();
    }
}
