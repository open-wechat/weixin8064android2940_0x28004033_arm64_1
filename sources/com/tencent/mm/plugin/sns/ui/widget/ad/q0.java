package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class q0 extends AnimatorListenerAdapter {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f161180f = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f161181d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f161182e;

    public q0(v0 v0Var) {
        this.f161182e = v0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18");
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f161181d = true;
        m2.j(this.f161182e.j(), "onAnimationCancel() called with: animation = [" + animation + ']', null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18");
        kotlin.jvm.internal.o.g(animation, "animation");
        v0 v0Var = this.f161182e;
        m2.j(v0Var.j(), "onAnimationEnd() called and try repeat", null);
        kotlinx.coroutines.x0 x0VarH = v0Var.h();
        if (x0VarH != null) {
            kotlinx.coroutines.l.d(x0VarH, null, null, new p0(this, v0Var, null), 3, null);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18");
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f161181d = false;
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$18");
    }
}
