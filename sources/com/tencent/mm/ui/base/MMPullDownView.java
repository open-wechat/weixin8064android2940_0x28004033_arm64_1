package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import tw4.g5;
import tw4.h5;
import tw4.i5;
import tw4.j5;
import tw4.k5;
import tw4.l5;
import tw4.m5;
import tw4.n5;
import tw4.o5;
import w71.m;

/* loaded from: classes7.dex */
public class MMPullDownView extends FrameLayout implements GestureDetector.OnGestureListener {
    public static final int S = Color.parseColor("#00000000");
    public View A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f185927J;
    public h5 K;
    public int L;
    public int M;
    public final q3 N;
    public boolean P;
    public int Q;
    public i5 R;

    /* renamed from: d, reason: collision with root package name */
    public final Scroller f185928d;

    /* renamed from: e, reason: collision with root package name */
    public final int f185929e;

    /* renamed from: f, reason: collision with root package name */
    public o5 f185930f;

    /* renamed from: g, reason: collision with root package name */
    public m5 f185931g;

    /* renamed from: h, reason: collision with root package name */
    public l5 f185932h;

    /* renamed from: i, reason: collision with root package name */
    public int f185933i;

    /* renamed from: m, reason: collision with root package name */
    public int f185934m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f185935n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f185936o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f185937p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f185938q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f185939r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f185940s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f185941t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f185942u;

    /* renamed from: v, reason: collision with root package name */
    public final GestureDetector f185943v;

    /* renamed from: w, reason: collision with root package name */
    public j5 f185944w;

    /* renamed from: x, reason: collision with root package name */
    public k5 f185945x;

    /* renamed from: y, reason: collision with root package name */
    public final Context f185946y;

    /* renamed from: z, reason: collision with root package name */
    public View f185947z;

    public MMPullDownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void j() {
        int scrollY = getScrollY() - this.f185933i;
        Scroller scroller = this.f185928d;
        if (scrollY < 0) {
            if (this.f185941t) {
                scroller.startScroll(0, getScrollY(), 0, (-getScrollY()) + this.f185933i, 200);
            } else if (!this.f185927J) {
                if (this.f185947z.getVisibility() == 4) {
                    scroller.startScroll(0, getScrollY(), 0, (-getScrollY()) + this.f185933i, 200);
                }
                if (this.f185947z.getVisibility() == 0) {
                    scroller.startScroll(0, getScrollY(), 0, -getScrollY(), 200);
                }
                this.B = 0;
                this.f185938q = true;
                this.f185939r = false;
            }
            postInvalidate();
        }
        if (getScrollY() > this.f185934m) {
            if (this.f185942u) {
                scroller.startScroll(0, getScrollY(), 0, this.f185934m - getScrollY(), 200);
            } else {
                if (this.A.getVisibility() == 4) {
                    scroller.startScroll(0, getScrollY(), 0, this.f185934m - getScrollY(), 200);
                }
                if (this.A.getVisibility() == 0) {
                    scroller.startScroll(0, getScrollY(), 0, (this.f185934m - getScrollY()) + this.f185934m, 200);
                }
                this.B = 1;
                this.f185938q = true;
                this.f185939r = false;
            }
            postInvalidate();
        }
        this.f185937p = false;
    }

