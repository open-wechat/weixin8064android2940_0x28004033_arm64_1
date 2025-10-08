package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.util.AttributeSet;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.baseview.DataLayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.Map;
import ox3.a;
import ox3.b;

/* loaded from: classes4.dex */
public class RadarDataLayer extends DataLayerView {

    /* renamed from: o, reason: collision with root package name */
    public static final Point f155277o = new Point(0, 0);

    /* renamed from: d, reason: collision with root package name */
    public a f155278d;

    /* renamed from: e, reason: collision with root package name */
    public b f155279e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f155280f;

    /* renamed from: g, reason: collision with root package name */
    public final int f155281g;

    /* renamed from: h, reason: collision with root package name */
    public int f155282h;

    /* renamed from: i, reason: collision with root package name */
    public final Point f155283i;

    /* renamed from: m, reason: collision with root package name */
    public float f155284m;

    /* renamed from: n, reason: collision with root package name */
    public final Path f155285n;

    public RadarDataLayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f155279e = new b();
        this.f155280f = true;
        this.f155281g = 4;
        this.f155282h = 80;
        this.f155283i = f155277o;
        this.f155284m = 1.0f;
        this.f155285n = new Path();
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        setMinimumHeight(160);
        setMinimumWidth(160);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
    }

    private Paint getPaintLayerBorder() {
        SnsMethodCalculate.markStartTimeMs("getPaintLayerBorder", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        Paint paint = new Paint();
        b bVar = this.f155279e;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLayerBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        int i16 = bVar.f323053a;
        SnsMethodCalculate.markEndTimeMs("getLayerBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        paint.setColor(i16);
        paint.setStyle(Paint.Style.STROKE);
        b bVar2 = this.f155279e;
        bVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("getLayerBorderWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        float f16 = bVar2.f323054b;
        SnsMethodCalculate.markEndTimeMs("getLayerBorderWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        paint.setStrokeWidth(f16);
        paint.setAntiAlias(true);
        SnsMethodCalculate.markEndTimeMs("getPaintLayerBorder", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        return paint;
    }

    private Paint getPaintLayerDotPoint() {
        SnsMethodCalculate.markStartTimeMs("getPaintLayerDotPoint", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        Paint paint = new Paint();
        b bVar = this.f155279e;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLayerDotColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        int i16 = bVar.f323057e;
        SnsMethodCalculate.markEndTimeMs("getLayerDotColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        paint.setColor(i16);
        SnsMethodCalculate.markEndTimeMs("getPaintLayerDotPoint", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        return paint;
    }

    private Paint getPaintLayerFilling() {
        SnsMethodCalculate.markStartTimeMs("getPaintLayerFilling", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        Paint paint = new Paint();
        b bVar = this.f155279e;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLayerFillColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        int i16 = bVar.f323055c;
        if (i16 == -1) {
            i16 = bVar.f323053a;
        }
        SnsMethodCalculate.markEndTimeMs("getLayerFillColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        paint.setColor(i16);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        b bVar2 = this.f155279e;
        bVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("getLayerFillAlpha", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        int i17 = bVar2.f323056d;
        SnsMethodCalculate.markEndTimeMs("getLayerFillAlpha", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        paint.setAlpha(i17);
        SnsMethodCalculate.markEndTimeMs("getPaintLayerFilling", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        return paint;
    }

    private Paint getPaintLayerPoint() {
        SnsMethodCalculate.markStartTimeMs("getPaintLayerPoint", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        Paint paint = new Paint();
        b bVar = this.f155279e;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLayerBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        int i16 = bVar.f323053a;
        SnsMethodCalculate.markEndTimeMs("getLayerBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        paint.setColor(i16);
        b bVar2 = this.f155279e;
        bVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("getLayerBorderWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        float f16 = bVar2.f323054b;
        SnsMethodCalculate.markEndTimeMs("getLayerBorderWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
        paint.setStrokeWidth(f16);
        SnsMethodCalculate.markEndTimeMs("getPaintLayerPoint", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        return paint;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.baseview.DataLayerView
    public int a() {
        SnsMethodCalculate.markStartTimeMs("hGetMaximumHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        int i16 = this.f155282h * 2;
        SnsMethodCalculate.markEndTimeMs("hGetMaximumHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        return i16;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.baseview.DataLayerView
    public int b() {
        SnsMethodCalculate.markStartTimeMs("hGetMaximumWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        int i16 = this.f155282h * 2;
        SnsMethodCalculate.markEndTimeMs("hGetMaximumWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        return i16;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        String str = "onDraw";
        String str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer";
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        this.f155282h = (int) ((Math.min(height, width) / 2.0f) * 0.8d);
        Point point = this.f155283i;
        point.set((int) (width / 2.0f), (int) (height / 2.0f));
        a aVar = this.f155278d;
        if (aVar == null) {
            RuntimeException runtimeException = new RuntimeException("Error: NullPointerException at data.");
            SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
            throw runtimeException;
        }
        Iterator it = aVar.entrySet().iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            Path path = this.f155285n;
            if (!zHasNext) {
                path.close();
                canvas.drawPath(path, getPaintLayerFilling());
                canvas.drawPath(path, getPaintLayerBorder());
                path.reset();
                SnsMethodCalculate.markEndTimeMs(str, str2);
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = str;
            String str4 = str2;
            double d16 = 6.283185307179586d - (((i16 * 2) * 3.141592653589793d) / this.f155281g);
            float fFloatValue = (float) (point.x - (((((Float) entry.getValue()).floatValue() / this.f155284m) * this.f155282h) * Math.sin(d16)));
            float fFloatValue2 = (float) (point.y - (((((Float) entry.getValue()).floatValue() / this.f155284m) * this.f155282h) * Math.cos(d16)));
            if (i16 == 0) {
                path.moveTo(fFloatValue, fFloatValue2);
            } else {
                path.lineTo(fFloatValue, fFloatValue2);
            }
            if (this.f155280f) {
                b bVar = this.f155279e;
                bVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getLayerDotRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
                int i17 = bVar.f323058f;
                SnsMethodCalculate.markEndTimeMs("getLayerDotRadius", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.DataLayerStyle");
                canvas.drawCircle(fFloatValue, fFloatValue2, i17, getPaintLayerDotPoint());
            }
            i16++;
            str = str3;
            str2 = str4;
        }
    }

    public void setData(a aVar) {
        SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        this.f155278d = aVar;
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
    }

    public void setGlobalMax(float f16) {
        SnsMethodCalculate.markStartTimeMs("setGlobalMax", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        this.f155284m = f16;
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setGlobalMax", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
    }

    public void setLayerStyle(b bVar) {
        SnsMethodCalculate.markStartTimeMs("setLayerStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        this.f155279e = bVar;
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setLayerStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
    }

    public void setMaxValue(float f16) {
        SnsMethodCalculate.markStartTimeMs("setMaxValue", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        this.f155284m = f16;
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setMaxValue", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
    }

    public RadarDataLayer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f155279e = new b();
        this.f155280f = true;
        this.f155281g = 4;
        this.f155282h = 80;
        this.f155283i = f155277o;
        this.f155284m = 1.0f;
        this.f155285n = new Path();
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        setMinimumHeight(160);
        setMinimumWidth(160);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
    }

    public RadarDataLayer(Context context, float f16, a aVar) {
        super(context);
        this.f155279e = new b();
        this.f155280f = true;
        this.f155281g = 4;
        this.f155282h = 80;
        this.f155283i = f155277o;
        this.f155284m = 1.0f;
        this.f155285n = new Path();
        this.f155284m = f16;
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLayerStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.ARCDataLayer");
        SnsMethodCalculate.markEndTimeMs("getLayerStyle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.ARCDataLayer");
        this.f155279e = aVar.f323052d;
        this.f155281g = aVar.size();
        this.f155278d = aVar;
        SnsMethodCalculate.markStartTimeMs("getInterpolator", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.ARCDataLayer");
        SnsMethodCalculate.markEndTimeMs("getInterpolator", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.ARCDataLayer");
        SnsMethodCalculate.markStartTimeMs("getDuration", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.ARCDataLayer");
        SnsMethodCalculate.markEndTimeMs("getDuration", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.entity.ARCDataLayer");
        SnsMethodCalculate.markStartTimeMs("animateLayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
        SnsMethodCalculate.markEndTimeMs("animateLayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.chart.view.RadarDataLayer");
    }
}
