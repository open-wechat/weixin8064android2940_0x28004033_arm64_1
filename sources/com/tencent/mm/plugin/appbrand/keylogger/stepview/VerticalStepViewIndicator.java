package com.tencent.mm.plugin.appbrand.keylogger.stepview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import u3.e;
import u3.f;
import u3.j;
import z81.b;
import z81.d;

/* loaded from: classes8.dex */
public class VerticalStepViewIndicator extends View {
    public d A;
    public Rect B;
    public int C;
    public boolean D;

    /* renamed from: d */
    public final int f79311d;

    /* renamed from: e */
    public float f79312e;

    /* renamed from: f */
    public float f79313f;

    /* renamed from: g */
    public Drawable f79314g;

    /* renamed from: h */
    public Drawable f79315h;

    /* renamed from: i */
    public Drawable f79316i;

    /* renamed from: m */
    public Drawable f79317m;

    /* renamed from: n */
    public float f79318n;

    /* renamed from: o */
    public float f79319o;

    /* renamed from: p */
    public float f79320p;

    /* renamed from: q */
    public List f79321q;

    /* renamed from: r */
    public float f79322r;

    /* renamed from: s */
    public List f79323s;

    /* renamed from: t */
    public Paint f79324t;

    /* renamed from: u */
    public Paint f79325u;

    /* renamed from: v */
    public int f79326v;

    /* renamed from: w */
    public int f79327w;

    /* renamed from: x */
    public PathEffect f79328x;

    /* renamed from: y */
    public int f79329y;

    /* renamed from: z */
    public Path f79330z;

    public VerticalStepViewIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public List<Float> getCircleCenterPointPositionList() {
        return this.f79323s;
    }

