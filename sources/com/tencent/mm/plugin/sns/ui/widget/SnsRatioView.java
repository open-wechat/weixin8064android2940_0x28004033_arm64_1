package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class SnsRatioView extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f161056d;

    /* renamed from: e, reason: collision with root package name */
    public int f161057e;

    /* renamed from: f, reason: collision with root package name */
    public int f161058f;

    /* renamed from: g, reason: collision with root package name */
    public int f161059g;

    /* renamed from: h, reason: collision with root package name */
    public int f161060h;

    /* renamed from: i, reason: collision with root package name */
    public int f161061i;

    /* renamed from: m, reason: collision with root package name */
    public final Path f161062m;

    /* renamed from: n, reason: collision with root package name */
    public final Path f161063n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f161064o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f161065p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f161066q;

    public SnsRatioView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f161059g = 70;
        this.f161060h = 10;
        this.f161061i = 0;
        this.f161062m = new Path();
        this.f161063n = new Path();
        this.f161064o = new Paint();
        this.f161065p = new Paint();
        this.f161066q = new float[8];
    }

    public void a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setRatio", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
        this.f161056d = i16;
        this.f161057e = i17;
        int iMax = Math.max(0, i16);
        this.f161056d = iMax;
        this.f161056d = Math.min(100, iMax);
        int iMax2 = Math.max(0, this.f161057e);
        this.f161057e = iMax2;
        int iMin = Math.min(100, iMax2);
        this.f161057e = iMin;
        int i18 = this.f161056d;
        if (iMin + i18 != 100) {
            this.f161057e = 100 - i18;
        }
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setRatio", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
        int width = getWidth();
        int height = getHeight();
        int iTan = (int) (height / Math.tan(Math.toRadians(this.f161059g)));
        int iMax = Math.max((int) ((((((width - iTan) - this.f161060h) - (this.f161058f * 2)) * this.f161056d) * 1.0f) / 100.0f), this.f161061i);
        Path path = this.f161062m;
        path.reset();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(iTan + iMax, 0.0f);
        float f16 = height;
        path.lineTo(iMax, f16);
        path.lineTo(0.0f, f16);
        path.close();
        Path path2 = this.f161063n;
        path2.reset();
        path2.moveTo(r4 + this.f161060h, 0.0f);
        float f17 = width;
        path2.lineTo(f17, 0.0f);
        path2.lineTo(f17, f16);
        path2.lineTo(iMax + this.f161060h, f16);
        path2.close();
        Path path3 = new Path();
        path3.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f161066q, Path.Direction.CW);
        canvas.clipPath(path3);
        canvas.drawPath(path, this.f161064o);
        canvas.drawPath(path2, this.f161065p);
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            invalidate();
        }
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.widget.SnsRatioView");
    }
}
