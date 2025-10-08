package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigAdGestureShowSamplePoints;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class SnsDrawGestureView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public final List f161036d;

    /* renamed from: e, reason: collision with root package name */
    public t2 f161037e;

    /* renamed from: f, reason: collision with root package name */
    public int f161038f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f161039g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f161040h;

    /* renamed from: i, reason: collision with root package name */
    public final uq3.j0 f161041i;

    public SnsDrawGestureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("clearGesture", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        ((ArrayList) this.f161036d).clear();
        postInvalidate();
        SnsMethodCalculate.markEndTimeMs("clearGesture", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
    }

    public final List b() {
        SnsMethodCalculate.markStartTimeMs("copyPath", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f161036d).iterator();
        while (it.hasNext()) {
            PointF pointF = (PointF) it.next();
            arrayList.add(new PointF(pointF.x, pointF.y));
        }
        SnsMethodCalculate.markEndTimeMs("copyPath", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        return arrayList;
    }

    public t2 getOnGestureListener() {
        SnsMethodCalculate.markStartTimeMs("getOnGestureListener", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        t2 t2Var = this.f161037e;
        SnsMethodCalculate.markEndTimeMs("getOnGestureListener", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        return t2Var;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        List<PointF> list;
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        super.onDraw(canvas);
        uq3.j0 j0Var = this.f161041i;
        if (j0Var != null && !bv3.b0.b(j0Var.f374950a) && v55.c1.f378898a.g(new RepairerConfigAdGestureShowSamplePoints()) == 1) {
            SnsMethodCalculate.markStartTimeMs("debugDrawSamplePoints", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
            Paint paint = new Paint();
            paint.setColor(-16711936);
            paint.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint();
            paint2.setColor(-16711936);
            paint2.setStyle(Paint.Style.STROKE);
            if (j0Var != null && (list = j0Var.f374950a) != null) {
                for (PointF pointF : list) {
                    canvas.drawCircle(pointF.x, pointF.y, 10.0f, paint);
                    canvas.drawCircle(pointF.x, pointF.y, j0Var.f374951b, paint2);
                }
            }
            SnsMethodCalculate.markEndTimeMs("debugDrawSamplePoints", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        }
        List list2 = this.f161036d;
        if (((ArrayList) list2).size() > 0) {
            Path path = new Path();
            path.moveTo(((PointF) ((ArrayList) list2).get(0)).x, ((PointF) ((ArrayList) list2).get(0)).y);
            Paint paint3 = this.f161040h;
            canvas.drawCircle(((PointF) ((ArrayList) list2).get(0)).x, ((PointF) ((ArrayList) list2).get(0)).y, is4.a.b(getContext(), 8) / 2.0f, paint3);
            for (int i16 = 1; i16 < ((ArrayList) list2).size(); i16++) {
                path.lineTo(((PointF) ((ArrayList) list2).get(i16)).x, ((PointF) ((ArrayList) list2).get(i16)).y);
            }
            canvas.drawPath(path, this.f161039g);
            canvas.drawCircle(((PointF) ((ArrayList) list2).get(((ArrayList) list2).size() - 1)).x, ((PointF) ((ArrayList) list2).get(((ArrayList) list2).size() - 1)).y, is4.a.b(getContext(), 8) / 2.0f, paint3);
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        getParent().requestDisallowInterceptTouchEvent(true);
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f161036d;
        if (actionMasked == 0) {
            t2 t2Var = this.f161037e;
            if (t2Var != null) {
                t2Var.c();
            }
            ((ArrayList) list).clear();
            ((ArrayList) list).add(new PointF(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getActionMasked() == 2) {
            ((ArrayList) list).add(new PointF(motionEvent.getX(), motionEvent.getY()));
            postInvalidate();
        } else if (motionEvent.getActionMasked() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsDrawGestureViewView", "point count %d", Integer.valueOf(((ArrayList) list).size()));
            if (((ArrayList) list).size() < 6) {
                ((ArrayList) list).clear();
                t2 t2Var2 = this.f161037e;
                if (t2Var2 != null) {
                    t2Var2.a();
                }
            } else {
                t2 t2Var3 = this.f161037e;
                if (t2Var3 != null) {
                    t2Var3.b(b());
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            t2 t2Var4 = this.f161037e;
            if (t2Var4 != null) {
                t2Var4.b(b());
            }
        }
        SnsMethodCalculate.markEndTimeMs("onTouchEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        return true;
    }

    public void setOnGestureListener(t2 t2Var) {
        SnsMethodCalculate.markStartTimeMs("setOnGestureListener", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        this.f161037e = t2Var;
        SnsMethodCalculate.markEndTimeMs("setOnGestureListener", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
    }

    public void setPaintColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setPaintColor", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        this.f161038f = i16;
        this.f161039g.setColor(i16);
        this.f161040h.setColor(this.f161038f);
        SnsMethodCalculate.markEndTimeMs("setPaintColor", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
    }

    public SnsDrawGestureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f161036d = new ArrayList();
        this.f161038f = -1;
        Paint paint = new Paint();
        this.f161039g = paint;
        Paint paint2 = new Paint();
        this.f161040h = paint2;
        this.f161041i = new uq3.j0();
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
        paint.setColor(this.f161038f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(is4.a.b(getContext(), 8));
        paint.setPathEffect(new CornerPathEffect(is4.a.b(getContext(), 4)));
        paint.setAntiAlias(true);
        paint2.setColor(this.f161038f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        if (eo.h.a(21)) {
            setLayerType(1, null);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.SnsDrawGestureView");
    }
}
