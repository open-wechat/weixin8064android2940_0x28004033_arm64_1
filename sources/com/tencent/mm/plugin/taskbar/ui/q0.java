package com.tencent.mm.plugin.taskbar.ui;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public class q0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f162782d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f162783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f162784f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TaskBarContainer f162785g;

    public q0(TaskBarContainer taskBarContainer, int i16, View view) {
        this.f162785g = taskBarContainer;
        this.f162783e = i16;
        this.f162784f = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        if (num.intValue() / this.f162783e >= 0.87d && !this.f162782d) {
            this.f162782d = true;
            TaskBarContainer taskBarContainer = this.f162785g;
            taskBarContainer.f162597e.q1();
            taskBarContainer.B = false;
        }
        View view = this.f162784f;
        view.getLayoutParams().width = num.intValue();
        view.requestLayout();
    }
}
