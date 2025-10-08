package com.tencent.rtmp.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.ScaleAnimation;

/* loaded from: classes3.dex */
public class FocusIndicatorView extends View {

    /* renamed from: a, reason: collision with root package name */
    final ScaleAnimation f201891a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f201892b;

    /* renamed from: c, reason: collision with root package name */
    private final int f201893c;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f201894d;

    public FocusIndicatorView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i16 = this.f201893c / 2;
        Rect rect = this.f201894d;
        rect.left = i16;
        rect.top = i16;
        rect.right = getWidth() - i16;
        this.f201894d.bottom = getHeight() - i16;
        canvas.drawRect(this.f201894d, this.f201892b);
    }

    public FocusIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FocusIndicatorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f201894d = new Rect();
        int i17 = (int) ((getResources().getDisplayMetrics().density * 1.0f) + 0.5f);
        this.f201893c = i17;
        Paint paint = new Paint();
        this.f201892b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(i17);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.3f, 1.0f, 1.3f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.f201891a = scaleAnimation;
        scaleAnimation.setDuration(200L);
    }
}
