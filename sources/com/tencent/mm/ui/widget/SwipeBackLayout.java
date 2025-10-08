package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.widget.s;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.chatting.RepairerConfigSwipeBackLikeIOSAnim;
import com.tencent.mm.repairer.config.chatting.RepairerConfigSwipeBackShadowOpt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import g4.o1;
import g4.x0;
import j25.c;
import java.util.LinkedList;
import java.util.WeakHashMap;
import qy1.d;
import r75.a0;
import rd5.t0;
import y45.b3;
import y45.p2;
import y45.t2;
import y45.u2;
import y45.v2;

/* loaded from: classes12.dex */
public class SwipeBackLayout extends FrameLayout implements a0 {
    public static final /* synthetic */ int I = 0;
    public t2 A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public u2 H;

    /* renamed from: d */
    public final float f198029d;

    /* renamed from: e */
    public boolean f198030e;

    /* renamed from: f */
    public int f198031f;

    /* renamed from: g */
    public int f198032g;

    /* renamed from: h */
    public boolean f198033h;

    /* renamed from: i */
    public View f198034i;

    /* renamed from: m */
    public c f198035m;

    /* renamed from: n */
    public float f198036n;

    /* renamed from: o */
    public final Drawable f198037o;

    /* renamed from: p */
    public float f198038p;

    /* renamed from: q */
    public final Rect f198039q;

    /* renamed from: r */
    public boolean f198040r;

    /* renamed from: s */
    public boolean f198041s;

    /* renamed from: t */
    public boolean f198042t;

    /* renamed from: u */
    public boolean f198043u;

    /* renamed from: v */
    public boolean f198044v;

    /* renamed from: w */
    public boolean f198045w;

    /* renamed from: x */
    public View f198046x;

    /* renamed from: y */
    public v2 f198047y;

    /* renamed from: z */
    public Drawable f198048z;

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean a() {
        if (!this.f198044v) {
            return false;
        }
        if (Float.compare(this.f198034i.getLeft(), 1.0E-5f) > 0) {
            return true;
        }
        this.f198044v = false;
        return false;
    }

    public boolean b(MotionEvent motionEvent) {
        try {
            c cVar = this.f198035m;
            if (cVar.f276461a == 1) {
                cVar.k(motionEvent);
                return true;
            }
            boolean zQ = cVar.q(motionEvent);
            m2.j("MicroMsg.SwipeBackLayout", "handleTouchEvent intercept=" + zQ, null);
            return zQ;
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | IllegalStateException | NullPointerException unused) {
            return false;
        }
    }

