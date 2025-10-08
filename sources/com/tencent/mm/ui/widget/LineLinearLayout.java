package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public class LineLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f197894d;

    /* renamed from: e, reason: collision with root package name */
    public final int f197895e;

    public LineLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight();
        Paint paint = this.f197894d;
        int i16 = 1;
        while (true) {
            if (this.f197895e * i16 >= measuredHeight) {
                super.onDraw(canvas);
                return;
            } else {
                canvas.drawLine(0.0f, r1 * i16, getMeasuredWidth(), r1 * i16, paint);
                i16++;
            }
        }
    }

    public LineLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setWillNotDraw(false);
        new Rect();
        Paint paint = new Paint();
        this.f197894d = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-571543826);
        paint.setStrokeWidth(Math.round(is4.a.g(getContext()) * 0.5f));
        this.f197895e = is4.a.b(context, 44);
    }
}
