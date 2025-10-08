package com.tencent.mm.plugin.appbrand.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewParent;

/* loaded from: classes8.dex */
public class p4 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewParent f84686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q4 f84687e;

    public p4(q4 q4Var, ViewParent viewParent) {
        this.f84687e = q4Var;
        this.f84686d = viewParent;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f84687e.f84730e.post(new o4(this));
    }
}
