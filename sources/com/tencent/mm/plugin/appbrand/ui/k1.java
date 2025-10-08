package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Paint;

/* loaded from: classes12.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCircleProgressView f84593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(AppBrandCircleProgressView appBrandCircleProgressView) {
        super(0);
        this.f84593d = appBrandCircleProgressView;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(this.f84593d.getDotWidth());
        return paint;
    }
}
