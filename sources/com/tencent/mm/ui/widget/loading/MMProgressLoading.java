package com.tencent.mm.ui.widget.loading;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import s55.a;

/* loaded from: classes7.dex */
public class MMProgressLoading extends View {

    /* renamed from: d, reason: collision with root package name */
    public Paint f198770d;

    /* renamed from: e, reason: collision with root package name */
    public int f198771e;

    /* renamed from: f, reason: collision with root package name */
    public int f198772f;

    /* renamed from: g, reason: collision with root package name */
    public int f198773g;

    /* renamed from: h, reason: collision with root package name */
    public int f198774h;

    public MMProgressLoading(Context context) {
        super(context);
        a(context, null, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16) {
        this.f198770d = new Paint();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352114p, i16, 0);
            this.f198771e = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(R.color.f35393an));
            this.f198772f = typedArrayObtainStyledAttributes.getInt(0, 100);
            this.f198774h = typedArrayObtainStyledAttributes.getInt(3, 0);
            this.f198773g = typedArrayObtainStyledAttributes.getInt(2, -90);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int getProgress() {
        return this.f198774h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        int width2 = (int) ((getWidth() / 2) * 0.175d);
        int i16 = (width - (width2 / 2)) - 1;
        int color = getResources().getColor(R.color.f35383ad);
        float f16 = width2;
        this.f198770d.setStrokeWidth(f16);
        this.f198770d.setColor(color);
        this.f198770d.setAlpha(127);
        this.f198770d.setAntiAlias(true);
        this.f198770d.setStyle(Paint.Style.STROKE);
        float f17 = width;
        float f18 = i16;
        canvas.drawCircle(f17, f17, f18, this.f198770d);
        this.f198770d.setStrokeWidth(f16);
        this.f198770d.setColor(this.f198771e);
        this.f198770d.setAlpha(51);
        this.f198770d.setAntiAlias(true);
        this.f198770d.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(f17, f17, f18, this.f198770d);
        this.f198770d.setStrokeWidth(f16);
        this.f198770d.setStrokeCap(Paint.Cap.ROUND);
        this.f198770d.setColor(this.f198771e);
        float f19 = width - i16;
        float f26 = width + i16;
        canvas.drawArc(new RectF(f19, f19, f26, f26), this.f198773g, (this.f198774h * v2helper.VOIP_ENC_HEIGHT_LV1) / this.f198772f, false, this.f198770d);
    }

    public void setProgress(int i16) {
        this.f198774h = Math.max(0, i16);
        this.f198774h = Math.min(i16, this.f198772f);
        invalidate();
    }

    public MMProgressLoading(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0);
    }

    public MMProgressLoading(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context, attributeSet, i16);
    }
}
