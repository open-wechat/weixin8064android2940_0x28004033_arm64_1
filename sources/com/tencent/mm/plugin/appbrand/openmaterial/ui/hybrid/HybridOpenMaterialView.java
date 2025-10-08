package com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import c65.a;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.LinkedList;
import ra1.g;
import rd5.t0;
import xa1.e;
import xa1.h;
import xa1.i;
import xa1.j;
import xa1.k;
import xa1.l;
import xa1.m;
import xa1.q;
import xa1.r;
import xa1.s;
import xa1.t;
import zc1.z;

/* loaded from: classes6.dex */
public class HybridOpenMaterialView extends RelativeLayout implements a {
    public static final int F = lk.e(a3.f181960a, R.dimen.dn);
    public static final int G = lk.e(a3.f181960a, R.dimen.cz);
    public float A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;

    /* renamed from: d */
    public final LinearLayout f81231d;

    /* renamed from: e */
    public final LinearLayout f81232e;

    /* renamed from: f */
    public final FrameLayout f81233f;

    /* renamed from: g */
    public MMWebView f81234g;

    /* renamed from: h */
    public final VelocityTracker f81235h;

    /* renamed from: i */
    public final boolean f81236i;

    /* renamed from: m */
    public t f81237m;

    /* renamed from: n */
    public boolean f81238n;

    /* renamed from: o */
    public int f81239o;

    /* renamed from: p */
    public int f81240p;

    /* renamed from: q */
    public int f81241q;

    /* renamed from: r */
    public float f81242r;

    /* renamed from: s */
    public float f81243s;

    /* renamed from: t */
    public float f81244t;

    /* renamed from: u */
    public float f81245u;

    /* renamed from: v */
    public float f81246v;

    /* renamed from: w */
    public final LinkedList f81247w;

    /* renamed from: x */
    public int f81248x;

    /* renamed from: y */
    public float f81249y;

    /* renamed from: z */
    public boolean f81250z;

