package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f104082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f104083e;

    public f(View view, View view2) {
        this.f104082d = view;
        this.f104083e = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f104082d;
        float height = view.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, height);
        valueAnimatorOfFloat.setDuration(300L);
        View view2 = this.f104083e;
        valueAnimatorOfFloat.addUpdateListener(new c(view, view2, height));
        d dVar = new d(view, height, view2);
        valueAnimatorOfFloat.addListener(new e(dVar, dVar));
        valueAnimatorOfFloat.start();
    }
}
