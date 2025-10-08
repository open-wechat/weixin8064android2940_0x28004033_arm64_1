package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class l extends TextView {

    /* renamed from: a, reason: collision with root package name */
    public int f202018a;

    /* renamed from: b, reason: collision with root package name */
    public int f202019b;

    public l(Context context) {
        super(context);
        this.f202018a = 0;
        this.f202019b = 0;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.translate(this.f202019b / 2, this.f202018a / 2);
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int iMax = Math.max(measuredWidth, measuredHeight);
        if (measuredWidth > measuredHeight) {
            this.f202018a = measuredWidth - measuredHeight;
            this.f202019b = 0;
        } else {
            this.f202018a = 0;
            this.f202019b = measuredHeight - measuredWidth;
        }
        setMeasuredDimension(iMax, iMax);
    }
}
