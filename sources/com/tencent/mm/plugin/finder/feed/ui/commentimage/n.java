package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f104111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f104112e;

    public n(View view, View view2) {
        this.f104111d = view;
        this.f104112e = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f104111d;
        float height = view.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(height, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        View view2 = this.f104112e;
        valueAnimatorOfFloat.addUpdateListener(new k(view, view2, height));
        l lVar = new l(view, view2, height);
        valueAnimatorOfFloat.addListener(new m(lVar, lVar, view));
        valueAnimatorOfFloat.start();
    }
}
