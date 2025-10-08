package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class SnsTextProgressBar extends ProgressBar {

    /* renamed from: d, reason: collision with root package name */
    public String f161067d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f161068e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f161069f;

    /* renamed from: g, reason: collision with root package name */
    public int f161070g;

    /* renamed from: h, reason: collision with root package name */
    public String f161071h;

    public SnsTextProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f161069f = context;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, pq3.v2.f330092c, 0, 0);
        try {
            setTextSize(typedArrayObtainStyledAttributes.getInteger(0, 18));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void setText(int i16) {
        SnsMethodCalculate.markStartTimeMs("setText", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
        this.f161067d = String.valueOf(i16) + "%";
        SnsMethodCalculate.markEndTimeMs("setText", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
        super.onDraw(canvas);
        Paint paint = new Paint();
        this.f161068e = paint;
        paint.setAntiAlias(true);
        String str = this.f161071h;
        this.f161068e.setColor((str == null || str.length() <= 0) ? this.f161069f.getResources().getColor(R.color.f36368ab2) : Color.parseColor(this.f161071h));
        this.f161068e.setTextSize(this.f161070g);
        Rect rect = new Rect();
        Paint paint2 = this.f161068e;
        String str2 = this.f161067d;
        paint2.getTextBounds(str2, 0, str2.length(), rect);
        canvas.drawText(this.f161067d, (getWidth() / 2) - rect.centerX(), (getHeight() / 2) - rect.centerY(), this.f161068e);
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
    }

    public void setPaintColor(String str) {
        SnsMethodCalculate.markStartTimeMs("setPaintColor", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
        this.f161071h = str;
        SnsMethodCalculate.markEndTimeMs("setPaintColor", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i16) {
        SnsMethodCalculate.markStartTimeMs("setProgress", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
        setText(i16);
        super.setProgress(i16);
        SnsMethodCalculate.markEndTimeMs("setProgress", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
    }

    public void setTextSize(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
        this.f161070g = is4.a.b(this.f161069f, i16);
        SnsMethodCalculate.markEndTimeMs("setTextSize", "com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar");
    }
}
