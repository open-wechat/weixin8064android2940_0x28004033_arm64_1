package com.tencent.mm.ui.widget.dialog;

import android.animation.ObjectAnimator;

/* loaded from: classes3.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f198393d;

    public e1(h1 h1Var, g1 g1Var) {
        this.f198393d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f198393d.f198432r, "alpha", 0.2f, 0.0f);
        objectAnimatorOfFloat.addListener(new d1(this));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }
}
