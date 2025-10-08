package com.tencent.mm.plugin.gallery.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import com.tencent.mm.ui.base.MultiTouchImageView;
import ie0.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import tt2.l;
import tt2.m;
import tt2.n;
import tt2.o;
import tw4.s;

/* loaded from: classes13.dex */
public class MultiGestureImageView extends LinearLayout {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f130244z = 0;

    /* renamed from: d, reason: collision with root package name */
    public MultiTouchImageView f130245d;

    /* renamed from: e, reason: collision with root package name */
    public int f130246e;

    /* renamed from: f, reason: collision with root package name */
    public long f130247f;

    /* renamed from: g, reason: collision with root package name */
    public long f130248g;

    /* renamed from: h, reason: collision with root package name */
    public float f130249h;

    /* renamed from: i, reason: collision with root package name */
    public float f130250i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f130251m;

    /* renamed from: n, reason: collision with root package name */
    public OverScroller f130252n;

    /* renamed from: o, reason: collision with root package name */
    public GestureDetector f130253o;

    /* renamed from: p, reason: collision with root package name */
    public int f130254p;

    /* renamed from: q, reason: collision with root package name */
    public int f130255q;

    /* renamed from: r, reason: collision with root package name */
    public final RectF f130256r;

    /* renamed from: s, reason: collision with root package name */
    public float f130257s;

    /* renamed from: t, reason: collision with root package name */
    public float f130258t;

    /* renamed from: u, reason: collision with root package name */
    public o f130259u;

    /* renamed from: v, reason: collision with root package name */
    public o f130260v;

    /* renamed from: w, reason: collision with root package name */
    public o f130261w;

    /* renamed from: x, reason: collision with root package name */
    public int f130262x;

    /* renamed from: y, reason: collision with root package name */
    public int f130263y;

