package com.tencent.mm.plugin.taskbar.ui;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class s0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f162792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f162793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f162794f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f162795g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f162796h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f162797i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f162798m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f162799n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ TaskBarContainer f162800o;

    public s0(TaskBarContainer taskBarContainer, View view, float f16, float f17, float f18, float f19, float f26, float f27, int i16) {
        this.f162800o = taskBarContainer;
        this.f162792d = view;
        this.f162793e = f16;
        this.f162794f = f17;
        this.f162795g = f18;
        this.f162796h = f19;
        this.f162797i = f26;
        this.f162798m = f27;
        this.f162799n = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        View view = this.f162792d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer$6", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer$6", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        float f16 = this.f162793e;
        View view2 = this.f162792d;
        view2.setScaleX(f16);
        view2.setScaleY(this.f162794f);
        view2.setX(this.f162795g);
        view2.setY(this.f162796h);
        view2.setTranslationX(this.f162797i);
        view2.setTranslationY(this.f162798m);
        view2.getLayoutParams().width = this.f162799n;
        view2.requestLayout();
        view2.postDelayed(new r0(this), 500L);
        this.f162800o.B = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