    public final void b(ViewGroup viewGroup, int i16) {
        m2.j("MicroMsg.MMPullDownView", "fix android O progress bar bug. visibility=" + i16, null);
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        if (viewGroup.getTag() == null) {
            viewGroup.setTag(viewGroup.findViewById(R.id.f40365bp1));
        }
        View view = (View) viewGroup.getTag();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "fixAndroidOProgressBarOutScreenFlashProblem", "(Landroid/view/ViewGroup;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/MMPullDownView", "fixAndroidOProgressBarOutScreenFlashProblem", "(Landroid/view/ViewGroup;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void c(boolean z16) {
        m2.j("MicroMsg.MMPullDownView", "forceBottomLoadData start[%b] loadDataBegin[%b] loadDataEnd[%b], isBottomShowAll[%b], getScrollY[%d]", Boolean.valueOf(z16), Boolean.valueOf(this.f185938q), Boolean.valueOf(this.f185939r), Boolean.valueOf(this.f185942u), Integer.valueOf(getScrollY()));
        if (!z16) {
            if (!this.f185939r) {
                this.f185939r = true;
                this.f185938q = false;
            }
            View view = this.A;
            if (view != null && view.getVisibility() == 0) {
                m2.j("MicroMsg.MMPullDownView", "forceBottomLoadData false bottomView VISIBLE scroll to 0", null);
                scrollTo(0, this.f185933i);
            }
            View view2 = this.A;
            if (view2 == null || view2.getVisibility() != 0) {
                return;
            }
            View view3 = this.A;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view3, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "forceBottomLoadData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view3, "com/tencent/mm/ui/base/MMPullDownView", "forceBottomLoadData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.A;
        if (view4 != null) {
            int i16 = this.D;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            a.d(view4, arrayList2.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "forceBottomLoadData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view4, "com/tencent/mm/ui/base/MMPullDownView", "forceBottomLoadData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z17 = this.f185942u;
        Scroller scroller = this.f185928d;
        if (z17) {
            scroller.startScroll(0, getScrollY(), 0, this.f185934m - getScrollY(), 200);
        } else {
            View view5 = this.A;
            if (view5 != null && view5.getVisibility() == 4) {
                scroller.startScroll(0, getScrollY(), 0, this.f185934m - getScrollY(), 200);
            }
            View view6 = this.A;
            if (view6 != null && view6.getVisibility() == 0) {
                scroller.startScroll(0, getScrollY(), 0, (this.f185934m - getScrollY()) + this.f185934m, 200);
            }
            this.B = 1;
            this.f185938q = true;
            this.f185939r = false;
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.f185928d;
        if (scroller.computeScrollOffset()) {
            scrollTo(scroller.getCurrX(), scroller.getCurrY());
            postInvalidate();
        } else if (this.f185938q) {
            m2.j("MicroMsg.MMPullDownView", "computeScroll loadDataBegin true UPDATE_DELAY", null);
            this.f185938q = false;
            this.N.sendEmptyMessageDelayed(0, this.B == 2 ? 0L : 400);
            b((ViewGroup) this.f185947z, 0);
            b((ViewGroup) this.A, 0);
        }
        scroller.isFinished();
    }

    public void d(boolean z16) {
        e(z16, 200);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (h()) {
            return true;
        }
        if (!this.G) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.f185939r && i()) {
            return true;
        }
        k5 k5Var = this.f185945x;
        if (k5Var == null) {
            this.f185935n = false;
        } else {
            this.f185935n = k5Var.E0();
        }
        j5 j5Var = this.f185944w;
        if (j5Var == null) {
            this.f185936o = false;
        } else {
            this.f185936o = j5Var.x5();
        }
        if (this.D == 0) {
            if (this.f185941t) {
                View view = this.f185947z;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view, "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view2 = this.f185947z;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(view2, "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.C == 0) {
            if (this.f185942u) {
                View view3 = this.A;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList3.add(4);
                Collections.reverse(arrayList3);
                a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                a.f(view3, "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view4 = this.A;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                a.f(view4, "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (motionEvent.getAction() == 1) {
            j();
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 3) {
            j();
            if (this.I) {
                return super.dispatchTouchEvent(motionEvent);
            }
            return false;
        }
        GestureDetector gestureDetector = this.f185943v;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(motionEvent);
        Collections.reverse(arrayList5);
        a.d(gestureDetector, arrayList5.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList5.get(0));
        a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/ui/base/MMPullDownView", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (zOnTouchEvent) {
            motionEvent.setAction(3);
            return super.dispatchTouchEvent(motionEvent);
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e16) {
            m2.n("MicroMsg.MMPullDownView", e16, "", new Object[0]);
            return true;
        }
    }

    public void e(boolean z16, int i16) {
        f(z16, i16, false);
    }

    public void f(boolean z16, int i16, boolean z17) {
        if (this.f185939r || !z16) {
            m2.j("MicroMsg.MMPullDownView", "forceTopLoadData start[%b] loadDataBegin[%b], loadDataEnd[%b], isTopShowAll[%b], getScrollY[%d], loadDataIsPreLoad[%b]", Boolean.valueOf(z16), Boolean.valueOf(this.f185938q), Boolean.valueOf(this.f185939r), Boolean.valueOf(this.f185941t), Integer.valueOf(getScrollY()), Boolean.valueOf(z17));
            if (z16) {
                View view = this.f185947z;
                if (view != null) {
                    int i17 = this.D;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList);
                    a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "forceTopLoadData", "(ZIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    a.f(view, "com/tencent/mm/ui/base/MMPullDownView", "forceTopLoadData", "(ZIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                boolean z18 = this.f185941t;
                Scroller scroller = this.f185928d;
                if (!z18) {
                    View view2 = this.f185947z;
                    if (view2 != null && view2.getVisibility() == 4 && !z17) {
                        scroller.startScroll(0, getScrollY(), 0, (-getScrollY()) + this.f185933i, i16);
                    }
                    View view3 = this.f185947z;
                    if (view3 != null && view3.getVisibility() == 0 && !z17) {
                        scroller.startScroll(0, getScrollY(), 0, -getScrollY(), i16);
                    }
                    this.B = z17 ? 2 : 0;
                    this.f185938q = true;
                    this.f185939r = false;
                    if (z17) {
                        computeScroll();
                    }
                } else if (!z17) {
                    scroller.startScroll(0, getScrollY(), 0, (-getScrollY()) + this.f185933i, i16);
                }
                postInvalidate();
            } else {
                if (!this.f185939r) {
                    this.f185939r = true;
                    this.f185938q = false;
                    View view4 = this.f185947z;
                    if (view4 != null && view4.getVisibility() == 0 && !z17) {
                        scrollTo(0, this.f185933i);
                    }
                }
                View view5 = this.f185947z;
                if (view5 != null && view5.getVisibility() == 0) {
                    View view6 = this.f185947z;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    a.d(view6, arrayList2.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "forceTopLoadData", "(ZIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    a.f(view6, "com/tencent/mm/ui/base/MMPullDownView", "forceTopLoadData", "(ZIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            if (this.f185941t) {
                return;
            }
            b((ViewGroup) this.f185947z, 0);
            b((ViewGroup) this.A, 0);
        }
    }

    public void g() {
        Context context = this.f185946y;
        View viewInflate = View.inflate(context, R.layout.bsi, null);
        View viewInflate2 = View.inflate(context, R.layout.bsi, null);
        addView(viewInflate, 0, new FrameLayout.LayoutParams(-1, -2));
        addView(viewInflate2, new FrameLayout.LayoutParams(-1, -2));
    }

    public int getBottomHeight() {
        return this.f185934m;
    }

    public int getCurScreen() {
        return this.f185929e;
    }

    public boolean getIsTopShowAll() {
        return this.f185941t;
    }

    public int getTopHeight() {
        return this.f185933i;
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = this.f185928d;
        if (scroller.isFinished()) {
            return false;
        }
        scroller.abortAnimation();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h5 h5Var = this.K;
        if (h5Var != null) {
            h5Var.a(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int childCount = getChildCount();
        int i26 = 0;
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt = getChildAt(i27);
            int measuredHeight = childAt.getMeasuredHeight();
            if (childAt.getVisibility() != 8) {
                try {
                    childAt.layout(0, i26, childAt.getMeasuredWidth(), i26 + measuredHeight);
                } catch (ArrayIndexOutOfBoundsException e16) {
                    m2.n("MicroMsg.MMPullDownView", e16, "childCount: %d, i:%d, childHeight:%d", Integer.valueOf(childCount), Integer.valueOf(i27), Integer.valueOf(measuredHeight));
                }
                i26 += measuredHeight;
            }
        }
        this.f185947z = getChildAt(0);
        this.A = getChildAt(getChildCount() - 1);
        View view = this.f185947z;
        int i28 = this.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i28));
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "onLayout", "(ZIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/ui/base/MMPullDownView", "onLayout", "(ZIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.A;
        int i29 = this.C;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i29));
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "onLayout", "(ZIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/ui/base/MMPullDownView", "onLayout", "(ZIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f185933i = this.f185947z.getHeight();
        this.f185934m = this.A.getHeight();
        int i36 = this.f185933i;
        this.Q = i36;
        if (this.f185940s || i36 == 0) {
            return;
        }
        this.f185940s = true;
        scrollTo(0, i36);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/base/MMPullDownView", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        a.h(this, "com/tencent/mm/ui/base/MMPullDownView", "android/view/GestureDetector$OnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (!this.E) {
            g();
            this.E = true;
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        int scrollY;
        if (f17 > 0.0f) {
            this.f185937p = true;
        } else {
            this.f185937p = false;
        }
        boolean z16 = Math.abs(f17) > Math.abs(f16);
        if (!this.f185936o || ((!this.f185937p && getScrollY() - this.f185933i <= 0) || !z16)) {
            if (!this.f185935n || ((this.f185937p && getScrollY() - this.f185933i >= 0) || !z16)) {
                return false;
            }
            if (!this.F && (this.f185947z.getVisibility() != 0 || (!this.f185937p && getScrollY() <= 0))) {
                return !this.H;
            }
            int scrollY2 = (int) (f17 * 0.5d);
            if (scrollY2 == 0) {
                scrollY2 = f17 > 0.0f ? 1 : -1;
            }
            int scrollY3 = getScrollY() + scrollY2;
            int i16 = this.f185933i;
            if (scrollY3 > i16) {
                scrollY2 = i16 - getScrollY();
            } else if (!this.F && getScrollY() + scrollY2 < 0) {
                scrollY2 = -getScrollY();
            }
            scrollBy(0, scrollY2);
            return true;
        }
        if (!this.F && (this.A.getVisibility() != 0 || (this.f185937p && getScrollY() >= this.f185933i * 2))) {
            return !this.H;
        }
        int i17 = (int) (f17 * 0.5d);
        if (i17 == 0) {
            i17 = f17 > 0.0f ? 1 : -1;
        }
        getScrollY();
        int scrollY4 = getScrollY() + i17;
        int i18 = this.f185933i;
        if (scrollY4 >= i18 || this.f185937p) {
            if (!this.F) {
                int scrollY5 = getScrollY() + i17;
                int i19 = this.f185933i;
                if (scrollY5 >= i19 * 2) {
                    i18 = i19 * 2;
                    scrollY = getScrollY();
                }
            }
            scrollBy(0, i17);
            return true;
        }
        scrollY = getScrollY();
        i17 = i18 - scrollY;
        scrollBy(0, i17);
        return true;
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        i5 i5Var = this.R;
        if (i5Var != null) {
            i5Var.a(i16, i17, i18, i19);
        }
        if (this.P) {
            if (this.Q == Integer.MIN_VALUE) {
                this.Q = this.f185933i;
            }
            int i26 = this.Q;
            if (i17 <= i26) {
                int i27 = this.M;
                int i28 = S;
                if (i27 != i28) {
                    setBackgroundResource(R.drawable.f38748ap3);
                    this.M = i28;
                    return;
                }
            }
            if (i17 > i26) {
                int i29 = this.M;
                int i36 = this.L;
                if (i29 != i36) {
                    setBackgroundColor(i36);
                    this.M = this.L;
                }
            }
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/base/MMPullDownView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        a.i(false, this, "com/tencent/mm/ui/base/MMPullDownView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (getScrollY() - this.f185933i < 0) {
                this.f185935n = true;
            }
            if (getScrollY() > this.f185934m) {
                this.f185936o = true;
            }
            j();
        }
        return true;
    }

    public void setAtBottomCallBack(j5 j5Var) {
        this.f185944w = j5Var;
    }

    public void setAtTopCallBack(k5 k5Var) {
        this.f185945x = k5Var;
    }

    public void setBgColor(int i16) {
        this.L = i16;
        this.M = i16;
    }

    public void setBottomView(View view) {
        if (view == null) {
            this.C = 4;
            View view2 = this.A;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "setBottomView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view2, "com/tencent/mm/ui/base/MMPullDownView", "setBottomView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        this.A = view;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "setBottomView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view, "com/tencent/mm/ui/base/MMPullDownView", "setBottomView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.C = 0;
        removeViewAt(getChildCount() - 1);
        addView(this.A, new FrameLayout.LayoutParams(-1, -2));
        this.f185934m = 0;
    }

    public void setBottomViewVisible(boolean z16) {
        int i16 = z16 ? 0 : 4;
        this.C = i16;
        View view = this.A;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "setBottomViewVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/MMPullDownView", "setBottomViewVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        boolean z17 = x8.f182599a;
        m2.j("MicroMsg.MMPullDownView", "setBottomViewVisible visible[%b], stack[%s]", boolValueOf, new c4());
    }

    public void setCanOverScrool(boolean z16) {
        this.F = z16;
    }

    public void setEnableGesture(boolean z16) {
        this.G = z16;
    }

    public void setIsBottomShowAll(boolean z16) {
        boolean z17 = x8.f182599a;
        this.f185942u = z16;
    }

    public void setIsIgnoreActionUpForceTopLoad(boolean z16) {
        this.f185927J = z16;
    }

    public void setIsReturnSuperDispatchWhenCancel(boolean z16) {
        this.I = z16;
    }

    public void setIsTopShowAll(boolean z16) {
        boolean z17 = x8.f182599a;
        this.f185941t = z16;
    }

    public void setNestedOverScrollEnabled(boolean z16) {
        this.H = z16;
    }

    public void setOnBottomLoadDataListener(l5 l5Var) {
        this.f185932h = l5Var;
    }

    public void setOnInterceptTouchEventListener(h5 h5Var) {
        this.K = h5Var;
    }

    public void setOnPreTopLoadDataListener(m5 m5Var) {
        this.f185931g = m5Var;
    }

    public void setOnScrollChangedListener(i5 i5Var) {
        this.R = i5Var;
    }

    public void setOnSrcollDistance(n5 n5Var) {
    }

    public void setOnTopLoadDataListener(o5 o5Var) {
        this.f185930f = o5Var;
    }

    public void setShowBackground(boolean z16) {
        this.P = z16;
    }

    public void setTopView(View view) {
        if (view == null) {
            this.D = 4;
            View view2 = this.f185947z;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "setTopView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view2, "com/tencent/mm/ui/base/MMPullDownView", "setTopView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        removeViewAt(0);
        this.f185947z = view;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "setTopView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view, "com/tencent/mm/ui/base/MMPullDownView", "setTopView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.D = 0;
        addView(this.f185947z, 0, new FrameLayout.LayoutParams(-1, -2));
        this.f185933i = 0;
    }

    public void setTopViewVisible(boolean z16) {
        int i16 = z16 ? 0 : 4;
        this.D = i16;
        View view = this.f185947z;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMPullDownView", "setTopViewVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/ui/base/MMPullDownView", "setTopViewVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        m2.j("MicroMsg.MMPullDownView", "setTopViewVisible visible[%b]", Boolean.valueOf(z16));
    }

    public MMPullDownView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f185935n = false;
        this.f185936o = false;
        this.f185937p = false;
        this.f185938q = false;
        this.f185939r = true;
        this.f185940s = false;
        this.f185941t = true;
        this.f185942u = true;
        this.C = 4;
        this.D = 4;
        this.E = false;
        this.F = true;
        this.G = true;
        this.H = false;
        this.I = false;
        this.f185927J = false;
        int color = a3.f181960a.getResources().getColor(R.color.aaw);
        this.L = color;
        this.M = color;
        this.N = new g5(this);
        this.P = false;
        this.Q = Integer.MIN_VALUE;
        this.f185928d = new Scroller(context, new AccelerateInterpolator());
        this.f185929e = 1;
        this.f185943v = new GestureDetector(context, this);
        this.f185946y = context;
        int color2 = context.getResources().getColor(R.color.aaw);
        this.L = color2;
        this.M = color2;
    }
}