    public MultiGestureImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130246e = 0;
        this.f130247f = 0L;
        this.f130248g = 0L;
        this.f130249h = 0.0f;
        this.f130250i = 0.0f;
        this.f130251m = false;
        this.f130256r = new RectF();
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.f130245d = new MultiTouchImageView(context, attributeSet);
        this.f130253o = new GestureDetector(context, new m(this, null));
        this.f130252n = new OverScroller(context, new DecelerateInterpolator(2.0f));
        this.f130245d.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(this.f130245d);
        this.f130259u = new o(this, new WeakReference(this));
        this.f130260v = new o(this, new WeakReference(this));
        this.f130261w = new o(this, new WeakReference(this));
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f130245d != null && this.f130252n.computeScrollOffset()) {
            int currX = this.f130252n.getCurrX() - this.f130254p;
            int currY = this.f130252n.getCurrY() - this.f130255q;
            this.f130254p = this.f130252n.getCurrX();
            this.f130255q = this.f130252n.getCurrY();
            float scale = this.f130245d.getScale();
            float imageWidth = this.f130245d.getImageWidth() * scale;
            float imageHeight = scale * this.f130245d.getImageHeight();
            float[] fArr = new float[9];
            this.f130245d.getImageMatrix().getValues(fArr);
            float f16 = imageWidth + fArr[2];
            float f17 = fArr[5] + imageHeight;
            RectF rectF = this.f130256r;
            if (currX < 0 && currX < rectF.right - Math.round(f16)) {
                currX = (int) (rectF.right - Math.round(f16));
            }
            if (currX > 0 && currX > rectF.left - Math.round(r5)) {
                currX = (int) (rectF.left - Math.round(r5));
            }
            if (currY < 0 && currY < rectF.bottom - Math.round(f17)) {
                currY = (int) (rectF.bottom - Math.round(f17));
            }
            if (currY > 0 && currY > rectF.top - Math.round(r4)) {
                currY = (int) (rectF.top - Math.round(r4));
            }
            if (Math.round(r5) >= rectF.left || Math.round(f16) <= rectF.right) {
                currX = 0;
            } else if (Math.round(r4) >= rectF.top || Math.round(f17) <= rectF.bottom) {
                currY = 0;
            }
            this.f130245d.c(currX, imageHeight >= ((float) this.f130263y) ? currY : 0);
            postInvalidate();
        }
    }

    public int getImageHeight() {
        return this.f130245d.getImageHeight();
    }

    public int getImageWidth() {
        return this.f130245d.getImageWidth();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f130262x = View.MeasureSpec.getSize(i16);
        int size = View.MeasureSpec.getSize(i17);
        this.f130263y = size;
        this.f130256r.set(0.0f, 0.0f, this.f130262x, size);
    }

    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v39 */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ?? r06;
        GestureDetector gestureDetector = this.f130253o;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/gallery/view/MultiGestureImageView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/gallery/view/MultiGestureImageView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (motionEvent.getAction() == 0) {
            this.f130252n.forceFinished(true);
            this.f130261w.removeMessages(2);
            o oVar = this.f130261w;
            oVar.f366986b = 0L;
            oVar.sendEmptyMessageDelayed(2, 500L);
            this.f130245d.o();
            int i16 = this.f130246e + 1;
            this.f130246e = i16;
            if (i16 == 1) {
                this.f130247f = System.currentTimeMillis();
                this.f130249h = s.b(motionEvent, 0);
                this.f130250i = s.c(motionEvent, 0);
            } else if (i16 == 2) {
                if (System.currentTimeMillis() - this.f130248g >= 350 || Math.abs(this.f130249h - s.b(motionEvent, 0)) >= 35.0f || Math.abs(this.f130250i - s.c(motionEvent, 0)) >= 35.0f) {
                    this.f130246e = 1;
                } else {
                    this.f130246e = 0;
                    if (this.f130245d.getScale() <= this.f130245d.getScaleRate()) {
                        this.f130245d.b(s.b(motionEvent, 0), s.c(motionEvent, 0));
                    } else {
                        this.f130245d.d(s.b(motionEvent, 0), s.c(motionEvent, 0));
                        this.f130245d.h();
                    }
                }
            }
        }
        if (motionEvent.getAction() == 6 || motionEvent.getAction() == 262) {
            this.f130261w.removeMessages(2);
            this.f130258t = 0.0f;
            float scale = this.f130245d.getScale();
            this.f130257s = scale;
            this.f130251m = true;
            if (scale < this.f130245d.getScaleRate()) {
                this.f130245d.d((s.b(motionEvent, 0) - s.b(motionEvent, 1)) + s.b(motionEvent, 1), (s.c(motionEvent, 0) - s.c(motionEvent, 1)) + s.c(motionEvent, 1));
            }
            if (this.f130257s > this.f130245d.getDoubleTabScale()) {
                this.f130245d.b((s.b(motionEvent, 0) - s.b(motionEvent, 1)) + s.b(motionEvent, 1), (s.c(motionEvent, 0) - s.c(motionEvent, 1)) + s.c(motionEvent, 1));
            }
        }
        if (motionEvent.getAction() == 1) {
            this.f130261w.removeMessages(2);
            this.f130258t = 0.0f;
            this.f130257s = this.f130245d.getScale();
            if (this.f130246e == 1) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f130248g = jCurrentTimeMillis;
                if (jCurrentTimeMillis - this.f130247f >= 350) {
                    this.f130246e = 0;
                } else if (Math.abs(this.f130249h - s.b(motionEvent, 0)) < 10.0f && Math.abs(this.f130250i - s.c(motionEvent, 0)) < 10.0f) {
                    o oVar2 = this.f130260v;
                    oVar2.getClass();
                    oVar2.f366986b = 0L;
                    oVar2.sendEmptyMessageDelayed(0, 350L);
                }
            }
        }
        if (motionEvent.getAction() == 5 || motionEvent.getAction() == 261) {
            this.f130258t = 0.0f;
            this.f130257s = this.f130245d.getScale();
            r06 = 1;
            this.f130251m = true;
        } else {
            r06 = 1;
        }
        if (motionEvent.getAction() != 2) {
            return r06;
        }
        if (motionEvent.getPointerCount() == 2) {
            this.f130261w.removeMessages(2);
            this.f130251m = r06;
            this.f130246e = 0;
            float fB = s.b(motionEvent, 0) - s.b(motionEvent, r06);
            float fC = s.c(motionEvent, 0) - s.c(motionEvent, r06);
            float fSqrt = (float) Math.sqrt((fB * fB) + (fC * fC));
            float f16 = this.f130258t;
            if (f16 == 0.0f) {
                this.f130258t = fSqrt;
            } else {
                float f17 = fSqrt / f16;
                if (this.f130251m) {
                    this.f130245d.a(this.f130257s * f17, fB + s.b(motionEvent, 1), fC + s.c(motionEvent, 1));
                    this.f130245d.h();
                }
            }
        } else if (Math.abs(this.f130249h - s.b(motionEvent, 0)) > 10.0f || Math.abs(this.f130250i - s.c(motionEvent, 0)) > 10.0f) {
            this.f130261w.removeMessages(2);
            this.f130246e = 0;
            computeScroll();
        }
        return true;
    }

    public void setEnableHorLongBmpMode(boolean z16) {
        this.f130245d.setEnableHorLongBmpMode(z16);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f130245d.setImageBitmap(bitmap);
        this.f130245d.i();
    }

    public void setImageHeight(int i16) {
        this.f130245d.setImageHeight(i16);
    }

    public void setImageWidth(int i16) {
        this.f130245d.setImageWidth(i16);
    }

    public void setLongClickOverListener(l lVar) {
    }

    public void setSingleClickOverListener(n nVar) {
    }

    public MultiGestureImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f130246e = 0;
        this.f130247f = 0L;
        this.f130248g = 0L;
        this.f130249h = 0.0f;
        this.f130250i = 0.0f;
        this.f130251m = false;
        this.f130256r = new RectF();
        a(context, attributeSet);
    }
}
