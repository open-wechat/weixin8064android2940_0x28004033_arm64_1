package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class r0 extends o0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.widget.c0 f85958d;

    /* renamed from: e */
    public final /* synthetic */ u0 f85959e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f85960f;

    /* renamed from: g */
    public final /* synthetic */ AnimatorListenerAdapter f85961g;

    public r0(com.tencent.mm.plugin.appbrand.widget.c0 c0Var, u0 u0Var, kotlin.jvm.internal.f0 f0Var, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f85958d = c0Var;
        this.f85959e = u0Var;
        this.f85960f = f0Var;
        this.f85961g = animatorListenerAdapter;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.halfscreen.o0, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Objects.toString(this.f85958d);
        this.f85959e.D = false;
        this.f85959e.E = null;
        AnimatorListenerAdapter animatorListenerAdapter = this.f85961g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationCancel(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Objects.toString(this.f85958d);
        this.f85959e.D = false;
        this.f85959e.E = null;
        if (this.f85960f.f292775d != -1) {
            Objects.toString(this.f85958d);
            this.f85959e.j(this.f85960f.f292775d, true);
        }
        if (this.f85958d == com.tencent.mm.plugin.appbrand.widget.c0.f85813g) {
            this.f85959e.f85968a.n();
        }
        AnimatorListenerAdapter animatorListenerAdapter = this.f85961g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animation);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.halfscreen.o0, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Objects.toString(this.f85958d);
        this.f85959e.D = true;
        AnimatorListenerAdapter animatorListenerAdapter = this.f85961g;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animation);
        }
    }
}
