package com.tencent.mm.plugin.appbrand.page;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class y3 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f82182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f82183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f82184f;

    public y3(g3 g3Var, u2 u2Var, Runnable runnable) {
        this.f82184f = g3Var;
        this.f82182d = u2Var;
        this.f82183e = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        u2 u2Var = this.f82182d;
        int i16 = g3.H;
        u2Var.setTag(R.id.f39914yo, null);
        Runnable runnable = this.f82183e;
        if (runnable != null) {
            this.f82184f.removeCallbacks(runnable);
            if (!this.f82184f.f81547d) {
                this.f82183e.run();
            }
        }
        this.f82182d.setIsAnimating(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i16 = g3.H;
        u2 u2Var = this.f82182d;
        u2Var.setTag(R.id.f39914yo, null);
        if (this.f82183e != null) {
            this.f82184f.post(new x3(this));
        }
        u2Var.setIsAnimating(false);
    }
}