    public HybridOpenMaterialView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(HybridOpenMaterialView hybridOpenMaterialView) {
        Context context = hybridOpenMaterialView.getContext();
        Point pointB = nk.b(context);
        Size size = new Size(pointB.x, pointB.y);
        int iC = nk.c(context);
        m2.j("MicroMsg.AppBrand.HybridOpenMaterialView", "ScreenInfo#<init>, navigationBarHeight: " + iC, null);
        int height = size.getHeight();
        Rect rect = new Rect();
        hybridOpenMaterialView.getWindowVisibleDisplayFrame(rect);
        rect.toString();
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (!hybridOpenMaterialView.f81236i ? iWidth > iHeight : iWidth <= iHeight) {
            iWidth = iHeight;
            iHeight = iWidth;
        }
        Size size2 = new Size(iWidth, iHeight);
        m2.j("MicroMsg.AppBrand.HybridOpenMaterialView", "calculateWindowSizeWorkaround, windowSize: " + size2, null);
        int iMin = Math.min(size2.getHeight(), height);
        hybridOpenMaterialView.f81240p = Math.max(0, hybridOpenMaterialView.getFullScreenTopRemainPx() - (height - (iC + iMin)));
        float f16 = iMin;
        hybridOpenMaterialView.A = f16;
        LinearLayout linearLayout = hybridOpenMaterialView.f81231d;
        linearLayout.setTranslationY(f16);
        hybridOpenMaterialView.c();
        hybridOpenMaterialView.f81239o = linearLayout.getMeasuredHeight();
        int measuredHeight = hybridOpenMaterialView.f81232e.getMeasuredHeight();
        MMWebView mMWebView = hybridOpenMaterialView.f81234g;
        if (mMWebView != null) {
            int i16 = hybridOpenMaterialView.f81239o - measuredHeight;
            if (mMWebView.getMeasuredHeight() != i16) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hybridOpenMaterialView.f81234g.getLayoutParams();
                layoutParams.height = i16;
                hybridOpenMaterialView.f81234g.setLayoutParams(layoutParams);
            }
            int i17 = iMin - (height / 2);
            hybridOpenMaterialView.f81241q = i17;
            hybridOpenMaterialView.f81241q = Math.max(0, i17);
        }
    }

    private int getFullScreenTopRemainPx() {
        return this.f81236i ? G : F;
    }

    public final void b(float f16, float f17, long j16, boolean z16) {
        if (f17 == f16) {
            this.C = z16;
            this.A = f17;
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new h(this));
        valueAnimatorOfFloat.addListener(new i(this, z16));
        valueAnimatorOfFloat.start();
    }

    public final void c() {
        OpenMaterialJsBridge openMaterialJsBridge;
        if (this.f81234g == null) {
            m2.s("MicroMsg.AppBrand.HybridOpenMaterialView", "dispatchContentVisibleHeightChange, contentArea is null", null);
            return;
        }
        int iMax = Math.max(0, (int) (r0.getHeight() - this.f81231d.getTranslationY()));
        t tVar = this.f81237m;
        if (tVar != null) {
            e eVar = (e) tVar;
            Integer num = eVar.f421815a;
            if (num != null && iMax == num.intValue()) {
                return;
            }
            wa1.a aVar = eVar.f421816b.f421819g;
            if (aVar != null && (openMaterialJsBridge = ((g) aVar).f343741a.f343775m) != null) {
                openMaterialJsBridge.onWindowHeightChange(z.d(iMax));
            }
            eVar.f421815a = Integer.valueOf(iMax);
        }
    }

    @Override // c65.a
    public void dead() {
        m2.j("MicroMsg.AppBrand.HybridOpenMaterialView", "dead", null);
        MMWebView mMWebView = this.f81234g;
        if (mMWebView != null) {
            mMWebView.destroy();
        }
    }

    public void hide() {
        LinearLayout linearLayout = this.f81231d;
        linearLayout.getTranslationY();
        this.D = false;
        linearLayout.animate().translationY(this.f81239o).setDuration(this.C ? 300L : 200L).setInterpolator(new AccelerateInterpolator()).setUpdateListener(new r(this)).setListener(new q(this)).start();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iIntValue;
        boolean z16;
        motionEvent.getAction();
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (zOnInterceptTouchEvent) {
            return true;
        }
        VelocityTracker velocityTracker = this.f81235h;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        LinkedList linkedList = this.f81247w;
        if (actionMasked == 0) {
            linkedList.addFirst(0);
            this.f81242r = motionEvent.getX();
            this.f81243s = motionEvent.getY();
            return zOnInterceptTouchEvent;
        }
        if (actionMasked == 1) {
            linkedList.clear();
            this.f81248x = -1;
            this.f81249y = 0.0f;
            this.f81250z = false;
        } else {
            if (actionMasked != 2) {
                return zOnInterceptTouchEvent;
            }
            if (linkedList.isEmpty()) {
                m2.s("MicroMsg.AppBrand.HybridOpenMaterialView", "onInterceptTouchEvent, move, empty activePointerIds", null);
                iIntValue = 0;
            } else {
                iIntValue = ((Integer) linkedList.getFirst()).intValue();
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(iIntValue);
            if (iFindPointerIndex < 0) {
                m2.s("MicroMsg.AppBrand.HybridOpenMaterialView", "onInterceptTouchEvent, move, invalid pointerIndex", null);
                iFindPointerIndex = 0;
            }
            if (motionEvent.getY(iFindPointerIndex) >= this.f81231d.getTranslationY()) {
                float fAbs = Math.abs(motionEvent.getX(iFindPointerIndex) - this.f81242r);
                float y16 = motionEvent.getY(iFindPointerIndex) - this.f81243s;
                float fAbs2 = Math.abs(y16);
                velocityTracker.computeCurrentVelocity(1000);
                float fAbs3 = Math.abs(velocityTracker.getXVelocity());
                float fAbs4 = Math.abs(velocityTracker.getYVelocity());
                if (fAbs2 < 5.0f || fAbs2 <= fAbs || fAbs4 <= 0.0f || fAbs4 <= fAbs3 || !this.D) {
                    return zOnInterceptTouchEvent;
                }
                if (this.C) {
                    if (0.0f <= y16) {
                        z16 = this.B;
                    }
                } else {
                    if (0.0f > y16) {
                        return true;
                    }
                    z16 = this.B;
                }
                return z16;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iIntValue;
        motionEvent.getAction();
        int actionMasked = motionEvent.getActionMasked();
        int i16 = 0;
        if (actionMasked == 0) {
            this.f81247w.addFirst(0);
            this.f81244t = motionEvent.getX();
            this.f81245u = motionEvent.getY();
            return true;
        }
        if (actionMasked == 1) {
            boolean z16 = this.C;
            if (!this.E) {
                if (z16) {
                    float f16 = this.f81246v;
                    if ((0.0f < f16 && ((float) this.f81239o) * 0.15f <= Math.abs(f16)) && this.f81238n) {
                        hide();
                    } else {
                        b(this.f81231d.getTranslationY(), this.f81240p, 200L, true);
                    }
                } else {
                    float f17 = this.f81246v;
                    if ((0.0f < f17 && ((float) this.f81239o) * 0.15f <= Math.abs(f17)) && this.f81238n) {
                        hide();
                    } else {
                        float f18 = this.f81246v;
                        if (0.0f > f18 && ((float) this.f81239o) * 0.05f <= Math.abs(f18)) {
                            b(this.f81231d.getTranslationY(), this.f81240p, 200L, true);
                        } else {
                            b(this.f81231d.getTranslationY(), this.f81241q, 200L, false);
                        }
                    }
                }
            }
            this.f81244t = 0.0f;
            this.f81245u = 0.0f;
            this.f81247w.clear();
            this.f81248x = -1;
            this.f81249y = 0.0f;
            this.f81250z = false;
        } else if (actionMasked == 2) {
            if (this.f81247w.isEmpty()) {
                m2.s("MicroMsg.AppBrand.HybridOpenMaterialView", "onTouchEvent, move, active pointerId not exist", null);
                iIntValue = 0;
            } else {
                iIntValue = ((Integer) this.f81247w.getFirst()).intValue();
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(iIntValue);
            if (iFindPointerIndex < 0) {
                m2.s("MicroMsg.AppBrand.HybridOpenMaterialView", "onTouchEvent, move, pointerIndex is illegal", null);
            } else {
                i16 = iFindPointerIndex;
            }
            if (0.0f == this.f81244t && 0.0f == this.f81245u) {
                this.f81247w.addFirst(0);
                this.f81244t = motionEvent.getX(i16);
                this.f81245u = motionEvent.getY(i16);
            } else {
                int i17 = this.f81248x;
                if (-1 != i17 && i17 != iIntValue) {
                    this.f81249y = this.f81246v;
                    m2.j("MicroMsg.AppBrand.HybridOpenMaterialView", "onTouchEvent, move, active pointerId changed, disMoveFromDownExceptCurPointerId: " + this.f81249y, null);
                }
                float x16 = motionEvent.getX(i16) - this.f81244t;
                float y16 = (motionEvent.getY(i16) - this.f81245u) + this.f81249y;
                if (Math.abs(y16) > Math.abs(x16)) {
                    if (this.f81250z && 0.0f > y16) {
                        ((t0) t0.f344539d).B(new s(this, motionEvent));
                    } else if (this.f81238n || 0.0f >= y16) {
                        if (!this.E) {
                            float f19 = 0.68f * y16;
                            this.f81246v = f19;
                            this.f81231d.setTranslationY(Math.min(this.f81239o, Math.max(this.f81240p, this.A + f19)));
                            c();
                        }
                        if (this.f81240p >= this.f81231d.getTranslationY()) {
                            this.f81250z = true;
                        }
                    }
                }
                this.f81246v = y16;
                this.f81248x = iIntValue;
            }
        } else if (actionMasked == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            this.f81247w.addFirst(Integer.valueOf(pointerId));
            this.f81244t = motionEvent.getX(actionIndex);
            this.f81245u = motionEvent.getY(actionIndex);
            m2.j("MicroMsg.AppBrand.HybridOpenMaterialView", "onTouchEvent, pointer down, pointerId: %d, x: %f, y: %f", Integer.valueOf(pointerId), Float.valueOf(this.f81244t), Float.valueOf(this.f81245u));
        } else if (actionMasked == 6) {
            int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f81247w.remove(Integer.valueOf(pointerId2));
            m2.j("MicroMsg.AppBrand.HybridOpenMaterialView", "onTouchEvent, pointer up, pointerId: %d", Integer.valueOf(pointerId2));
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAllowScroll2Hide(boolean z16) {
        this.f81238n = z16;
    }

    public void setContentView(MMWebView mMWebView) {
        this.f81233f.addView(mMWebView, -1, -1);
        mMWebView.O0(new m(this));
        this.f81234g = mMWebView;
    }

    public void setListener(t tVar) {
        this.f81237m = tVar;
    }

    public void setTitleView(View view) {
        this.f81232e.addView(view, -1, -1);
    }

    public HybridOpenMaterialView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f81235h = VelocityTracker.obtain();
        this.f81237m = null;
        this.f81238n = true;
        this.f81239o = 0;
        this.f81240p = 0;
        this.f81241q = 0;
        this.f81242r = 0.0f;
        this.f81243s = 0.0f;
        this.f81244t = 0.0f;
        this.f81245u = 0.0f;
        this.f81246v = 0.0f;
        this.f81247w = new LinkedList();
        this.f81248x = -1;
        this.f81249y = 0.0f;
        this.f81250z = false;
        this.A = 0.0f;
        this.B = true;
        this.C = false;
        this.D = false;
        this.E = false;
        LayoutInflater.from(context).inflate(R.layout.c8n, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.kj5);
        this.f81231d = (LinearLayout) findViewById(R.id.kj3);
        this.f81232e = (LinearLayout) findViewById(R.id.kj6);
        this.f81233f = (FrameLayout) findViewById(R.id.kj4);
        setFitsSystemWindows(true);
        try {
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.HybridOpenMaterialView", "isLandscape fail since " + e16, null);
        }
        boolean z16 = 2 == getContext().getResources().getConfiguration().orientation;
        this.f81236i = z16;
        viewFindViewById.setOnClickListener(new j(this));
        this.f81232e.setOnClickListener(new k(this));
        getViewTreeObserver().addOnGlobalLayoutListener(new l(this));
    }
}
