package com.tencent.mm.plugin.location.ui.impl;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class y0 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f136296a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w1 f136297b;

    public y0(w1 w1Var, v1 v1Var) {
        this.f136297b = w1Var;
        this.f136296a = v1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        w1 w1Var = this.f136297b;
        w1Var.Q = true;
        v1 v1Var = v1.OPENED;
        v1 v1Var2 = this.f136296a;
        if (v1Var == v1Var2) {
            w1Var.S = true;
            if (w1Var.f136244J) {
                if (w1Var.K1) {
                    w1Var.K1 = false;
                } else {
                    w1Var.C();
                }
            }
        } else {
            w1Var.S = false;
            w1.p(w1Var);
            if (w1Var.f136244J) {
                w1.o(w1Var, w1Var.f136259t.f136091f);
            }
        }
        w1Var.B(v1Var2);
        w1Var.L.clearAnimation();
        w1Var.f136263v.clearAnimation();
        w1Var.T.clearAnimation();
        if (w1Var.L1) {
            w1Var.L1 = false;
            if (w1Var.f136259t.f136095m.equals(w1Var.K) && w1Var.f136259t.f136097o) {
                w1Var.z();
            } else {
                w1Var.B1 = true;
                w1Var.w(false);
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        System.currentTimeMillis();
        w1 w1Var = this.f136297b;
        w1Var.Q = false;
        w1Var.R = true;
    }
}
