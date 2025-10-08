package com.tencent.matrix.trace.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes15.dex */
public class FloatFrameView extends LinearLayout {
    public TextView A;

    /* renamed from: d */
    public TextView f34441d;

    /* renamed from: e */
    public LineChartView f34442e;

    /* renamed from: f */
    public TextView f34443f;

    /* renamed from: g */
    public TextView f34444g;

    /* renamed from: h */
    public TextView f34445h;

    /* renamed from: i */
    public TextView f34446i;

    /* renamed from: m */
    public TextView f34447m;

    /* renamed from: n */
    public TextView f34448n;

    /* renamed from: o */
    public TextView f34449o;

    /* renamed from: p */
    public TextView f34450p;

    /* renamed from: q */
    public TextView f34451q;

    /* renamed from: r */
    public TextView f34452r;

    /* renamed from: s */
    public TextView f34453s;

    /* renamed from: t */
    public TextView f34454t;

    /* renamed from: u */
    public TextView f34455u;

    /* renamed from: v */
    public TextView f34456v;

    /* renamed from: w */
    public TextView f34457w;

    /* renamed from: x */
    public TextView f34458x;

    /* renamed from: y */
    public TextView f34459y;

    /* renamed from: z */
    public TextView f34460z;

    public FloatFrameView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        LayoutInflater.from(context).inflate(R.layout.bas, this);
        this.f34441d = (TextView) findViewById(R.id.gd8);
        this.f34443f = (TextView) findViewById(R.id.dln);
        this.f34443f.setText("{other info}");
        this.f34444g = (TextView) findViewById(R.id.osg);
        this.f34445h = (TextView) findViewById(R.id.hdm);
        this.f34446i = (TextView) findViewById(R.id.ve);
        this.f34447m = (TextView) findViewById(R.id.hxa);
        this.f34448n = (TextView) findViewById(R.id.d4j);
        this.f34449o = (TextView) findViewById(R.id.nud);
        this.f34450p = (TextView) findViewById(R.id.c6c);
        this.f34451q = (TextView) findViewById(R.id.nss);
        this.f34452r = (TextView) findViewById(R.id.gte);
        this.f34453s = (TextView) findViewById(R.id.ohh);
        this.f34454t = (TextView) findViewById(R.id.ns8);
        this.f34455u = (TextView) findViewById(R.id.ns7);
        this.f34456v = (TextView) findViewById(R.id.ns6);
        this.f34457w = (TextView) findViewById(R.id.ns5);
        this.f34458x = (TextView) findViewById(R.id.i0x);
        this.f34459y = (TextView) findViewById(R.id.i0w);
        this.f34460z = (TextView) findViewById(R.id.i0t);
        this.A = (TextView) findViewById(R.id.i0s);
        this.f34442e = (LineChartView) findViewById(R.id.bfl);
    }

    public FloatFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    /* loaded from: classes12.dex */
    public static class LineChartView extends View {
        public final float A;

        /* renamed from: d */
        public final Paint f34461d;

        /* renamed from: e */
        public final TextPaint f34462e;

        /* renamed from: f */
        public final Paint f34463f;

        /* renamed from: g */
        public final Paint f34464g;

        /* renamed from: h */
        public final LinkedList f34465h;

        /* renamed from: i */
        public float f34466i;

        /* renamed from: m */
        public float f34467m;

        /* renamed from: n */
        public final Path f34468n;

        /* renamed from: o */
        public final Path f34469o;

        /* renamed from: p */
        public final float[] f34470p;

        /* renamed from: q */
        public final float[] f34471q;

        /* renamed from: r */
        public final int f34472r;

        /* renamed from: s */
        public final int f34473s;

        /* renamed from: t */
        public final int f34474t;

        /* renamed from: u */
        public final int f34475u;

        /* renamed from: v */
        public final int f34476v;

        /* renamed from: w */
        public final int f34477w;

        /* renamed from: x */
        public final float f34478x;

        /* renamed from: y */
        public float f34479y;

        /* renamed from: z */
        public float f34480z;

        public LineChartView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
            super(context, attributeSet, i16);
            this.f34468n = new Path();
            this.f34469o = new Path();
            this.f34470p = new float[2];
            this.f34471q = new float[2];
            this.f34472r = getContext().getResources().getColor(R.color.vb);
            this.f34473s = getContext().getResources().getColor(R.color.vf);
            this.f34474t = getContext().getResources().getColor(R.color.ve);
            this.f34475u = getContext().getResources().getColor(R.color.vd);
            this.f34476v = getContext().getResources().getColor(R.color.vc);
            int color = getContext().getResources().getColor(R.color.jb);
            this.f34477w = color;
            this.f34478x = a(getContext(), 8.0f);
            this.f34461d = new Paint();
            TextPaint textPaint = new TextPaint(1);
            this.f34462e = textPaint;
            float fA = a(getContext(), 8.0f);
            this.A = fA;
            textPaint.setTextSize(fA);
            textPaint.setStrokeWidth(a(getContext(), 1.0f));
            textPaint.setColor(color);
            TextPaint textPaint2 = new TextPaint(1);
            this.f34463f = textPaint2;
            textPaint2.setStrokeWidth(a(getContext(), 1.0f));
            textPaint2.setStyle(Paint.Style.STROKE);
            textPaint2.setPathEffect(new DashPathEffect(new float[]{6.0f, 6.0f}, 0.0f));
            Paint paint = new Paint(textPaint);
            this.f34464g = paint;
            paint.setStrokeWidth(a(getContext(), 1.0f));
            paint.setColor(color);
            paint.setStyle(Paint.Style.STROKE);
            paint.setPathEffect(new DashPathEffect(new float[]{6.0f, 6.0f}, 0.0f));
            this.f34465h = new LinkedList();
        }

        public static int a(Context context, float f16) {
            return (int) ((f16 * context.getResources().getDisplayMetrics().density) + 0.5f);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            Iterator it = this.f34465h.iterator();
            char c16 = 0;
            int i16 = 1;
            int i17 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                int i18 = this.f34474t;
                int i19 = this.f34473s;
                int i26 = this.f34477w;
                float f16 = this.A;
                TextPaint textPaint = this.f34462e;
                if (!zHasNext) {
                    textPaint.setColor(i26);
                    Paint paint = this.f34463f;
                    paint.setColor(i19);
                    canvas.drawPath(this.f34468n, paint);
                    float[] fArr = this.f34470p;
                    canvas.drawText("50", fArr[0] - (f16 / 2.0f), fArr[1] + f16, textPaint);
                    paint.setColor(i18);
                    canvas.drawPath(this.f34469o, paint);
                    float[] fArr2 = this.f34471q;
                    canvas.drawText(PayuSecureEncrypt.ENCRYPT_VERSION_HASH, fArr2[0] - (f16 / 2.0f), fArr2[1] + f16, textPaint);
                    return;
                }
                a aVar = (a) it.next();
                int i27 = i17 + aVar.f34482b;
                LineChartView lineChartView = aVar.f34484d;
                int color = lineChartView.f34461d.getColor();
                Paint paint2 = lineChartView.f34461d;
                int i28 = aVar.f34483c;
                if (color != i28) {
                    paint2.setColor(i28);
                }
                int i29 = i16 + 1;
                float f17 = i29 * lineChartView.f34466i;
                float[] fArr3 = aVar.f34481a;
                fArr3[1] = f17;
                fArr3[3] = f17;
                canvas.drawLine(fArr3[c16], f17, fArr3[2], f17, paint2);
                if (i16 % 25 == 0) {
                    Path path = new Path();
                    float f18 = fArr3[1];
                    path.moveTo(0.0f, f18);
                    path.lineTo(getMeasuredHeight(), f18);
                    canvas.drawPath(path, this.f34464g);
                    textPaint.setColor(i26);
                    canvas.drawText((i16 / 5) + "s", 0.0f, f18 + f16, textPaint);
                    if (i16 > 0) {
                        int i36 = i27 / i16;
                        if (i36 > 57) {
                            i18 = this.f34472r;
                        } else if (i36 > 51) {
                            i18 = i19;
                        } else if (i36 <= 36) {
                            i18 = i36 > 18 ? this.f34475u : this.f34476v;
                        }
                        textPaint.setColor(i18);
                        canvas.drawText(i36 + "FPS", 0.0f, f18 - (f16 / 2.0f), textPaint);
                    }
                }
                i16 = i29;
                i17 = i27;
                c16 = 0;
            }
        }

        @Override // android.view.View
        public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
            super.onLayout(z16, i16, i17, i18, i19);
            if (z16) {
                this.f34479y = getMeasuredWidth();
                getMeasuredHeight();
                float f16 = this.f34479y;
                float f17 = this.f34478x;
                this.f34480z = f16 - (3.0f * f17);
                float fA = a(getContext(), 1.0f);
                this.f34467m = fA;
                this.f34461d.setStrokeWidth(fA);
                float f18 = this.f34467m * 2.0f;
                this.f34466i = f18;
                float f19 = this.f34480z;
                float f26 = f19 / 60.0f;
                float f27 = (10.0f * f26) + (this.f34479y - f19);
                float[] fArr = this.f34470p;
                fArr[0] = f27;
                float f28 = (f18 * 50.0f) + f17;
                fArr[1] = f28;
                Path path = this.f34468n;
                path.moveTo(f27, f28);
                path.lineTo(fArr[0], 0.0f);
                float f29 = (f26 * 30.0f) + (this.f34479y - this.f34480z);
                float[] fArr2 = this.f34471q;
                fArr2[0] = f29;
                float f36 = (this.f34466i * 50.0f) + f17;
                fArr2[1] = f36;
                Path path2 = this.f34469o;
                path2.moveTo(f29, f36);
                path2.lineTo(fArr2[0], 0.0f);
            }
        }

        public LineChartView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }
    }
}
