package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.a;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMMViewPagerOptimization;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.mogic.WxViewPager;
import java.lang.ref.WeakReference;
import qy1.d;
import tw4.a8;
import tw4.b8;
import tw4.c8;
import tw4.d8;
import tw4.e8;
import tw4.f0;
import tw4.p8;
import tw4.q8;
import tw4.v7;
import tw4.w7;
import tw4.x7;
import tw4.y7;
import tw4.z7;

/* loaded from: classes14.dex */
public class MMViewPager extends WxViewPager {

    /* renamed from: u1, reason: collision with root package name */
    public static final boolean f186009u1;
    public int A;
    public int B;
    public final RectF C;
    public boolean D;
    public z7 E;
    public final q3 F;
    public e8 G;
    public b8 H;
    public y7 I;

    /* renamed from: J, reason: collision with root package name */
    public d8 f186010J;
    public SubsamplingScaleImageView.ScaleChangeReportListener K;
    public boolean L;
    public ViewPager.OnPageChangeListener M;
    public final GestureDetector N;
    public float P;
    public float Q;
    public VelocityTracker R;
    public boolean S;
    public MotionEvent T;
    public float U;
    public float V;
    public boolean W;

    /* renamed from: d, reason: collision with root package name */
    public f0 f186011d;

    /* renamed from: e, reason: collision with root package name */
    public WxImageView f186012e;

    /* renamed from: f, reason: collision with root package name */
    public int f186013f;

    /* renamed from: g, reason: collision with root package name */
    public int f186014g;

    /* renamed from: h, reason: collision with root package name */
    public int f186015h;

    /* renamed from: i, reason: collision with root package name */
    public int f186016i;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f186017l1;

    /* renamed from: m, reason: collision with root package name */
    public final p8 f186018m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f186019n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f186020o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f186021p;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f186022p0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f186023p1;

    /* renamed from: q, reason: collision with root package name */
    public boolean f186024q;

    /* renamed from: q1, reason: collision with root package name */
    public a8 f186025q1;

    /* renamed from: r, reason: collision with root package name */
    public boolean f186026r;

    /* renamed from: r1, reason: collision with root package name */
    public final GestureDetector.SimpleOnGestureListener f186027r1;

    /* renamed from: s, reason: collision with root package name */
    public boolean f186028s;

    /* renamed from: s1, reason: collision with root package name */
    public final View.OnLongClickListener f186029s1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f186030t;

    /* renamed from: t1, reason: collision with root package name */
    public View.OnTouchListener f186031t1;

    /* renamed from: u, reason: collision with root package name */
    public boolean f186032u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f186033v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f186034w;

    /* renamed from: x, reason: collision with root package name */
    public float f186035x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f186036x0;

    /* renamed from: y, reason: collision with root package name */
    public float f186037y;

    /* renamed from: y0, reason: collision with root package name */
    public VelocityTracker f186038y0;

    /* renamed from: z, reason: collision with root package name */
    public final OverScroller f186039z;

    static {
        f186009u1 = d.g().c(new RepairerConfigMMViewPagerOptimization()) == 1;
    }

    public MMViewPager(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f186013f = -1;
        this.f186014g = -1;
        this.f186019n = false;
        this.f186020o = false;
        this.f186021p = false;
        this.f186024q = false;
        this.f186026r = false;
        this.f186028s = false;
        this.f186030t = false;
        this.f186032u = false;
        this.f186033v = false;
        this.f186034w = false;
        this.C = new RectF();
        this.D = false;
        this.F = new q3(Looper.getMainLooper());
        this.L = false;
        this.M = null;
        this.P = 0.0f;
        this.R = null;
        this.S = false;
        this.U = 0.0f;
        this.V = 0.0f;
        this.W = false;
        this.f186022p0 = false;
        this.f186036x0 = false;
        this.f186017l1 = true;
        this.f186023p1 = false;
        this.f186027r1 = new c8(this, null);
        this.f186029s1 = new x7(this);
        setStaticTransformationsEnabled(true);
    }

    private int getCurrentX() {
        if (getAdapter() == null) {
            return -1;
        }
        return getScrollX() - (this.f186015h * ((getAdapter().getCount() - getCurrentItem()) - 1));
    }

    private MultiTouchImageView getSelectedMultiTouchImageView() {
        return ((q8) getAdapter()).c(getCurrentItem(), true);
    }

