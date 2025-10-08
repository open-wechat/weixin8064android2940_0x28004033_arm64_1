package com.tencent.mm.plugin.finder.convert;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class vk implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f99092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xk f99093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f99094f;

    public vk(kotlin.jvm.internal.h0 h0Var, xk xkVar, int i16) {
        this.f99092d = h0Var;
        this.f99093e = xkVar;
        this.f99094f = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = (View) this.f99092d.f292782d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLiveLikeConvert$onBindViewHolder$5$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderLiveLikeConvert$onBindViewHolder$5$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f99093e.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLikeConvert", "maskView gone " + this.f99094f, null);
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
