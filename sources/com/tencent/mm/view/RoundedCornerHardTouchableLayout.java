package com.tencent.mm.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import s65.y4;

/* loaded from: classes9.dex */
public class RoundedCornerHardTouchableLayout extends HardTouchableLayout {

    /* renamed from: s, reason: collision with root package name */
    public y4 f200132s;

    public RoundedCornerHardTouchableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context, attributeSet, 0);
    }

    public final void d(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.I, i16, 0);
        this.f200132s = new y4(this, typedArrayObtainStyledAttributes.getDimension(2, 0.0f), typedArrayObtainStyledAttributes.getDimension(3, 0.0f), typedArrayObtainStyledAttributes.getDimension(0, 0.0f), typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Path path = new Path();
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        y4 y4Var = this.f200132s;
        float f16 = y4Var.f352723a;
        float f17 = y4Var.f352724b;
        float f18 = y4Var.f352726d;
        float f19 = y4Var.f352725c;
        path.addRoundRect(rectF, new float[]{f16, f16, f17, f17, f18, f18, f19, f19}, Path.Direction.CW);
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    public void setRadius(float f16) {
        y4 y4Var = this.f200132s;
        y4Var.f352723a = f16;
        y4Var.f352724b = f16;
        y4Var.f352725c = f16;
        y4Var.f352726d = f16;
        postInvalidate();
    }

    public RoundedCornerHardTouchableLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        d(context, attributeSet, i16);
    }
}
