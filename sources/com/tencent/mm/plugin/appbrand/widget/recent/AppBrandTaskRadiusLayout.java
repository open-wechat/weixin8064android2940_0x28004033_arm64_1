package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public class AppBrandTaskRadiusLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public float f86646d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f86647e;

    public AppBrandTaskRadiusLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86646d = 0.0f;
        this.f86647e = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f86646d <= 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        Path path = this.f86647e;
        path.reset();
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f16 = this.f86646d;
        path.addRoundRect(rectF, new float[]{f16, f16, f16, f16, f16, f16, f16, f16}, Path.Direction.CCW);
        path.close();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    public void setRadius(Float f16) {
        this.f86646d = f16.floatValue();
        requestLayout();
    }

    public AppBrandTaskRadiusLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f86646d = 0.0f;
        this.f86647e = new Path();
    }
}
