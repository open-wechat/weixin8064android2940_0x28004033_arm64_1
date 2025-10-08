package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;

/* loaded from: classes13.dex */
public final class mg extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pg f127107d;

    public mg(pg pgVar) {
        this.f127107d = pgVar;
    }

    @Override // k75.a
    public void a(Animator animator) {
        super.a(animator);
        pg pgVar = this.f127107d;
        pgVar.f127406u = false;
        if (pgVar.f127403r && pgVar.f127392d && !pgVar.f127407v) {
            pgVar.E3();
        }
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b(animation);
        pg pgVar = this.f127107d;
        pgVar.f127406u = false;
        if (pgVar.f127403r && pgVar.f127392d && !pgVar.f127407v) {
            pgVar.E3();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        this.f127107d.f127406u = true;
    }
}
