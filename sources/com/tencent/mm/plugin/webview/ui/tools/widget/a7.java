package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes6.dex */
public class a7 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ Runnable f176938d;

    public a7(b7 b7Var, Runnable runnable) {
        this.f176938d = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Runnable runnable = this.f176938d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
