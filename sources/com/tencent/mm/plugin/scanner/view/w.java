package com.tencent.mm.plugin.scanner.view;

import android.animation.Animator;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;

/* loaded from: classes13.dex */
public final class w implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f150635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f150636e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f150637f;

    public w(t tVar, TextView textView, t0 t0Var) {
        this.f150635d = tVar;
        this.f150636e = textView;
        this.f150637f = t0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        t tVar = this.f150635d;
        if (tVar.f150614b == null) {
            tVar.f150613a = false;
            return;
        }
        TextView textView = this.f150636e;
        if (textView != null) {
            textView.setAlpha(this.f150637f.getAlpha());
        }
        new Handler(Looper.getMainLooper()).postDelayed(new v(tVar), 1000L);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
