package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Paint;

/* loaded from: classes12.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCircleProgressView f84608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(AppBrandCircleProgressView appBrandCircleProgressView) {
        super(0);
        this.f84608d = appBrandCircleProgressView;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        AppBrandCircleProgressView appBrandCircleProgressView = this.f84608d;
        paint.setStrokeWidth(appBrandCircleProgressView.getProgressWidth());
        paint.setColor(appBrandCircleProgressView.getProgressColor());
        return paint;
    }
}
