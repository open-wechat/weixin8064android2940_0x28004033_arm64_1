package nd0;

import android.content.Context;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import g4.h0;
import g4.i0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class i extends FrameLayout implements h0, GestureDetector.OnGestureListener {
    public ViewGroup A;
    public boolean B;
    public boolean C;
    public Rect D;
    public boolean E;
    public boolean F;
    public List G;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f310029d;

    /* renamed from: e, reason: collision with root package name */
    public final OverScroller f310030e;

    /* renamed from: f, reason: collision with root package name */
    public int f310031f;

    /* renamed from: g, reason: collision with root package name */
    public int f310032g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f310033h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f310034i;

    /* renamed from: m, reason: collision with root package name */
    public final int[] f310035m;

    /* renamed from: n, reason: collision with root package name */
    public z f310036n;

    /* renamed from: o, reason: collision with root package name */
    public int f310037o;

    /* renamed from: p, reason: collision with root package name */
    public int f310038p;

    /* renamed from: q, reason: collision with root package name */
    public int f310039q;

    /* renamed from: r, reason: collision with root package name */
    public int f310040r;

    /* renamed from: s, reason: collision with root package name */
    public final int f310041s;

    /* renamed from: t, reason: collision with root package name */
    public final int f310042t;

    /* renamed from: u, reason: collision with root package name */
    public int f310043u;

    /* renamed from: v, reason: collision with root package name */
    public VelocityTracker f310044v;

    /* renamed from: w, reason: collision with root package name */
    public final int f310045w;

    /* renamed from: x, reason: collision with root package name */
    public final int f310046x;

    /* renamed from: y, reason: collision with root package name */
    public final int f310047y;

    /* renamed from: z, reason: collision with root package name */
    public int f310048z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f310029d = new i0(this);
        this.f310030e = new OverScroller(context, h.f310028a);
        new GestureDetector(context, this, null);
        this.f310033h = new int[2];
        this.f310034i = new int[2];
        this.f310035m = new int[2];
        this.f310043u = -1;
        this.f310045w = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f310046x = 1;
        this.f310047y = 2;
        this.f310048z = 0;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f310041s = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f310042t = viewConfiguration.getScaledMinimumFlingVelocity();
    }

    public static final void a(i iVar) {
        OverScroller overScroller = iVar.f310030e;
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        boolean zIsFinished = overScroller.isFinished();
        i0 i0Var = iVar.f310029d;
        if (zIsFinished) {
            i0Var.k(1);
            return;
        }
        int currY = overScroller.getCurrY() - iVar.f310040r;
        iVar.f310040r = overScroller.getCurrY();
        if (iVar.f310029d.d(0, currY, iVar.f310034i, null, 1)) {
            currY -= iVar.f310034i[1];
        }
        int i16 = iVar.f310032g;
        int i17 = i16 + currY;
        if (i17 < 0) {
            int i18 = 0 - i16;
            iVar.f310032g = 0;
            float f16 = 0 / iVar.getResources().getDisplayMetrics().density;
            z zVar = iVar.f310036n;
            if (zVar != null) {
                zVar.a(f16);
            }
            boolean zF = iVar.f310029d.f(0, 0, 0, currY - i18, iVar.f310033h, 1, null);
            if (iVar.f310033h[1] == 0 || !zF) {
                iVar.setScrollState(0);
            }
        } else {
            iVar.f310032g = i17;
            int i19 = iVar.f310031f;
            if (i17 > i19) {
                iVar.f310032g = i19;
                iVar.setScrollState(0);
            }
            float f17 = iVar.f310032g / iVar.getResources().getDisplayMetrics().density;
            z zVar2 = iVar.f310036n;
            if (zVar2 != null) {
                zVar2.a(f17);
            }
        }
        if (zComputeScrollOffset) {
            iVar.postOnAnimation(new a(iVar));
        } else {
            i0Var.k(1);
        }
    }

    private final void setScrollState(int i16) {
        if (i16 == this.f310048z) {
            return;
        }
        this.f310048z = i16;
        if (i16 != this.f310047y) {
            this.f310030e.abortAnimation();
        }
    }

    public final boolean b(int i16, MotionEvent motionEvent) {
        int i17 = this.f310032g;
        if (i17 + i16 < 0) {
            int i18 = i16 - (0 - i17);
            int i19 = i16 - i18;
            this.f310032g = 0;
            float f16 = 0 / getResources().getDisplayMetrics().density;
            z zVar = this.f310036n;
            if (zVar != null) {
                zVar.a(f16);
            }
            if (dispatchNestedScroll(0, i19, 0, i18, this.f310033h)) {
                int i26 = this.f310038p;
                int[] iArr = this.f310033h;
                int i27 = iArr[1];
                this.f310038p = i26 - i27;
                int i28 = this.f310039q;
                int i29 = iArr[0];
                this.f310039q = i28 - i29;
                if (motionEvent != null) {
                    motionEvent.offsetLocation(i29, i27);
                }
                int[] iArr2 = this.f310035m;
                iArr2[0] = iArr2[0] + iArr[0];
                iArr2[1] = iArr2[1] + iArr[1];
            }
        } else {
            int i36 = i17 + i16;
            this.f310032g = i36;
            int i37 = this.f310031f;
            if (i36 > i37) {
                this.f310032g = i37;
            }
            float f17 = this.f310032g / getResources().getDisplayMetrics().density;
            z zVar2 = this.f310036n;
            if (zVar2 != null) {
                zVar2.a(f17);
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f16, float f17, boolean z16) {
        return this.f310029d.a(f16, f17, z16);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f16, float f17) {
        return this.f310029d.b(f16, f17);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        return this.f310029d.c(i16, i17, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i16, int i17, int i18, int i19, int[] iArr) {
        return this.f310029d.e(i16, i17, i18, i19, iArr);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f310029d.h(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f310029d.f235894d;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        int[] iArr = this.f310035m;
        iArr[0] = 0;
        iArr[1] = 0;
        this.f310029d.j(2, 0);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e16, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e16, "e1");
        kotlin.jvm.internal.o.g(e26, "e2");
        i0 i0Var = this.f310029d;
        if (i0Var.b(f16, f17)) {
            return true;
        }
        i0Var.j(2, 0);
        this.f310040r = 0;
        this.f310030e.fling(0, 0, 0, -((int) f17), 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        postOnAnimation(new c(this));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.B
            if (r0 != 0) goto L12
            android.view.ViewGroup r0 = r4.A
            if (r0 == 0) goto Ld
            boolean r5 = r0.onGenericMotionEvent(r5)
            return r5
        Ld:
            boolean r5 = super.onGenericMotionEvent(r5)
            return r5
        L12:
            android.view.ViewGroup r0 = r4.A
            if (r0 == 0) goto L19
            r0.onGenericMotionEvent(r5)
        L19:
            if (r5 != 0) goto L20
            boolean r5 = super.onGenericMotionEvent(r5)
            return r5
        L20:
            int r0 = r5.getAction()
            r1 = 8
            r2 = 0
            if (r0 != r1) goto L58
            int r0 = r5.getSource()
            r0 = r0 & 2
            r1 = 0
            if (r0 == 0) goto L3a
            r0 = 9
            float r0 = r5.getAxisValue(r0)
        L38:
            float r0 = -r0
            goto L4b
        L3a:
            int r0 = r5.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L4a
            r0 = 26
            float r0 = r5.getAxisValue(r0)
            goto L38
        L4a:
            r0 = r1
        L4b:
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L51
            r1 = 1
            goto L52
        L51:
            r1 = r2
        L52:
            if (r1 != 0) goto L58
            int r0 = (int) r0
            r4.b(r0, r5)
        L58:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.i.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.B) {
            ViewGroup viewGroup = this.A;
            return viewGroup != null ? viewGroup.onInterceptTouchEvent(motionEvent) : super.onInterceptTouchEvent(motionEvent);
        }
        ViewGroup viewGroup2 = this.A;
        if (viewGroup2 != null) {
            viewGroup2.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (this.f310044v == null) {
            this.f310044v = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f310044v;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        i0 i0Var = this.f310029d;
        int i16 = this.f310046x;
        if (actionMasked == 0) {
            this.f310043u = motionEvent.getPointerId(0);
            this.f310038p = fi5.d.b(motionEvent.getY());
            this.f310039q = fi5.d.b(motionEvent.getX());
            this.f310037o = this.f310038p;
            if (this.f310048z == this.f310047y) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(i16);
            }
            int[] iArr = this.f310035m;
            iArr[0] = 0;
            iArr[1] = 0;
            i0Var.j(2, 0);
        } else if (actionMasked == 1) {
            VelocityTracker velocityTracker2 = this.f310044v;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
            i0Var.k(0);
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                VelocityTracker velocityTracker3 = this.f310044v;
                if (velocityTracker3 != null) {
                    velocityTracker3.clear();
                }
                i0Var.k(0);
                this.C = false;
                setScrollState(0);
            } else if (actionMasked == 5) {
                this.f310043u = motionEvent.getPointerId(actionIndex);
                this.f310038p = fi5.d.b(motionEvent.getY());
                this.f310039q = fi5.d.b(motionEvent.getX());
                this.f310037o = this.f310038p;
            } else if (actionMasked == 6 && motionEvent.getPointerId(actionIndex) == this.f310043u) {
                this.f310043u = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                int iB = fi5.d.b(motionEvent.getY());
                this.f310037o = iB;
                this.f310038p = iB;
                this.f310039q = fi5.d.b(motionEvent.getX());
            }
        } else {
            if (motionEvent.findPointerIndex(this.f310043u) < 0) {
                return false;
            }
            int iB2 = fi5.d.b(motionEvent.getY());
            this.f310039q = fi5.d.b(motionEvent.getX());
            if (this.f310048z != i16 && Math.abs(iB2 - this.f310037o) > this.f310045w) {
                this.f310038p = iB2;
                setScrollState(i16);
            }
        }
        return this.f310048z == i16;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/flutter/weui/FlutterNativeScrollView", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.h(this, "com/tencent/mm/flutter/weui/FlutterNativeScrollView", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        kotlin.jvm.internal.o.g(target, "target");
        if (z16) {
            return super.onNestedFling(target, f16, f17, z16);
        }
        this.f310030e.fling(0, this.f310032g, 0, -((int) f17), 0, 0, 0, this.f310031f);
        postOnAnimation(new d(this));
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float f16, float f17) {
        kotlin.jvm.internal.o.g(target, "target");
        int i16 = this.f310032g;
        if (i16 == 0 || i16 == this.f310031f) {
            return false;
        }
        this.f310030e.fling(0, 0, 0, -((int) f17), 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        postOnAnimation(new e(this));
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(consumed, "consumed");
        int i18 = this.f310032g + i17;
        this.f310032g = i18;
        postOnAnimation(new f(this, i18 / getResources().getDisplayMetrics().density));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View target, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(target, "target");
        int i26 = this.f310032g;
        int i27 = i26 + i19;
        int i28 = this.f310031f;
        if (i27 > i28) {
            i19 = (i19 - i27) - i28;
        } else if (i27 < 0) {
            i19 += i27;
        }
        int i29 = i26 + i19;
        this.f310032g = i29;
        postOnAnimation(new g(this, i29 / getResources().getDisplayMetrics().density));
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e16, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e16, "e1");
        kotlin.jvm.internal.o.g(e26, "e2");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/flutter/weui/FlutterNativeScrollView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.i(false, this, "com/tencent/mm/flutter/weui/FlutterNativeScrollView", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.i.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setMaxScrollOffset(int i16) {
        this.f310031f = i16;
    }
}