    private WxImageView getSelectedWxImageView() {
        WxImageView wxImageViewF = ((q8) getAdapter()).f(getCurrentItem(), true);
        if (wxImageViewF != null) {
            return wxImageViewF;
        }
        return null;
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager, android.view.View
    public void computeScroll() {
        super.computeScroll();
        f0 f0Var = this.f186011d;
        if (f0Var == null) {
            return;
        }
        float scale = f0Var.getScale() * this.f186011d.getImageWidth();
        float scale2 = this.f186011d.getScale() * this.f186011d.getImageHeight();
        OverScroller overScroller = this.f186039z;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX() - this.A;
            int currY = overScroller.getCurrY() - this.B;
            this.A = overScroller.getCurrX();
            this.B = overScroller.getCurrY();
            float[] fArr = new float[9];
            this.f186011d.getImageMatrix().getValues(fArr);
            float f16 = scale + fArr[2];
            float f17 = fArr[5] + scale2;
            RectF rectF = this.C;
            if (currX < 0 && currX < rectF.right - Math.round(f16)) {
                currX = (int) (rectF.right - Math.round(f16));
            }
            if (currX > 0 && currX > rectF.left - Math.round(r5)) {
                currX = (int) (rectF.left - Math.round(r5));
            }
            if (currY < 0 && currY < rectF.bottom - Math.round(f17)) {
                currY = (int) (rectF.bottom - Math.round(f17));
            }
            if (currY > 0 && currY > rectF.top - Math.round(r2)) {
                currY = (int) (rectF.top - Math.round(r2));
            }
            if (Math.round(r5) >= rectF.left || Math.round(f16) <= rectF.right) {
                currX = 0;
            } else if (Math.round(r2) >= rectF.top || Math.round(f17) <= rectF.bottom) {
                currY = 0;
            }
            this.f186011d.c(currX, scale2 >= ((float) this.f186016i) ? currY : 0);
            if (f186009u1) {
                invalidate();
            } else {
                postInvalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            motionEvent.getAction();
            if (this.f186012e == null) {
                p();
            }
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e16) {
            m2.n("MicroMsg.MMViewPager", e16, "MMViewPager dispatchTouchEvent exception", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager
    public int firstItemPosForDetermine() {
        int iB = ((q8) getAdapter()).b();
        return iB >= 0 ? iB : super.firstItemPosForDetermine();
    }

    public int getScreenWidth() {
        return this.f186015h;
    }

    public f0 getSelectedImageView() {
        MultiTouchImageView selectedMultiTouchImageView = getSelectedMultiTouchImageView();
        return selectedMultiTouchImageView != null ? selectedMultiTouchImageView : getSelectedWxImageView();
    }

    public View getSelectedView() {
        return ((q8) getAdapter()).e(getCurrentItem());
    }

    public int getXDown() {
        return (int) this.U;
    }

    public int getYDown() {
        return (int) this.V;
    }

    @Override // android.view.View
    public boolean isFocused() {
        return super.isFocused();
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager
    public int lastItemPosForDetermine() {
        int iG = ((q8) getAdapter()).g();
        return iG >= 0 ? iG : super.lastItemPosForDetermine();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z16, int i16, Rect rect) {
        if (z16) {
            super.onFocusChanged(z16, i16, rect);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    @Override // com.tencent.mm.ui.mogic.WxViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            androidx.viewpager.widget.a r0 = r6.getAdapter()
            tw4.q8 r0 = (tw4.q8) r0
            r1 = 1
            if (r0 == 0) goto Le
            boolean r0 = r0.a()
            goto Lf
        Le:
            r0 = r1
        Lf:
            r2 = 0
            if (r0 != 0) goto L13
            return r2
        L13:
            boolean r0 = super.onInterceptTouchEvent(r7)
            r6.S = r2
            androidx.viewpager.widget.a r3 = r6.getAdapter()
            tw4.q8 r3 = (tw4.q8) r3
            r3.getClass()
            tw4.f0 r3 = r6.getSelectedImageView()
            if (r3 == 0) goto L2e
            boolean r3 = r3 instanceof com.tencent.mm.ui.base.WxImageView
            if (r3 == 0) goto L2e
            r3 = r1
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r3 != 0) goto L32
            return r0
        L32:
            if (r0 == 0) goto L35
            return r0
        L35:
            android.view.VelocityTracker r0 = r6.R
            if (r0 != 0) goto L3f
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.R = r0
        L3f:
            android.view.VelocityTracker r0 = r6.R
            r0.addMovement(r7)
            android.view.VelocityTracker r0 = r6.R
            r3 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r3)
            float r3 = r0.getXVelocity()
            int r3 = (int) r3
            float r0 = r0.getYVelocity()
            int r0 = (int) r0
            int r4 = r7.getAction()
            r4 = r4 & 255(0xff, float:3.57E-43)
            if (r4 == 0) goto La0
            if (r4 == r1) goto La9
            r5 = 2
            if (r4 == r5) goto L63
            goto La9
        L63:
            boolean r4 = r6.L
            if (r4 == 0) goto L68
            goto Laa
        L68:
            float r4 = r7.getRawX()
            float r5 = r6.Q
            float r4 = r4 - r5
            r7.getRawY()
            float r4 = java.lang.Math.abs(r4)
            r5 = 1132068864(0x437a0000, float:250.0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto La9
            int r4 = java.lang.Math.abs(r0)
            int r3 = java.lang.Math.abs(r3)
            if (r4 <= r3) goto La9
            int r0 = java.lang.Math.abs(r0)
            if (r0 <= 0) goto La9
            int r0 = r7.getAction()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "MicroMsg.MMViewPager"
            java.lang.String r3 = "ViewPager onInterceptTouchEvent action: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r0)
            goto Laa
        La0:
            float r0 = r7.getRawX()
            r6.Q = r0
            r7.getRawY()
        La9:
            r1 = r2
        Laa:
            if (r1 == 0) goto Lc2
            float r0 = r7.getRawX()
            r6.U = r0
            float r7 = r7.getRawY()
            r6.V = r7
            com.tencent.mm.ui.base.WxImageView r7 = r6.f186012e
            if (r7 == 0) goto Lc2
            float r7 = r7.getScale()
            r6.f186037y = r7
        Lc2:
            r6.S = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.base.MMViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager, android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        super.onMeasure(i16, i17);
        this.f186015h = View.MeasureSpec.getSize(i16);
        int size = View.MeasureSpec.getSize(i17);
        this.f186016i = size;
        this.C.set(0.0f, 0.0f, this.f186015h, size);
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        q8 q8Var = (q8) getAdapter();
        if (q8Var != null ? q8Var.a() : true) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        if (z16) {
            super.onWindowFocusChanged(z16);
        }
    }

    public final void p() {
        WxImageView selectedWxImageView = getSelectedWxImageView();
        this.f186012e = selectedWxImageView;
        if (selectedWxImageView != null) {
            selectedWxImageView.setGestureDetectorListener(this.f186027r1);
            this.f186012e.setOnLongClickListener(this.f186029s1);
        }
    }

    public final boolean q(MotionEvent motionEvent, MotionEvent motionEvent2) {
        return (motionEvent == null || motionEvent2 == null || motionEvent.getX() - motionEvent2.getX() >= 0.0f) ? false : true;
    }

    public final void r(long j16) {
        p8 p8Var = this.f186018m;
        p8Var.removeMessages(1);
        p8Var.f367757b = j16;
        p8Var.sendEmptyMessageDelayed(1, j16);
    }

    public final boolean s(float f16, View view, float f17) {
        if (getAdapter().getItemPosition(view) == firstItemPosForDetermine() || this.L) {
            f0 f0Var = this.f186011d;
            if (f0Var instanceof WxImageView) {
                float translationX = ((WxImageView) f0Var).getTranslationX();
                float f18 = f17 * 0.3f;
                if (f18 < 0.0f && translationX - f18 > 0.0f) {
                    this.f186026r = true;
                }
                if (!this.f186026r) {
                    return false;
                }
                ((WxImageView) this.f186011d).y(-f18, 0.0f);
                ((WxImageView) this.f186011d).setDrawFullSampleSizeBitmap(true);
                return true;
            }
            boolean z16 = this.f186026r;
            RectF rectF = this.C;
            if (z16) {
                if (f17 < 0.0f) {
                    float f19 = rectF.left;
                    if (f16 <= f19) {
                        f0Var.c(-f17, 0.0f);
                    } else {
                        if (f16 > f19 && f16 < this.f186015h * 0.3f) {
                            f0Var.c(-(f17 * 0.3f), 0.0f);
                            return true;
                        }
                        if (this.L && f16 > f19) {
                            f0Var.c(-(f17 * 0.3f), 0.0f);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (f17 < 0.0f) {
                if (f16 > 0.0f) {
                    this.f186026r = true;
                }
                float f26 = rectF.left;
                if (f16 <= f26) {
                    f0Var.c(-f17, 0.0f);
                } else {
                    if (f16 > f26 && f16 < this.f186015h * 0.3f) {
                        f0Var.c(-(f17 * 0.3f), 0.0f);
                        return true;
                    }
                    if (this.L && f16 > f26) {
                        f0Var.c(-(f17 * 0.3f), 0.0f);
                        return true;
                    }
                }
            }
        }
        if (!this.f186024q && !this.f186021p) {
            this.f186026r = false;
        }
        return false;
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager
    public void setAdapter(a aVar) {
        if (!(aVar instanceof q8)) {
            throw new IllegalArgumentException("must be MMViewPagerAdapter");
        }
        super.setAdapter(aVar);
    }

    public void setDoubleClickListener(y7 y7Var) {
        this.I = y7Var;
    }

    public void setEnableGalleryPullToExitStrictly(boolean z16) {
        this.f186023p1 = z16;
    }

    public void setEnableGalleryScale(boolean z16) {
        this.f186017l1 = z16;
    }

    public void setGalleryScaleListener(a8 a8Var) {
        this.f186025q1 = a8Var;
    }

    public void setLongClickOverListener(b8 b8Var) {
        this.H = b8Var;
    }

    @Override // com.tencent.mm.ui.mogic.WxViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.M = onPageChangeListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f186031t1 = onTouchListener;
    }

    public void setScaleChangeReportListener(SubsamplingScaleImageView.ScaleChangeReportListener scaleChangeReportListener) {
        this.K = scaleChangeReportListener;
    }

    public void setScaleFinishListener(d8 d8Var) {
        this.f186010J = d8Var;
    }

    public void setSingleClickOverListener(e8 e8Var) {
        this.G = e8Var;
    }

    public void setSingleMode(boolean z16) {
        this.L = z16;
        if (z16) {
            return;
        }
        this.f186019n = false;
    }

    public void setVideoDownNewLogic(boolean z16) {
        m2.j("MicroMsg.MMViewPager", "setVideoDownNewLogic: %b", Boolean.valueOf(z16));
        this.D = z16;
    }

    public final boolean t(float f16, View view, float f17) {
        if (getAdapter().getItemPosition(view) == lastItemPosForDetermine() || this.L) {
            f0 f0Var = this.f186011d;
            if (f0Var instanceof WxImageView) {
                float translationX = ((WxImageView) f0Var).getTranslationX();
                float f18 = f17 * 0.3f;
                if (f18 > 0.0f && translationX - f18 < 0.0f) {
                    this.f186028s = true;
                }
                if (!this.f186028s) {
                    return false;
                }
                ((WxImageView) this.f186011d).y(-f18, 0.0f);
                ((WxImageView) this.f186011d).setDrawFullSampleSizeBitmap(true);
                return true;
            }
            if (this.f186028s) {
                if (f17 > 0.0f) {
                    int i16 = this.f186015h;
                    if (f16 >= i16) {
                        f0Var.c(-f17, 0.0f);
                    } else {
                        if (f16 > i16 * 0.7f && f16 < i16) {
                            f0Var.c(-(f17 * 0.3f), 0.0f);
                            return true;
                        }
                        if (this.L && f16 < i16) {
                            f0Var.c(-(f17 * 0.3f), 0.0f);
                        }
                    }
                }
                return false;
            }
            if (f17 > 0.0f) {
                int i17 = this.f186015h;
                if (f16 < i17) {
                    this.f186028s = true;
                }
                if (f16 >= i17) {
                    f0Var.c(-f17, 0.0f);
                } else {
                    if (f16 > i17 * 0.7f && f16 < i17) {
                        f0Var.c(-(f17 * 0.3f), 0.0f);
                        return true;
                    }
                    if (this.L && f16 < i17) {
                        f0Var.c(-(f17 * 0.3f), 0.0f);
                    }
                }
            }
        }
        if (!this.f186024q && !this.f186021p) {
            this.f186028s = false;
        }
        return false;
    }

    public final boolean u(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        if (this.f186021p) {
            return true;
        }
        this.f186024q = true;
        return false;
    }

    public final boolean v(float f16, float f17, View view, float f18) {
        return t(f17, view, f18) || s(f16, view, f18);
    }

    public MMViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186013f = -1;
        this.f186014g = -1;
        this.f186019n = false;
        this.f186020o = false;
        this.f186021p = false;
        this.f186024q = false;
        this.f186026r = false;
        this.f186028s = false;
        this.f186030t = false;
        this.f186032u = false;
        this.f186033v = false;
        this.f186034w = false;
        this.C = new RectF();
        this.D = false;
        this.F = new q3(Looper.getMainLooper());
        this.L = false;
        this.M = null;
        this.P = 0.0f;
        this.R = null;
        this.S = false;
        this.U = 0.0f;
        this.V = 0.0f;
        this.W = false;
        this.f186022p0 = false;
        this.f186036x0 = false;
        this.f186017l1 = true;
        this.f186023p1 = false;
        this.f186027r1 = new c8(this, null);
        this.f186029s1 = new x7(this);
        setStaticTransformationsEnabled(true);
        this.f186018m = new p8(new WeakReference(this));
        this.N = new GestureDetector(context, new c8(this, null));
        this.f186039z = new OverScroller(context, new DecelerateInterpolator(2.0f));
        float f16 = getResources().getDisplayMetrics().density;
        super.setOnPageChangeListener(new v7(this));
        super.setOnTouchListener(new w7(this));
    }
}
