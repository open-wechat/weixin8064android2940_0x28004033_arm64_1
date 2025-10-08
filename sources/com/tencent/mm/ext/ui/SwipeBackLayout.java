package com.tencent.mm.ext.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.widget.s;
import com.tencent.mm.R;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;
import q03.q;
import q03.r;
import rc.c;
import s83.h;
import y45.v2;
import yq.m;
import yq.n;
import yq.t;
import yq.x;

/* loaded from: classes12.dex */
public class SwipeBackLayout extends FrameLayout {
    public Drawable A;
    public final Handler B;
    public boolean C;
    public boolean D;
    public m E;

    /* renamed from: d */
    public final float f61856d;

    /* renamed from: e */
    public boolean f61857e;

    /* renamed from: f */
    public int f61858f;

    /* renamed from: g */
    public int f61859g;

    /* renamed from: h */
    public boolean f61860h;

    /* renamed from: i */
    public boolean f61861i;

    /* renamed from: m */
    public View f61862m;

    /* renamed from: n */
    public x f61863n;

    /* renamed from: o */
    public float f61864o;

    /* renamed from: p */
    public final Drawable f61865p;

    /* renamed from: q */
    public float f61866q;

    /* renamed from: r */
    public final Rect f61867r;

    /* renamed from: s */
    public boolean f61868s;

    /* renamed from: t */
    public boolean f61869t;

    /* renamed from: u */
    public boolean f61870u;

    /* renamed from: v */
    public boolean f61871v;

    /* renamed from: w */
    public boolean f61872w;

    /* renamed from: x */
    public boolean f61873x;

    /* renamed from: y */
    public boolean f61874y;

