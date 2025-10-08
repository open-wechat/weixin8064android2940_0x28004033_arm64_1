package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.PointF;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class uu implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f108593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ av f108594e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PointF f108595f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PointF f108596g;

    public uu(ImageView imageView, av avVar, PointF pointF, PointF pointF2) {
        this.f108593d = imageView;
        this.f108594e = avVar;
        this.f108595f = pointF;
        this.f108596g = pointF2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f108593d;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = imageView.animate();
        av avVar = this.f108594e;
        viewPropertyAnimatorAnimate.setDuration(avVar.K).setInterpolator(new gu(new PointF(0.18f, 0.3f))).setUpdateListener(new su(imageView, avVar, this.f108595f, this.f108596g)).setListener(new tu(avVar, imageView)).start();
    }
}
