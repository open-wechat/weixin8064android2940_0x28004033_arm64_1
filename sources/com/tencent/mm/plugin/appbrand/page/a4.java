package com.tencent.mm.plugin.appbrand.page;

import android.view.animation.Animation;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class a4 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ Runnable f81337a;

    /* renamed from: b */
    public final /* synthetic */ u2 f81338b;

    /* renamed from: c */
    public final /* synthetic */ g3 f81339c;

    public a4(g3 g3Var, Runnable runnable, u2 u2Var) {
        this.f81339c = g3Var;
        this.f81337a = runnable;
        this.f81338b = u2Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (this.f81337a != null) {
            z3 z3Var = new z3(this);
            if (animation.getStartTime() == Long.MIN_VALUE) {
                z3Var.run();
            } else if (!this.f81339c.f81547d) {
                this.f81339c.post(z3Var);
            }
        } else {
            u2 u2Var = this.f81338b;
            int i16 = g3.H;
            u2Var.setTag(R.id.yo, null);
        }
        this.f81338b.setIsAnimating(false);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