    /* renamed from: z */
    public n f61875z;

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a() throws Resources.NotFoundException {
        Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(getContext(), R.anim.cg);
        x xVar = new x(getContext(), this, new t(this, null), interpolatorLoadInterpolator);
        this.f61863n = xVar;
        xVar.f438454q = 1;
        float f16 = getResources().getDisplayMetrics().density;
        x xVar2 = this.f61863n;
        xVar2.f438452o = 100.0f * f16;
        xVar2.f438451n = f16 * 300.0f;
        this.f61858f = 0;
        this.f61859g = 0;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f61866q = Math.max(0.0f, 1.0f - this.f61864o);
        x xVar = this.f61863n;
        if (xVar.f438438a == 2) {
            s sVar = xVar.f438455r;
            boolean zComputeScrollOffset = sVar.f6779a.computeScrollOffset();
            OverScroller overScroller = sVar.f6779a;
            int currX = overScroller.getCurrX();
            int iB = sVar.b();
            int left = currX - xVar.f438457t.getLeft();
            int top = iB - xVar.f438457t.getTop();
            if (left != 0) {
                xVar.f438457t.offsetLeftAndRight(left);
            }
            if (top != 0) {
                xVar.f438457t.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                xVar.f438456s.a(xVar.f438457t, currX, iB, left, top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && iB == overScroller.getFinalY()) {
                sVar.a();
                zComputeScrollOffset = sVar.c();
            }
            if (!zComputeScrollOffset) {
                xVar.f438459v.post(xVar.f438460w);
            }
        }
        if (xVar.f438438a == 2) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z16;
        if (!this.f61861i && this.f61860h) {
            n nVar = this.f61875z;
            if (nVar != null) {
                q qVar = (q) nVar;
                boolean z17 = motionEvent != null && motionEvent.getAction() == 0;
                r rVar = qVar.f332074a;
                if (z17) {
                    rVar.s(null, rVar.getBitmap());
                }
                v2 v2Var = rVar.f353838g;
                o.d(v2Var);
                ((h) v2Var).a(motionEvent);
            }
            if (motionEvent.getAction() == 0) {
                this.C = false;
            }
            if (this.C) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (!this.f61872w) {
                z16 = false;
            } else if (Float.compare(this.f61862m.getLeft(), 0.01f) <= 0) {
                this.f61872w = false;
                z16 = false;
            } else {
                z16 = true;
            }
            if (z16) {
                return super.dispatchTouchEvent(motionEvent);
            }
            try {
                x xVar = this.f61863n;
                if (xVar.f438438a == 1) {
                    xVar.h(motionEvent);
                    return true;
                }
                if (!xVar.n(motionEvent)) {
                    super.dispatchTouchEvent(motionEvent);
                    return true;
                }
                c.c("changelcai", "shouldInterceptTouchEvent %s", motionEvent);
                motionEvent.setAction(3);
                super.dispatchTouchEvent(motionEvent);
                return true;
            } catch (ArrayIndexOutOfBoundsException e16) {
                c.b("MicroMsg.SwipeBackLayout", "got an ArrayIndexOutOfBoundsException: %s", e16.toString());
                return false;
            } catch (IllegalArgumentException e17) {
                c.b("MicroMsg.SwipeBackLayout", "got an IllegalArgumentException: %s", e17.toString());
                return false;
            } catch (IllegalStateException e18) {
                c.b("MicroMsg.SwipeBackLayout", "got an IllegalStateException: %s", e18.toString());
                return false;
            } catch (NullPointerException e19) {
                c.b("MicroMsg.SwipeBackLayout", "got an NullPointerException: %s", e19.toString());
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        boolean z16 = view == this.f61862m;
        boolean zDrawChild = super.drawChild(canvas, view, j16);
        if (Float.compare(this.f61866q, 0.0f) > 0 && z16 && this.f61863n.f438438a != 0) {
            Rect rect = this.f61867r;
            view.getHitRect(rect);
            int i16 = rect.left;
            Drawable drawable = this.f61865p;
            drawable.setBounds(i16 - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
            drawable.setAlpha((int) (this.f61866q * 255.0f));
            drawable.draw(canvas);
            c.c("MicroMsg.SwipeBackLayout", "shadow left:%d top:%d right:%d bootom:%d", Integer.valueOf(drawable.getBounds().left), Integer.valueOf(drawable.getBounds().top), Integer.valueOf(drawable.getBounds().right), Integer.valueOf(drawable.getBounds().bottom));
        }
        return zDrawChild;
    }

    public View getTargetContentView() {
        return this.f61862m;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f61862m = this;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        this.f61857e = true;
        View view = this.f61862m;
        if (view != null) {
            int i26 = this.f61858f;
            view.layout(i26, this.f61859g, view.getMeasuredWidth() + i26, this.f61859g + this.f61862m.getMeasuredHeight());
        }
        this.f61857e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        View view;
        if (this.f61874y && (view = this.f61862m) != null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f61857e) {
            return;
        }
        super.requestLayout();
    }

    public void setContentView(View view) {
        this.f61862m = view;
    }

    public void setEdgeSizeAndInitEdgeTouched(int i16) {
        float[] fArr;
        float[] fArr2;
        x xVar = this.f61863n;
        xVar.f438453p = i16;
        int[] iArr = xVar.f438446i;
        if (iArr == null || (fArr = xVar.f438441d) == null || (fArr2 = xVar.f438442e) == null) {
            return;
        }
        int i17 = xVar.f438445h;
        if ((iArr[i17] & xVar.f438454q) == 0) {
            iArr[i17] = xVar.g((int) fArr[i17], (int) fArr2[i17]);
        }
    }

    public void setEnableGesture(boolean z16) {
        this.f61860h = z16;
    }

    public void setForceDisEnable(boolean z16) {
        this.f61861i = z16;
    }

    public void setFullscreen(boolean z16) {
        this.f61874y = z16;
    }

    public void setNeedChangeWindowBackground(boolean z16) {
        this.D = z16;
    }

    public void setNeedRequestActivityTranslucent(boolean z16) {
        this.f61868s = z16;
        if (z16) {
            this.f61869t = false;
        }
    }

    public void setOnceDisEnableGesture(boolean z16) {
        c.c("MicroMsg.SwipeBackLayout", "[setOnceDisEnableGesture] enable:%s", Boolean.valueOf(z16));
        this.C = z16;
    }

    public void setSwipeBackListener(n nVar) {
        this.f61875z = nVar;
    }

    public void setSwipeGestureDelegate(m mVar) {
        this.E = mVar;
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f61856d = 0.3f;
        this.f61860h = true;
        this.f61861i = false;
        this.f61867r = new Rect();
        this.f61868s = true;
        this.f61869t = false;
        this.f61870u = false;
        this.f61871v = false;
        this.f61872w = false;
        this.f61873x = false;
        this.f61874y = false;
        this.B = new Handler(Looper.getMainLooper());
        this.D = true;
        this.E = null;
        this.f61865p = getResources().getDrawable(R.drawable.brk);
        setFocusable(true);
        setDescendantFocusability(262144);
        a();
    }
}
