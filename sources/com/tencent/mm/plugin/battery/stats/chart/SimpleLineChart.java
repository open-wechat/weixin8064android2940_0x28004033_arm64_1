package com.tencent.mm.plugin.battery.stats.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import f4.d;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class SimpleLineChart extends View {
    public static final DateFormat C = new SimpleDateFormat("HH:mm", Locale.US);
    public final float A;
    public int B;

    /* renamed from: d, reason: collision with root package name */
    public Paint f88415d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f88416e;

    /* renamed from: f, reason: collision with root package name */
    public Float[] f88417f;

    /* renamed from: g, reason: collision with root package name */
    public Long[] f88418g;

    /* renamed from: h, reason: collision with root package name */
    public float f88419h;

    /* renamed from: i, reason: collision with root package name */
    public float f88420i;

    /* renamed from: m, reason: collision with root package name */
    public float f88421m;

    /* renamed from: n, reason: collision with root package name */
    public final float f88422n;

    /* renamed from: o, reason: collision with root package name */
    public final float f88423o;

    /* renamed from: p, reason: collision with root package name */
    public final float f88424p;

    /* renamed from: q, reason: collision with root package name */
    public final float f88425q;

    /* renamed from: r, reason: collision with root package name */
    public float f88426r;

    /* renamed from: s, reason: collision with root package name */
    public float f88427s;

    /* renamed from: t, reason: collision with root package name */
    public final float f88428t;

    /* renamed from: u, reason: collision with root package name */
    public final float f88429u;

    /* renamed from: v, reason: collision with root package name */
    public final float f88430v;

    /* renamed from: w, reason: collision with root package name */
    public final float f88431w;

    /* renamed from: x, reason: collision with root package name */
    public Path f88432x;

    /* renamed from: y, reason: collision with root package name */
    public Path f88433y;

    /* renamed from: z, reason: collision with root package name */
    public final List f88434z;

    public SimpleLineChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(List list, List list2, float f16, int i16) {
        if (list.size() < i16 || list2.size() >= i16) {
            return;
        }
        int i17 = -1;
        float f17 = -1.0f;
        for (int i18 = 0; i18 < list.size(); i18++) {
            if (!list2.contains(Integer.valueOf(i18))) {
                float fFloatValue = ((Float) ((d) list.get(i18)).f225778a).floatValue() - f16;
                if (Math.abs(fFloatValue) > f17) {
                    i17 = i18;
                    f17 = fFloatValue;
                }
            }
        }
        list2.add(Integer.valueOf(i17));
        a(list, list2, f16, i16);
    }

    private float getMaxData() {
        float fMax = 0.0f;
        for (Float f16 : this.f88417f) {
            fMax = Math.max(fMax, f16.floatValue());
        }
        return fMax;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f88415d = new Paint(1);
        this.f88416e = new Paint(1);
        this.f88432x = new Path();
        this.f88433y = new Path();
        Rect rect = new Rect();
        long jLongValue = this.f88418g[0].longValue();
        DateFormat dateFormat = C;
        String str = jLongValue <= 0 ? "NULL" : dateFormat.format(new Date(jLongValue));
        this.f88415d.getTextBounds(str, 0, str.length(), rect);
        rect.width();
        this.f88421m = rect.height();
        float f16 = this.f88419h;
        float f17 = this.f88422n;
        this.f88426r = (f16 - (f17 * 2.0f)) / this.f88418g.length;
        float f18 = this.f88420i;
        float f19 = this.f88428t;
        float maxData = ((f18 - f19) - this.f88427s) / getMaxData();
        float f26 = (this.f88426r / 2.0f) + f17;
        ArrayList arrayList = (ArrayList) this.f88434z;
        arrayList.clear();
        for (Float f27 : this.f88417f) {
            arrayList.add(new PointF(f26, (this.f88420i - this.f88427s) - (f27.floatValue() * maxData)));
            f26 += this.f88426r;
        }
        float f28 = (this.f88426r / 2.0f) + f17;
        float f29 = this.f88420i;
        float f36 = this.f88423o;
        float f37 = f29 - f36;
        this.f88415d.setTextSize((int) ((getContext().getResources().getDisplayMetrics().scaledDensity * 13.0f) + 0.5f));
        this.f88415d.setColor(getResources().getColor(R.color.FG_2));
        this.f88415d.setTextAlign(Paint.Align.CENTER);
        Long[] lArr = this.f88418g;
        int length = lArr.length;
        int i16 = 0;
        while (i16 < length) {
            float f38 = f19;
            long jLongValue2 = lArr[i16].longValue();
            canvas.drawText(jLongValue2 <= 0 ? "NULL" : dateFormat.format(new Date(jLongValue2)), f28, f37, this.f88415d);
            f28 += this.f88426r;
            i16++;
            f19 = f38;
        }
        float f39 = f19;
        float f46 = this.f88422n;
        float f47 = this.f88419h - f46;
        float f48 = this.f88420i - this.f88421m;
        float f49 = this.f88425q;
        float f56 = (f48 - f49) - f36;
        this.f88415d.setColor(getResources().getColor(R.color.f35373ac));
        Paint paint = this.f88415d;
        float f57 = this.f88431w;
        paint.setStrokeWidth(f57);
        canvas.drawLine(f46, f56, f47, f56, this.f88415d);
        float f58 = ((this.f88420i - this.f88421m) - f49) - f36;
        float f59 = f58 + this.f88424p;
        if (this.B == 1) {
            float f66 = f17;
            int i17 = 0;
            for (int i18 = 1; i17 < this.f88418g.length + i18; i18 = 1) {
                canvas.drawLine(f66, f58, f66, f59, this.f88415d);
                f66 += this.f88426r;
                i17++;
            }
        }
        float f67 = this.f88420i;
        float f68 = f67 - f58;
        this.f88427s = f68;
        float maxData2 = ((f67 - f39) - f68) / getMaxData();
        this.f88433y.reset();
        this.f88433y.moveTo((this.f88426r / 2.0f) + f17, this.f88420i - this.f88427s);
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            this.f88433y.lineTo(((PointF) arrayList.get(i19)).x, ((PointF) arrayList.get(i19)).y);
        }
        this.f88433y.lineTo(((PointF) arrayList.get(arrayList.size() - 1)).x, this.f88420i - this.f88427s);
        this.f88433y.close();
        this.f88416e.setStyle(Paint.Style.FILL);
        float f69 = f17 + (this.f88426r / 2.0f);
        this.f88416e.setShader(new LinearGradient(f69, (this.f88420i - this.f88427s) - (getMaxData() * maxData2), f69, (this.f88420i - this.f88427s) - f39, Color.parseColor("#4DFFB59C"), Color.parseColor("#4DFFF5F1"), Shader.TileMode.CLAMP));
        canvas.drawPath(this.f88433y, this.f88416e);
        for (int i26 = 0; i26 < arrayList.size(); i26++) {
            if (this.B == 1) {
                this.f88415d.setColor(getResources().getColor(R.color.Red_170));
                canvas.drawCircle(((PointF) arrayList.get(i26)).x, ((PointF) arrayList.get(i26)).y, this.f88430v, this.f88415d);
            }
            this.f88415d.setColor(getResources().getColor(R.color.f35373ac));
            canvas.drawCircle(((PointF) arrayList.get(i26)).x, ((PointF) arrayList.get(i26)).y, this.f88429u, this.f88415d);
        }
        this.f88432x.reset();
        for (int i27 = 0; i27 < arrayList.size(); i27++) {
            if (i27 == 0) {
                this.f88432x.moveTo(((PointF) arrayList.get(i27)).x, ((PointF) arrayList.get(i27)).y);
            } else {
                this.f88432x.lineTo(((PointF) arrayList.get(i27)).x, ((PointF) arrayList.get(i27)).y);
            }
        }
        this.f88415d.setStyle(Paint.Style.STROKE);
        this.f88415d.setStrokeWidth(f57);
        this.f88415d.setColor(getResources().getColor(R.color.f35373ac));
        canvas.drawPath(this.f88432x, this.f88415d);
        new Rect();
        this.f88415d.setStyle(Paint.Style.FILL);
        this.f88415d.setColor(getResources().getColor(R.color.FG_0));
        this.f88415d.setTextAlign(Paint.Align.CENTER);
        for (int i28 = 0; i28 < this.f88417f.length; i28++) {
            float f76 = ((PointF) arrayList.get(i28)).x;
            float f77 = ((PointF) arrayList.get(i28)).y - this.A;
            float fFloatValue = this.f88417f[i28].floatValue();
            canvas.drawText(fFloatValue < 0.0f ? "" : ((int) fFloatValue) + "%", f76, f77, this.f88415d);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f88419h = i16;
        this.f88420i = i17;
    }

    public void setData(List<d> list) {
        if (list.size() > 7) {
            Iterator<d> it = list.iterator();
            float fFloatValue = 0.0f;
            while (it.hasNext()) {
                fFloatValue += ((Float) it.next().f225778a).floatValue();
            }
            float size = fFloatValue / list.size();
            HashSet hashSet = new HashSet();
            hashSet.add(0);
            hashSet.add(Integer.valueOf(list.size() - 1));
            if (list.isEmpty()) {
                throw new IllegalStateException("Input list in empty");
            }
            float fFloatValue2 = ((Float) list.get(0).f225778a).floatValue();
            float fFloatValue3 = ((Float) list.get(0).f225778a).floatValue();
            int i16 = 0;
            int i17 = 0;
            for (int i18 = 1; i18 < list.size(); i18++) {
                d dVar = list.get(i18);
                float fFloatValue4 = ((Float) dVar.f225778a).floatValue();
                Object obj = dVar.f225778a;
                if (fFloatValue4 < fFloatValue2) {
                    fFloatValue2 = ((Float) obj).floatValue();
                    i16 = i18;
                }
                Float f16 = (Float) obj;
                if (f16.floatValue() > fFloatValue3) {
                    fFloatValue3 = f16.floatValue();
                    i17 = i18;
                }
            }
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(i17);
            hashSet.add(numValueOf);
            hashSet.add(numValueOf2);
            ArrayList arrayList = new ArrayList(hashSet);
            a(list, arrayList, size, 7);
            Collections.sort(arrayList);
            ArrayList arrayList2 = new ArrayList(7);
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                arrayList2.add(list.get(((Integer) it5.next()).intValue()));
            }
            list = arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (d dVar2 : list) {
            arrayList3.add((Float) dVar2.f225778a);
            arrayList4.add((Long) dVar2.f225779b);
        }
        this.f88417f = (Float[]) arrayList3.toArray(new Float[0]);
        this.f88418g = (Long[]) arrayList4.toArray(new Long[0]);
        invalidate();
    }

    public void setMode(int i16) {
        this.B = i16;
    }

    public SimpleLineChart(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f88417f = new Float[]{Float.valueOf(70.0f), Float.valueOf(100.0f), Float.valueOf(95.0f), Float.valueOf(88.0f)};
        this.f88418g = new Long[]{0L, 0L, 0L, 0L};
        this.f88422n = 10.0f;
        this.f88423o = 10.0f;
        this.f88424p = 20.0f;
        this.f88425q = 20.0f + 20.0f;
        this.f88428t = 120.0f;
        this.f88429u = 6.0f;
        this.f88430v = 12.0f;
        this.f88431w = 1.0f;
        this.f88434z = new ArrayList();
        this.A = 20.0f;
        this.B = 1;
    }
}
