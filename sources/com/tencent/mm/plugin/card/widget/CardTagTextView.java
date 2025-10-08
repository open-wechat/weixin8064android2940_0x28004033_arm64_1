package com.tencent.mm.plugin.card.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.TextView;
import is4.a;

/* loaded from: classes3.dex */
public class CardTagTextView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public final RectF f90086d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f90087e;

    /* renamed from: f, reason: collision with root package name */
    public int f90088f;

    /* renamed from: g, reason: collision with root package name */
    public int f90089g;

    /* renamed from: h, reason: collision with root package name */
    public int f90090h;

    /* renamed from: i, reason: collision with root package name */
    public int f90091i;

    public CardTagTextView(Context context) {
        super(context);
        this.f90086d = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f90087e = new Paint();
        this.f90088f = 3;
        this.f90089g = 9;
        this.f90090h = 0;
        this.f90091i = 0;
        a();
    }

    public void a() {
        this.f90088f = Math.round(a.g(getContext()) * 0.5f);
        this.f90089g = a.b(getContext(), 3);
        this.f90090h = getCurrentTextColor();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        float f16 = this.f90089g;
        RectF rectF = this.f90086d;
        rectF.left = f16;
        rectF.top = this.f90088f;
        rectF.right = getWidth() - this.f90089g;
        rectF.bottom = getHeight() - this.f90088f;
        Paint paint = this.f90087e;
        paint.setAntiAlias(true);
        int i16 = this.f90091i;
        if (i16 != 0) {
            paint.setColor(i16);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRoundRect(rectF, (getHeight() / 2) - this.f90088f, (getHeight() / 2) - this.f90088f, paint);
        }
        paint.setColor(this.f90090h);
        paint.setStrokeWidth(this.f90088f);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawRoundRect(rectF, (getHeight() / 2) - this.f90088f, (getHeight() / 2) - this.f90088f, paint);
        super.onDraw(canvas);
    }

    public void setFillColor(int i16) {
        this.f90091i = i16;
    }

    @Override // android.widget.TextView
    public void setTextColor(int i16) {
        this.f90090h = i16;
        super.setTextColor(i16);
    }

    public CardTagTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90086d = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f90087e = new Paint();
        this.f90088f = 3;
        this.f90089g = 9;
        this.f90090h = 0;
        this.f90091i = 0;
        a();
    }

    public CardTagTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f90086d = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f90087e = new Paint();
        this.f90088f = 3;
        this.f90089g = 9;
        this.f90090h = 0;
        this.f90091i = 0;
        a();
    }
}