    public float getCircleRadius() {
        return this.f79313f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d dVar = this.A;
        if (dVar != null) {
            ((VerticalStepView) dVar).a();
        }
        this.f79324t.setColor(this.f79326v);
        this.f79325u.setColor(this.f79327w);
        int i16 = 0;
        while (i16 < ((ArrayList) this.f79323s).size() - 1) {
            float fFloatValue = ((Float) ((ArrayList) this.f79323s).get(i16)).floatValue();
            int i17 = i16 + 1;
            float fFloatValue2 = ((Float) ((ArrayList) this.f79323s).get(i17)).floatValue();
            if (i16 < this.f79329y) {
                if (this.D) {
                    float f16 = this.f79319o;
                    float f17 = this.f79313f;
                    canvas.drawRect(f16, (fFloatValue2 + f17) - 10.0f, this.f79320p, (fFloatValue - f17) + 10.0f, this.f79325u);
                } else {
                    float f18 = this.f79319o;
                    float f19 = this.f79313f;
                    canvas.drawRect(f18, (fFloatValue + f19) - 10.0f, this.f79320p, (fFloatValue2 - f19) + 10.0f, this.f79325u);
                }
            } else if (this.D) {
                this.f79330z.moveTo(this.f79318n, fFloatValue2 + this.f79313f);
                this.f79330z.lineTo(this.f79318n, fFloatValue - this.f79313f);
                canvas.drawPath(this.f79330z, this.f79324t);
            } else {
                this.f79330z.moveTo(this.f79318n, fFloatValue + this.f79313f);
                this.f79330z.lineTo(this.f79318n, fFloatValue2 - this.f79313f);
                canvas.drawPath(this.f79330z, this.f79324t);
            }
            i16 = i17;
        }
        for (int i18 = 0; i18 < ((ArrayList) this.f79323s).size(); i18++) {
            float fFloatValue3 = ((Float) ((ArrayList) this.f79323s).get(i18)).floatValue();
            float f26 = this.f79318n;
            float f27 = this.f79313f;
            this.B = new Rect((int) (f26 - f27), (int) (fFloatValue3 - f27), (int) (f26 + f27), (int) (fFloatValue3 + f27));
            int i19 = ((b) this.f79321q.get(i18)).f442788b;
            if (i19 == 0) {
                this.f79314g.setBounds(this.B);
                this.f79314g.draw(canvas);
            } else if (i19 == 2) {
                this.f79315h.setBounds(this.B);
                this.f79315h.draw(canvas);
            } else if (i19 == -2) {
                this.f79316i.setBounds(this.B);
                this.f79316i.draw(canvas);
            } else {
                this.f79317m.setBounds(this.B);
                this.f79317m.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.C = 0;
        int size = this.f79321q.size();
        if (size > 0) {
            this.C = (int) (getPaddingTop() + getPaddingBottom() + (this.f79313f * 2.0f * size) + ((size - 1) * this.f79322r));
        }
        int mode = View.MeasureSpec.getMode(i16);
        int iMin = this.f79311d;
        if (mode != 0) {
            iMin = Math.min(iMin, View.MeasureSpec.getSize(i16));
        }
        setMeasuredDimension(iMin, this.C);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        float width = getWidth() / 2;
        this.f79318n = width;
        float f16 = this.f79312e;
        this.f79319o = width - (f16 / 2.0f);
        this.f79320p = width + (f16 / 2.0f);
        for (int i26 = 0; i26 < this.f79321q.size(); i26++) {
            if (this.D) {
                List list = this.f79323s;
                float f17 = this.C;
                float f18 = this.f79313f;
                float f19 = i26;
                ((ArrayList) list).add(Float.valueOf(f17 - ((f18 + ((f19 * f18) * 2.0f)) + (f19 * this.f79322r))));
            } else {
                List list2 = this.f79323s;
                float f26 = this.f79313f;
                float f27 = i26;
                ((ArrayList) list2).add(Float.valueOf(f26 + (f27 * f26 * 2.0f) + (f27 * this.f79322r)));
            }
        }
        d dVar = this.A;
        if (dVar != null) {
            ((VerticalStepView) dVar).a();
        }
    }

    public void setAttentionIcon(Drawable drawable) {
        this.f79315h = drawable;
    }

    public void setComplectingPosition(int i16) {
        this.f79329y = i16;
        requestLayout();
    }

    public void setCompleteIcon(Drawable drawable) {
        this.f79314g = drawable;
    }

    public void setCompletedLineColor(int i16) {
        this.f79327w = i16;
    }

    public void setDefaultIcon(Drawable drawable) {
        this.f79316i = drawable;
    }

    public void setIndicatorLinePaddingProportion(float f16) {
        this.f79322r = f16 * this.f79311d;
    }

    public void setOnDrawListener(d dVar) {
        this.A = dVar;
    }

    public void setSteps(List<b> list) {
        if (list == null) {
            this.f79321q = new ArrayList();
        } else {
            this.f79321q = list;
            requestLayout();
        }
    }

    public void setUnCompletedLineColor(int i16) {
        this.f79326v = i16;
    }

    public VerticalStepViewIndicator(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics());
        this.f79311d = iApplyDimension;
        this.f79321q = new ArrayList();
        Context context2 = getContext();
        Object obj = j.f369215a;
        this.f79326v = f.a(context2, R.color.a9q);
        this.f79327w = -1;
        this.f79330z = new Path();
        this.f79328x = new DashPathEffect(new float[]{8.0f, 8.0f, 8.0f, 8.0f}, 1.0f);
        this.f79323s = new ArrayList();
        this.f79324t = new Paint();
        this.f79325u = new Paint();
        this.f79324t.setAntiAlias(true);
        this.f79324t.setColor(this.f79326v);
        this.f79324t.setStyle(Paint.Style.STROKE);
        this.f79324t.setStrokeWidth(2.0f);
        this.f79325u.setAntiAlias(true);
        this.f79325u.setColor(this.f79327w);
        this.f79325u.setStyle(Paint.Style.STROKE);
        this.f79325u.setStrokeWidth(2.0f);
        this.f79324t.setPathEffect(this.f79328x);
        this.f79325u.setStyle(Paint.Style.FILL);
        float f16 = iApplyDimension;
        this.f79312e = 0.05f * f16;
        this.f79313f = 0.28f * f16;
        this.f79322r = f16 * 0.85f;
        this.f79314g = e.b(getContext(), R.drawable.bru);
        this.f79315h = e.b(getContext(), R.drawable.brs);
        this.f79316i = e.b(getContext(), R.drawable.brv);
        this.f79317m = e.b(getContext(), R.drawable.brt);
        this.D = true;
    }
}
