package com.tencent.mm.ui.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import com.tencent.mm.view.x2c.X2CImageView;

/* loaded from: classes4.dex */
public class MaskImageButton extends X2CImageView {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f196863f;

    /* renamed from: g, reason: collision with root package name */
    public Runnable f196864g;

    /* renamed from: h, reason: collision with root package name */
    public final RectF f196865h;

    /* renamed from: i, reason: collision with root package name */
    public Object f196866i;

    /* renamed from: m, reason: collision with root package name */
    public Paint f196867m;

    /* renamed from: n, reason: collision with root package name */
    public final int f196868n;

    /* renamed from: o, reason: collision with root package name */
    public int f196869o;

    /* renamed from: p, reason: collision with root package name */
    public int f196870p;

    public MaskImageButton(Context context) {
        super(context);
        this.f196865h = new RectF();
        this.f196867m = null;
        this.f196868n = 90;
        this.f196869o = 0;
        this.f196870p = 0;
        p();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isPressed()) {
            float paddingLeft = getPaddingLeft() + 0;
            float paddingTop = getPaddingTop() + 0;
            float paddingRight = this.f196869o - getPaddingRight();
            float paddingBottom = this.f196870p - getPaddingBottom();
            RectF rectF = this.f196865h;
            rectF.set(paddingLeft, paddingTop, paddingRight, paddingBottom);
            canvas.drawRoundRect(rectF, getMeasuredHeight() / 10, getMeasuredHeight() / 10, this.f196867m);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f196869o = getMeasuredWidth();
        this.f196870p = getMeasuredHeight();
    }

    public final void p() {
        Paint paint = new Paint();
        this.f196867m = paint;
        paint.setColor(Color.argb(this.f196868n, 0, 0, 0));
        this.f196863f = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f196864g = new v5(this);
        super.setOnTouchListener(new w5(this));
    }

    public MaskImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196865h = new RectF();
        this.f196867m = null;
        this.f196868n = 90;
        this.f196869o = 0;
        this.f196870p = 0;
        p();
    }
}
