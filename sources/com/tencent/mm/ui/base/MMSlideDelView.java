package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import com.tencent.mm.sdk.platformtools.q3;
import tw4.a6;
import tw4.b6;
import tw4.c6;
import tw4.d6;
import tw4.f6;
import tw4.x5;
import tw4.z5;

/* loaded from: classes7.dex */
public class MMSlideDelView extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public float f185957d;

    /* renamed from: e, reason: collision with root package name */
    public float f185958e;

    /* renamed from: f, reason: collision with root package name */
    public final Scroller f185959f;

    /* renamed from: g, reason: collision with root package name */
    public VelocityTracker f185960g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f185961h;

    /* renamed from: i, reason: collision with root package name */
    public int f185962i;

    /* renamed from: m, reason: collision with root package name */
    public f6 f185963m;

    /* renamed from: n, reason: collision with root package name */
    public b6 f185964n;

    /* renamed from: o, reason: collision with root package name */
    public c6 f185965o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f185966p;

    /* renamed from: q, reason: collision with root package name */
    public a6 f185967q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f185968r;

    /* renamed from: s, reason: collision with root package name */
    public Runnable f185969s;

    /* renamed from: t, reason: collision with root package name */
    public final int f185970t;

    /* renamed from: u, reason: collision with root package name */
    public final long f185971u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f185972v;

    /* renamed from: w, reason: collision with root package name */
    public z5 f185973w;

    /* renamed from: x, reason: collision with root package name */
    public final q3 f185974x;

    /* renamed from: y, reason: collision with root package name */
    public long f185975y;

    public MMSlideDelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185961h = false;
        this.f185966p = false;
        this.f185968r = true;
        this.f185972v = false;
        this.f185973w = null;
        this.f185974x = new q3();
        this.f185959f = new Scroller(context, new LinearInterpolator());
        this.f185970t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f185971u = ViewConfiguration.getLongPressTimeout();
    }

    public static c6 getItemStatusCallBack() {
        return new x5();
    }

    public void b() {
        setPressed(false);
        if (this.f185966p) {
            d();
            return;
        }
        VelocityTracker velocityTracker = this.f185960g;
        velocityTracker.computeCurrentVelocity(1000);
        int xVelocity = (int) velocityTracker.getXVelocity();
        Scroller scroller = this.f185959f;
        if (xVelocity < -600) {
            int scrollX = getScrollX();
            int width = getChildAt(1).getWidth() - scrollX;
            this.f185965o.d(this, true);
            this.f185966p = true;
            scroller.startScroll(scrollX, 0, width, 0, 100);
            invalidate();
        } else if (xVelocity > 600) {
            d();
        } else {
            int scrollX2 = getScrollX();
            int width2 = getChildAt(1).getWidth();
            int i16 = width2 - scrollX2;
            if (scrollX2 > width2 / 2) {
                this.f185965o.d(this, true);
                this.f185966p = true;
                scroller.startScroll(scrollX2, 0, i16, 0, 100);
            } else {
                this.f185966p = false;
                this.f185965o.d(this, false);
                scroller.startScroll(scrollX2, 0, -scrollX2, 0, 100);
            }
            invalidate();
        }
        VelocityTracker velocityTracker2 = this.f185960g;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.f185960g = null;
        }
        this.f185961h = false;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // android.view.View
    public void buildDrawingCache() {
    }

    public void c() {
        this.f185965o.d(this, false);
        this.f185966p = false;
        scrollTo(0, 0);
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.f185959f;
        if (scroller.computeScrollOffset()) {
            scrollTo(scroller.getCurrX(), scroller.getCurrY());
            postInvalidate();
        }
    }

    public void d() {
        int scrollX = getScrollX();
        this.f185965o.d(this, false);
        this.f185966p = false;
        this.f185959f.startScroll(scrollX, 0, -scrollX, 0, 100);
        invalidate();
    }

    @Override // android.view.View
    public Bitmap getDrawingCache() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        if (getChildCount() < 2) {
            return;
        }
        int childCount = getChildCount();
        int i26 = 0;
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt = getChildAt(i27);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth() + i26;
                childAt.layout(i26, 0, measuredWidth, i19 - i17);
                i26 = measuredWidth;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (getChildCount() < 2) {
            return;
        }
        int size = View.MeasureSpec.getSize(i16);
        try {
            getChildAt(0).measure(i16, i17);
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        int iMax = Math.max(0, getChildAt(0).getMeasuredHeight());
        ViewGroup.LayoutParams layoutParams = getChildAt(1).getLayoutParams();
        View childAt = getChildAt(1);
        if (childAt != null && childAt.getVisibility() != 8) {
            try {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(iMax, 1073741824));
            } catch (ArrayIndexOutOfBoundsException unused2) {
            }
            iMax = Math.max(iMax, childAt.getMeasuredHeight());
        }
        setMeasuredDimension(View.resolveSize(size, i16), View.resolveSize(iMax, i17));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MMSlideDelView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        this.f185972v = false;
        super.onWindowFocusChanged(z16);
    }

    public void setEnable(boolean z16) {
        this.f185968r = z16;
    }

    public void setGetViewPositionCallback(b6 b6Var) {
        this.f185964n = b6Var;
    }

    public void setItemStatusCallBack(c6 c6Var) {
        this.f185965o = c6Var;
    }

    public void setOnDelViewShowCallback(d6 d6Var) {
    }

    public void setPerformItemClickListener(f6 f6Var) {
        this.f185963m = f6Var;
    }

    public void setView(View view) {
        if (getChildCount() == 2) {
            removeViewAt(0);
        }
        addView(view, 0, new ViewGroup.LayoutParams(-1, -2));
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z16) {
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z16) {
        return null;
    }
}