    public void c() throws Resources.NotFoundException {
        c cVar = new c(getContext(), this, new b3(this, null), AnimationUtils.loadInterpolator(getContext(), R.anim.cg));
        this.f198035m = cVar;
        cVar.f276479s = 1;
        float f16 = getResources().getDisplayMetrics().density;
        c cVar2 = this.f198035m;
        cVar2.f276475o = 100.0f * f16;
        cVar2.f276474n = f16 * 300.0f;
        this.f198031f = 0;
        this.f198032g = 0;
        LinkedList linkedList = p2.f429909a;
        this.B = d.g().c(new RepairerConfigSwipeBackLikeIOSAnim()) == 1;
        this.C = d.g().c(new RepairerConfigSwipeBackShadowOpt()) == 1;
        this.D = d.g().i("clicfg_chatting_ui_swipe_back_finish_protect", 1, true, true) == 1;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f198038p = Math.max(0.0f, 1.0f - this.f198036n);
        c cVar = this.f198035m;
        if (cVar.f276461a == 2) {
            s sVar = cVar.f276480t;
            boolean zComputeScrollOffset = sVar.f6779a.computeScrollOffset();
            OverScroller overScroller = sVar.f6779a;
            int currX = overScroller.getCurrX();
            int iB = sVar.b();
            int left = currX - cVar.f276482v.getLeft();
            int top = iB - cVar.f276482v.getTop();
            if (left != 0) {
                cVar.f276482v.offsetLeftAndRight(left);
            }
            if (top != 0) {
                cVar.f276482v.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                cVar.f276481u.a(cVar.f276482v, currX, iB, left, top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && iB == overScroller.getFinalY()) {
                sVar.a();
                zComputeScrollOffset = sVar.c();
            }
            if (!zComputeScrollOffset) {
                cVar.f276484x.post(cVar.f276485y);
            }
        }
        if (cVar.f276461a == 2) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
    }

    public void d(boolean z16) {
        m2.j("MicroMsg.SwipeBackLayout", "ashutest::markTranslucent %B", Boolean.valueOf(z16));
        this.f198042t = z16;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(final MotionEvent motionEvent) {
        motionEvent.getAction();
        int i16 = this.f198035m.f276461a;
        if (!this.f198033h) {
            if (this.f198035m.f276461a == 1 && motionEvent.getAction() == 3) {
                ((t0) t0.f344539d).B(new Runnable() { // from class: y45.q2$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        MotionEvent motionEvent2 = motionEvent;
                        int i17 = SwipeBackLayout.I;
                        SwipeBackLayout swipeBackLayout = this.f429912d;
                        swipeBackLayout.getClass();
                        try {
                            swipeBackLayout.f198035m.k(motionEvent2);
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SwipeBackLayout", th6, "", new Object[0]);
                        }
                    }
                });
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        v2 v2Var = this.f198047y;
        if (v2Var != null && v2Var.enableSwipeBack()) {
            if (!this.f198047y.J()) {
                this.f198047y.a(motionEvent);
            } else {
                if (this.f198047y.e() == 1) {
                    this.f198047y.a(motionEvent);
                    return true;
                }
                if (this.f198047y.d(motionEvent)) {
                    motionEvent.setAction(3);
                    super.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        if (motionEvent.getAction() == 0) {
            this.F = false;
        }
        if (!this.F && !a()) {
            if (this.E && this.D) {
                return super.dispatchTouchEvent(motionEvent);
            }
            try {
                c cVar = this.f198035m;
                if (cVar.f276461a == 1) {
                    cVar.k(motionEvent);
                    return true;
                }
                if (!cVar.q(motionEvent)) {
                    super.dispatchTouchEvent(motionEvent);
                    return true;
                }
                m2.j("changelcai", "shouldInterceptTouchEvent %s", motionEvent);
                motionEvent.setAction(3);
                super.dispatchTouchEvent(motionEvent);
                return true;
            } catch (ArrayIndexOutOfBoundsException e16) {
                m2.n("MicroMsg.SwipeBackLayout", e16, "got an ArrayIndexOutOfBoundsException", new Object[0]);
                return false;
            } catch (IllegalArgumentException e17) {
                m2.n("MicroMsg.SwipeBackLayout", e17, "got an IllegalArgumentException", new Object[0]);
                return false;
            } catch (IllegalStateException e18) {
                m2.n("MicroMsg.SwipeBackLayout", e18, "got an IllegalStateException", new Object[0]);
                return false;
            } catch (NullPointerException e19) {
                m2.n("MicroMsg.SwipeBackLayout", e19, "got an NullPointerException", new Object[0]);
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        boolean z16 = view == this.f198034i;
        boolean zDrawChild = super.drawChild(canvas, view, j16);
        if (Float.compare(this.f198038p, 0.0f) > 0 && z16 && this.f198035m.f276461a != 0) {
            Rect rect = this.f198039q;
            view.getHitRect(rect);
            int i16 = rect.left;
            Drawable drawable = this.f198037o;
            drawable.setBounds(i16 - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
            drawable.setAlpha((int) (this.f198038p * 255.0f));
            drawable.draw(canvas);
        }
        return zDrawChild;
    }

    public v2 getSwipeBackListener() {
        return this.f198047y;
    }

    public View getTargetContentView() {
        return this.f198034i;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f198034i = this;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        this.f198030e = true;
        if (this.f198046x != null) {
            super.onLayout(z16, i16, i17, i18, i19);
        }
        View view = this.f198034i;
        if (view != null) {
            int i26 = this.f198031f;
            view.layout(i26, this.f198032g, view.getMeasuredWidth() + i26, this.f198032g + this.f198034i.getMeasuredHeight());
        }
        this.f198030e = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f198030e) {
            return;
        }
        super.requestLayout();
    }

    public void setAutoResetToNoTranslucent(boolean z16) {
        this.C = z16;
    }

    public void setContentView(View view) {
        this.f198034i = view;
    }

    public void setDragListener(t2 t2Var) {
        this.A = t2Var;
    }

    public void setEdgeSize(int i16) {
        this.f198035m.f276476p = i16;
    }

    public void setEdgeSizeAndInitEdgeTouched(int i16) {
        float[] fArr;
        float[] fArr2;
        c cVar = this.f198035m;
        cVar.f276476p = i16;
        int[] iArr = cVar.f276469i;
        if (iArr == null || (fArr = cVar.f276464d) == null || (fArr2 = cVar.f276465e) == null) {
            return;
        }
        int i17 = cVar.f276468h;
        if ((iArr[i17] & cVar.f276479s) == 0) {
            iArr[i17] = cVar.j((int) fArr[i17], (int) fArr2[i17]);
        }
    }

    public void setEnableGesture(boolean z16) {
        this.f198033h = z16;
    }

    public void setFloatView(View view) {
        this.f198046x = view;
    }

    public void setLikeIOSAnim(boolean z16) {
        this.B = z16;
    }

    public void setNeedChangeWindowBackground(boolean z16) {
        this.G = z16;
    }

    public void setNeedRequestActivityTranslucent(boolean z16) {
        this.f198040r = z16;
        if (z16) {
            this.f198041s = false;
        }
    }

    public void setOnceDisEnableGesture(boolean z16) {
        m2.j("MicroMsg.SwipeBackLayout", "[setOnceDisEnableGesture] enable:%s", Boolean.valueOf(z16));
        this.F = z16;
    }

    public void setSwipeBackListener(v2 v2Var) {
        this.f198047y = v2Var;
    }

    public void setSwipeGestureDelegate(u2 u2Var) {
        this.H = u2Var;
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f198029d = 0.3f;
        this.f198033h = true;
        this.f198039q = new Rect();
        this.f198040r = true;
        this.f198041s = false;
        this.f198042t = false;
        this.f198043u = false;
        this.f198044v = false;
        this.f198045w = false;
        this.f198046x = null;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.G = true;
        this.H = null;
        this.f198037o = getResources().getDrawable(R.drawable.brk);
        setFocusable(true);
        setDescendantFocusability(262144);
        c();
    }
}
