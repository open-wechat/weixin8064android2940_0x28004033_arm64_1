package com.tencent.mm.plugin.sns.ad.widget.dragad;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigDrawDragAdRect;
import com.tencent.mm.sdk.platformtools.m2;
import pv3.h;
import pv3.i;
import pv3.j;
import pw3.l0;
import v55.c1;

/* loaded from: classes4.dex */
public class AdDragViewContainer extends FrameLayout {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f153771w = 0;

    /* renamed from: d, reason: collision with root package name */
    public Context f153772d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f153773e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f153774f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f153775g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f153776h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f153777i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f153778m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f153779n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f153780o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f153781p;

    /* renamed from: q, reason: collision with root package name */
    public int f153782q;

    /* renamed from: r, reason: collision with root package name */
    public int f153783r;

    /* renamed from: s, reason: collision with root package name */
    public j f153784s;

    /* renamed from: t, reason: collision with root package name */
    public Paint f153785t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f153786u;

    /* renamed from: v, reason: collision with root package name */
    public final int f153787v;

    public AdDragViewContainer(Context context) {
        super(context);
        this.f153773e = new Rect();
        this.f153774f = new Rect();
        this.f153775g = new Rect();
        this.f153776h = new Rect();
        this.f153777i = new Rect();
        this.f153779n = false;
        this.f153780o = false;
        this.f153781p = false;
        this.f153784s = new i(this);
        this.f153786u = false;
        this.f153787v = Color.parseColor("#33000000");
        c(context);
    }

    public static /* synthetic */ ImageView a(AdDragViewContainer adDragViewContainer) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        ImageView imageView = adDragViewContainer.f153778m;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        return imageView;
    }

    public void b(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("hideDragView", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        if (this.f153778m.getVisibility() == 0) {
            m2.j("AdDragViewContainer", "hideDragView, anim=" + z16, null);
            if (z16) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f153778m, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.addListener(new h(this));
                objectAnimatorOfFloat.start();
            } else {
                this.f153778m.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("hideDragView", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
    }

    public void c(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        this.f153772d = context;
        m2.j("AdDragViewContainer", "init, new dragView", null);
        ImageView imageView = new ImageView(this.f153772d);
        this.f153778m = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f153778m.setVisibility(8);
        addView(this.f153778m, new FrameLayout.LayoutParams(0, 0));
        SnsMethodCalculate.markStartTimeMs("initTestSwitch", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        try {
            if (l0.V() && c1.f378898a.g(new RepairerConfigDrawDragAdRect()) == 1) {
                this.f153786u = true;
            }
        } catch (Throwable th6) {
            m2.e("AdDragViewContainer", "initTestSwitch, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initTestSwitch", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("resetDragState", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        m2.j("AdDragViewContainer", "resetDragState", null);
        this.f153780o = false;
        this.f153781p = false;
        this.f153777i.set(this.f153776h);
        this.f153778m.setScaleX(1.0f);
        this.f153778m.setScaleY(1.0f);
        ImageView imageView = this.f153778m;
        Rect rect = this.f153773e;
        imageView.setX(rect.left);
        this.f153778m.setY(rect.top);
        SnsMethodCalculate.markEndTimeMs("resetDragState", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        super.dispatchDraw(canvas);
        if (this.f153786u) {
            canvas.drawColor(this.f153787v);
            if (this.f153785t == null) {
                Paint paint = new Paint();
                this.f153785t = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.f153785t.setStrokeWidth(3.0f);
            }
            Rect rect = this.f153773e;
            if (rect != null) {
                this.f153785t.setColor(-16776961);
                canvas.drawRect(rect, this.f153785t);
            }
            Rect rect2 = this.f153774f;
            if (rect2 != null) {
                this.f153785t.setColor(-16776961);
                canvas.drawRect(rect2, this.f153785t);
            }
            Rect rect3 = this.f153777i;
            if (rect3 != null) {
                this.f153785t.setColor(-256);
                canvas.drawRect(rect3, this.f153785t);
            }
            Rect rect4 = this.f153775g;
            if (rect4 != null) {
                if (this.f153781p) {
                    this.f153785t.setColor(-65536);
                } else {
                    this.f153785t.setColor(-256);
                }
                canvas.drawRect(rect4, this.f153785t);
            }
        }
        SnsMethodCalculate.markEndTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDragEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setDragEnabled", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        if (this.f153779n != z16) {
            this.f153779n = z16;
            m2.j("AdDragViewContainer", "setDragEnabled, enabled=" + z16, null);
            if (!z16 && this.f153780o && this.f153784s != null) {
                this.f153780o = false;
                this.f153781p = false;
                this.f153777i.set(this.f153776h);
                this.f153784s.d();
            }
        }
        SnsMethodCalculate.markEndTimeMs("setDragEnabled", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
    }

    public void setDragEventCallback(j jVar) {
        SnsMethodCalculate.markStartTimeMs("setDragEventCallback", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        this.f153784s = jVar;
        SnsMethodCalculate.markEndTimeMs("setDragEventCallback", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
    }

    public void setDragViewImg(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setDragViewImg", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
        m2.j("AdDragViewContainer", "setDragViewImg", null);
        this.f153778m.setImageBitmap(bitmap);
        SnsMethodCalculate.markEndTimeMs("setDragViewImg", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
    }

    public AdDragViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f153773e = new Rect();
        this.f153774f = new Rect();
        this.f153775g = new Rect();
        this.f153776h = new Rect();
        this.f153777i = new Rect();
        this.f153779n = false;
        this.f153780o = false;
        this.f153781p = false;
        this.f153784s = new i(this);
        this.f153786u = false;
        this.f153787v = Color.parseColor("#33000000");
        c(context);
    }

    public AdDragViewContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153773e = new Rect();
        this.f153774f = new Rect();
        this.f153775g = new Rect();
        this.f153776h = new Rect();
        this.f153777i = new Rect();
        this.f153779n = false;
        this.f153780o = false;
        this.f153781p = false;
        this.f153784s = new i(this);
        this.f153786u = false;
        this.f153787v = Color.parseColor("#33000000");
        c(context);
    }
}
