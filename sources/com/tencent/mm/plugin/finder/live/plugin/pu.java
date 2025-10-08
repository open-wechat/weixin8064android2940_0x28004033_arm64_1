package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.PointF;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class pu implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f107891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ av f107892e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PointF f107893f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PointF f107894g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PointF f107895h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ PointF f107896i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ PointF f107897m;

    public pu(ImageView imageView, av avVar, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        this.f107891d = imageView;
        this.f107892e = avVar;
        this.f107893f = pointF;
        this.f107894g = pointF2;
        this.f107895h = pointF3;
        this.f107896i = pointF4;
        this.f107897m = pointF5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f107891d;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = imageView.animate();
        av avVar = this.f107892e;
        viewPropertyAnimatorAnimate.setDuration(avVar.K).setInterpolator(new gu(new PointF(0.18f, 0.3f))).setUpdateListener(new nu(this.f107891d, this.f107892e, this.f107893f, this.f107894g, this.f107895h, this.f107896i, this.f107897m)).setListener(new ou(avVar, imageView)).start();
    }
}
