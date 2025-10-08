package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ViewPagerControlView extends LinearLayout {
    public boolean A;

    /* renamed from: d */
    public Context f161100d;

    /* renamed from: e */
    public int f161101e;

    /* renamed from: f */
    public int f161102f;

    /* renamed from: g */
    public float f161103g;

    /* renamed from: h */
    public float f161104h;

    /* renamed from: i */
    public float f161105i;

    /* renamed from: m */
    public float f161106m;

    /* renamed from: n */
    public float f161107n;

    /* renamed from: o */
    public Paint f161108o;

    /* renamed from: p */
    public Paint f161109p;

    /* renamed from: q */
    public Paint f161110q;

    /* renamed from: r */
    public Paint f161111r;

    /* renamed from: s */
    public Paint f161112s;

    /* renamed from: t */
    public int f161113t;

    /* renamed from: u */
    public float f161114u;

    /* renamed from: v */
    public int f161115v;

    /* renamed from: w */
    public float f161116w;

    /* renamed from: x */
    public float f161117x;

    /* renamed from: y */
    public float f161118y;

    /* renamed from: z */
    public float f161119z;

    public ViewPagerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("drawGrayPoints", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        canvas.drawCircle(this.f161117x, this.f161118y, this.f161106m, this.f161110q);
        canvas.drawCircle(this.f161117x, this.f161118y, this.f161106m, this.f161109p);
        float f16 = this.f161116w + (this.f161105i * 2.0f);
        this.f161116w = f16;
        this.f161117x = f16 + this.f161106m;
        SnsMethodCalculate.markEndTimeMs("drawGrayPoints", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
    }

    public final void b(Canvas canvas, boolean z16) {
        float f16;
        float f17;
        SnsMethodCalculate.markStartTimeMs("drawRoundRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        if (z16) {
            float f18 = this.f161104h;
            float f19 = this.f161114u;
            f17 = f18 - (this.f161107n * f19);
            f16 = f19 <= 0.3f ? 1.0f - ((f19 * 10.0f) / 3.0f) : 0.0f;
        } else {
            float f26 = this.f161114u;
            float f27 = (this.f161107n * f26) + this.f161105i;
            f16 = f26 >= 0.7f ? ((f26 - 0.7f) * 10.0f) / 3.0f : 0.0f;
            f17 = f27;
        }
        int i16 = (int) (f16 * 255.0f);
        float f28 = this.f161116w + f17;
        RectF rectF = new RectF(this.f161116w, 0.0f, f28, this.f161105i);
        float f29 = this.f161106m;
        canvas.drawRoundRect(rectF, f29, f29, this.f161108o);
        if (z16) {
            this.f161112s.setAlpha(i16);
            float f36 = this.f161117x;
            float f37 = this.f161106m;
            canvas.drawLine(f36, f37, f36 + ((f17 - (2.0f * f37)) * this.f161119z), f37, this.f161112s);
        } else if (this.A) {
            this.f161111r.setAlpha(i16);
            canvas.drawCircle(this.f161117x, this.f161118y, this.f161106m, this.f161111r);
        } else {
            this.f161112s.setAlpha(i16);
            float f38 = this.f161117x;
            float f39 = this.f161106m;
            canvas.drawLine(f38, f39, f38 + ((f17 - (2.0f * f39)) * this.f161119z), f39, this.f161112s);
        }
        float f46 = this.f161106m;
        canvas.drawRoundRect(rectF, f46, f46, this.f161109p);
        float f47 = f28 + this.f161105i;
        this.f161116w = f47;
        this.f161117x = f47 + this.f161106m;
        SnsMethodCalculate.markEndTimeMs("drawRoundRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        super.onDraw(canvas);
        float f16 = this.f161103g;
        this.f161116w = f16;
        float f17 = this.f161106m;
        this.f161117x = f16 + f17;
        this.f161118y = f17;
        SnsMethodCalculate.markStartTimeMs("scrollingAnimation", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        int i16 = this.f161115v;
        if (i16 == 1 || i16 == 2) {
            SnsMethodCalculate.markStartTimeMs("drawPostRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            b(canvas, false);
            SnsMethodCalculate.markEndTimeMs("drawPostRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            SnsMethodCalculate.markStartTimeMs("drawMiddlePoints", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            for (int i17 = 2; i17 <= this.f161101e - 1; i17++) {
                a(canvas);
            }
            SnsMethodCalculate.markEndTimeMs("drawMiddlePoints", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            SnsMethodCalculate.markStartTimeMs("drawPreRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            b(canvas, true);
            SnsMethodCalculate.markEndTimeMs("drawPreRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        } else {
            SnsMethodCalculate.markStartTimeMs("drawfrontPoints", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            for (int i18 = 1; i18 < this.f161113t; i18++) {
                a(canvas);
            }
            SnsMethodCalculate.markEndTimeMs("drawfrontPoints", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            SnsMethodCalculate.markStartTimeMs("drawPreRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            b(canvas, true);
            SnsMethodCalculate.markEndTimeMs("drawPreRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            SnsMethodCalculate.markStartTimeMs("drawPostRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            b(canvas, false);
            SnsMethodCalculate.markEndTimeMs("drawPostRect", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            SnsMethodCalculate.markStartTimeMs("drawPostPoints", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
            for (int i19 = this.f161113t + 2; i19 <= this.f161101e; i19++) {
                a(canvas);
            }
            SnsMethodCalculate.markEndTimeMs("drawPostPoints", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        }
        SnsMethodCalculate.markEndTimeMs("scrollingAnimation", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
    }

    public ViewPagerControlView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.A = false;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        this.f161100d = context;
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        this.f161102f = ka.c(this.f161100d)[0];
        this.f161104h = is4.a.b(this.f161100d, 28);
        float fB = is4.a.b(this.f161100d, 7);
        this.f161105i = fB;
        this.f161106m = fB / 2.0f;
        this.f161107n = this.f161104h - fB;
        Paint paint = new Paint();
        this.f161108o = paint;
        paint.setFlags(1);
        this.f161108o.setColor(this.f161100d.getResources().getColor(R.color.a51));
        Paint paint2 = new Paint();
        this.f161109p = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f161109p.setStrokeWidth(0.5f);
        this.f161109p.setFlags(1);
        this.f161109p.setColor(this.f161100d.getResources().getColor(R.color.a50));
        Paint paint3 = new Paint();
        this.f161110q = paint3;
        paint3.setFlags(1);
        this.f161110q.setColor(this.f161100d.getResources().getColor(R.color.a51));
        Paint paint4 = new Paint();
        this.f161111r = paint4;
        paint4.setFlags(1);
        this.f161111r.setColor(-1);
        this.f161111r.setAlpha(0);
        Paint paint5 = new Paint();
        this.f161112s = paint5;
        paint5.setFlags(1);
        this.f161112s.setColor(-1);
        this.f161112s.setAlpha(0);
        this.f161112s.setStyle(Paint.Style.STROKE);
        this.f161112s.setStrokeWidth(this.f161105i);
        this.f161112s.setStrokeCap(Paint.Cap.ROUND);
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.ad.ViewPagerControlView");
        setWillNotDraw(false);
    }
}
