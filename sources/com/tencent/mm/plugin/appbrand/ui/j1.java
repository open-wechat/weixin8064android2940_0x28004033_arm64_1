package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Paint;

/* loaded from: classes12.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCircleProgressView f84571d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(AppBrandCircleProgressView appBrandCircleProgressView) {
        super(0);
        this.f84571d = appBrandCircleProgressView;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint(1);
        AppBrandCircleProgressView appBrandCircleProgressView = this.f84571d;
        paint.setStrokeWidth(appBrandCircleProgressView.getCircleStrokeWidth());
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(appBrandCircleProgressView.getCircleColor());
        return paint;
    }
}
