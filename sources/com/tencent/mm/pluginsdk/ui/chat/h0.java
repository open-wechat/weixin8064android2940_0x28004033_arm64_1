package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* loaded from: classes7.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180027d;

    public h0(ChatFooter chatFooter) {
        this.f180027d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setFloatValues(1.0f, 0.0f);
        valueAnimator.setDuration(150L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.start();
        valueAnimator.addUpdateListener(new f0(this));
        valueAnimator.addListener(new g0(this));
    }
}
