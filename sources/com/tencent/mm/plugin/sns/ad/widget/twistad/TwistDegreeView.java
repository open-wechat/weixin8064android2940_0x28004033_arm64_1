package com.tencent.mm.plugin.sns.ad.widget.twistad;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import is4.a;

/* loaded from: classes3.dex */
public class TwistDegreeView extends View {

    /* renamed from: d, reason: collision with root package name */
    public RectF f154148d;

    /* renamed from: e, reason: collision with root package name */
    public int f154149e;

    /* renamed from: f, reason: collision with root package name */
    public int f154150f;

    /* renamed from: g, reason: collision with root package name */
    public int f154151g;

    /* renamed from: h, reason: collision with root package name */
    public int f154152h;

    /* renamed from: i, reason: collision with root package name */
    public int f154153i;

    /* renamed from: m, reason: collision with root package name */
    public int f154154m;

    /* renamed from: n, reason: collision with root package name */
    public Paint f154155n;

    /* renamed from: o, reason: collision with root package name */
    public Paint f154156o;

    /* renamed from: p, reason: collision with root package name */
    public Paint f154157p;

    /* renamed from: q, reason: collision with root package name */
    public Paint f154158q;

    /* renamed from: r, reason: collision with root package name */
    public Paint f154159r;

    /* renamed from: s, reason: collision with root package name */
    public Paint f154160s;

    /* renamed from: t, reason: collision with root package name */
    public float f154161t;

    /* renamed from: u, reason: collision with root package name */
    public int f154162u;

    public TwistDegreeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f154161t = 0.9f;
        this.f154162u = 0;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        setLayerType(1, null);
        this.f154149e = a.b(context, 50);
        this.f154150f = a.b(context, 7);
        this.f154151g = a.b(context, 7);
        this.f154152h = a.b(context, 14);
        a.b(context, 4);
        a.b(context, 3);
        this.f154154m = a.b(context, 1);
        Paint paint = new Paint();
        this.f154155n = paint;
        paint.setColor(Color.parseColor("#99FFFFFF"));
        this.f154155n.setAntiAlias(true);
        this.f154155n.setDither(true);
        this.f154155n.setStyle(Paint.Style.STROKE);
        this.f154155n.setStrokeCap(Paint.Cap.ROUND);
        this.f154155n.setStrokeWidth(this.f154150f);
        Paint paint2 = new Paint();
        this.f154159r = paint2;
        paint2.setColor(Color.parseColor("#99FFFFFF"));
        this.f154159r.setAntiAlias(true);
        this.f154159r.setDither(true);
        Paint paint3 = new Paint();
        this.f154156o = paint3;
        paint3.setColor(Color.parseColor("#4DFFFFFF"));
        this.f154156o.setAntiAlias(true);
        this.f154156o.setDither(true);
        Paint paint4 = new Paint();
        this.f154157p = paint4;
        paint4.setColor(Color.parseColor("#FFFFFF"));
        this.f154157p.setAntiAlias(true);
        this.f154157p.setDither(true);
        this.f154157p.setStyle(Paint.Style.STROKE);
        this.f154157p.setStrokeCap(Paint.Cap.ROUND);
        this.f154157p.setStrokeWidth(this.f154151g);
        Paint paint5 = new Paint();
        this.f154160s = paint5;
        paint5.setColor(Color.parseColor("#FFFFFF"));
        this.f154160s.setAntiAlias(true);
        this.f154160s.setDither(true);
        Paint paint6 = new Paint();
        this.f154158q = paint6;
        paint6.setColor(Color.parseColor("#CCFFFFFF"));
        this.f154158q.setAntiAlias(true);
        this.f154158q.setDither(true);
        float f16 = this.f154150f / 2;
        float f17 = (this.f154149e * 2) - f16;
        this.f154148d = new RectF(f16, f16, f17, f17);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
    }

    public void a(Canvas canvas, Paint paint) {
        Point point;
        Point point2;
        Point point3;
        SnsMethodCalculate.markStartTimeMs("drawTriangle", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        SnsMethodCalculate.markStartTimeMs("getTriangle", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        double radians = Math.toRadians(45.0d);
        if (this.f154162u == 0) {
            radians = Math.toRadians(135.0d);
        }
        int iCos = (int) (this.f154149e + ((r5 - (this.f154150f / 2)) * Math.cos(radians)));
        int iSin = (int) (this.f154149e - ((r6 - (this.f154150f / 2)) * Math.sin(radians)));
        int i16 = this.f154152h / 2;
        if (this.f154162u == 0) {
            int i17 = iCos - i16;
            int i18 = iSin + i16;
            point = new Point(i17, i18);
            point2 = new Point(iCos + i16, i18);
            point3 = new Point(i17, iSin - i16);
        } else {
            int i19 = iSin + i16;
            point = new Point(iCos - i16, i19);
            int i26 = iCos + i16;
            point2 = new Point(i26, i19);
            point3 = new Point(i26, iSin - i16);
        }
        Path path = new Path();
        path.moveTo(point.x, point.y);
        path.lineTo(point2.x, point2.y);
        path.lineTo(point3.x, point3.y);
        path.close();
        SnsMethodCalculate.markEndTimeMs("getTriangle", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        canvas.drawPath(path, paint);
        SnsMethodCalculate.markEndTimeMs("drawTriangle", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        if (this.f154148d != null) {
            canvas.save();
            canvas.translate(-this.f154153i, this.f154154m);
            SnsMethodCalculate.markStartTimeMs("doDraw", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
            SnsMethodCalculate.markStartTimeMs("drawOutArc", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
            canvas.drawArc(this.f154148d, 225.0f, 90.0f, false, this.f154155n);
            SnsMethodCalculate.markEndTimeMs("drawOutArc", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
            a(canvas, this.f154159r);
            float f16 = this.f154161t;
            SnsMethodCalculate.markStartTimeMs("drawInnerArc", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
            if (this.f154162u == 0) {
                canvas.drawArc(this.f154148d, 315.0f - f16, f16, false, this.f154157p);
            } else {
                canvas.drawArc(this.f154148d, 225.0f, f16, false, this.f154157p);
            }
            SnsMethodCalculate.markEndTimeMs("drawInnerArc", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
            if (this.f154161t >= 86.4f) {
                a(canvas, this.f154160s);
            }
            SnsMethodCalculate.markEndTimeMs("doDraw", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
            canvas.restore();
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        double radians = Math.toRadians(45.0d);
        int iCos = (int) (this.f154149e * 2 * Math.cos(radians));
        int i18 = this.f154149e;
        int iSin = (int) (i18 - (i18 * Math.sin(radians)));
        int i19 = this.f154149e;
        double dCos = i19 - (i19 * Math.cos(radians));
        int i26 = this.f154150f;
        this.f154153i = (int) (dCos - (i26 / 2));
        setMeasuredDimension(iCos + i26, iSin + i26 + (this.f154154m * 2));
        invalidate();
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
    }

    public void setProgress(float f16) {
        SnsMethodCalculate.markStartTimeMs("setProgress", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        if (f16 <= 0.0f) {
            f16 = 0.0f;
        }
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        float f17 = f16 * 90.0f;
        this.f154161t = f17;
        if (f17 < 0.9f) {
            this.f154161t = 0.9f;
        }
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setProgress", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
    }

    public void setShowMode(int i16) {
        SnsMethodCalculate.markStartTimeMs("setShowMode", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
        this.f154162u = i16;
        postInvalidate();
        SnsMethodCalculate.markEndTimeMs("setShowMode", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistDegreeView");
    }
}
