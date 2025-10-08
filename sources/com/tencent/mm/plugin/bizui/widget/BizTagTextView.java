package com.tencent.mm.plugin.bizui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import is4.a;

/* loaded from: classes3.dex */
public class BizTagTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public final RectF f88484g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f88485h;

    /* renamed from: i, reason: collision with root package name */
    public int f88486i;

    /* renamed from: m, reason: collision with root package name */
    public int f88487m;

    /* renamed from: n, reason: collision with root package name */
    public int f88488n;

    public BizTagTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f88484g = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f88485h = new Paint();
        this.f88486i = 3;
        this.f88487m = 9;
        this.f88488n = 0;
        a();
    }

    public void a() {
        this.f88486i = Math.round(a.g(getContext()) * 1.0f);
        this.f88487m = a.b(getContext(), 3);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f88484g;
        rectF.left = 0.0f;
        rectF.top = this.f88486i;
        rectF.right = getWidth();
        rectF.bottom = getHeight() - this.f88486i;
        Paint paint = this.f88485h;
        paint.setAntiAlias(true);
        int i16 = this.f88488n;
        if (i16 != 0) {
            paint.setColor(i16);
            paint.setStyle(Paint.Style.FILL);
            int i17 = this.f88487m;
            canvas.drawRoundRect(rectF, i17, i17, paint);
        }
        super.onDraw(canvas);
    }

    public void setFillColor(int i16) {
        this.f88488n = i16;
    }

    public BizTagTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f88484g = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f88485h = new Paint();
        this.f88486i = 3;
        this.f88487m = 9;
        this.f88488n = 0;
        a();
    }
}
