package com.tencent.mm.plugin.mmsight.segment;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class SegmentClipWindow extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f140129d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f140130e;

    /* renamed from: f, reason: collision with root package name */
    public int f140131f;

    /* renamed from: g, reason: collision with root package name */
    public float f140132g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f140133h;

    /* renamed from: i, reason: collision with root package name */
    public int f140134i;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f140135m;

    public SegmentClipWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getBorderWidth() {
        return this.f140131f;
    }

    public int getWindowHeight() {
        return getHeight();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i16 = this.f140134i;
        int i17 = this.f140129d + i16;
        if (i16 > 0 || i17 > 0) {
            if (i16 > 0) {
                canvas.drawRect(0.0f, 0.0f, i16, getWindowHeight(), this.f140133h);
            }
            if (i17 < getWidth()) {
                canvas.drawRect(i17, 0.0f, getWidth(), getWindowHeight(), this.f140133h);
            }
            RectF rectF = this.f140135m;
            rectF.set(i16, this.f140132g, i17, getWindowHeight() - this.f140132g);
            canvas.drawRoundRect(rectF, 2.0f, 2.0f, this.f140130e);
            getWindowHeight();
        }
    }

    public SegmentClipWindow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140134i = 0;
        this.f140135m = new RectF();
        postInvalidate();
        Paint paint = new Paint();
        this.f140133h = paint;
        paint.setColor(is4.a.d(getContext(), R.color.f35333d));
        this.f140133h.setAlpha(102);
        Paint paint2 = new Paint();
        this.f140130e = paint2;
        paint2.setColor(is4.a.d(getContext(), R.color.f35342m));
        this.f140130e.setStyle(Paint.Style.STROKE);
        int iRound = Math.round(TypedValue.applyDimension(1, 2.0f, getContext().getResources().getDisplayMetrics()));
        this.f140131f = iRound;
        this.f140130e.setStrokeWidth(iRound);
        this.f140132g = this.f140131f * 0.5f;
    }
}
