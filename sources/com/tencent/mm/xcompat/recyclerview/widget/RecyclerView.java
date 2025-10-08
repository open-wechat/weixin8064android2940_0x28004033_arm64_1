package com.tencent.mm.xcompat.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.compose.ui.platform.i4;
import androidx.customview.view.AbsSavedState;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class RecyclerView extends ViewGroup implements g4.r0, g4.g0 {
    public static boolean R1;
    public static boolean S1;
    public static final int[] T1 = {R.attr.nestedScrollingEnabled};
    public static final float U1 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean V1 = true;
    public static final boolean W1 = true;
    public static final boolean X1 = true;
    public static final Class[] Y1;
    public static final Interpolator Z1;

    /* renamed from: a2 */
    public static final v1 f201010a2;
    public boolean A;
    public List A1;
    public int B;
    public boolean B1;
    public boolean C;
    public boolean C1;
    public boolean D;
    public final z0 D1;
    public boolean E;
    public boolean E1;
    public int F;
    public a2 F1;
    public final AccessibilityManager G;
    public final int[] G1;
    public List H;
    public g4.i0 H1;
    public boolean I;
    public final int[] I1;

    /* renamed from: J */
    public boolean f201011J;
    public final int[] J1;
    public int K;
    public final int[] K1;
    public int L;
    public final List L1;
    public y0 M;
    public final Runnable M1;
    public EdgeEffect N;
    public boolean N1;
    public int O1;
    public EdgeEffect P;
    public int P1;
    public EdgeEffect Q;
    public final k2 Q1;
    public EdgeEffect R;
    public b1 S;
    public int T;
    public int U;
    public VelocityTracker V;
    public int W;

    /* renamed from: d */
    public final float f201012d;

    /* renamed from: e */
    public final p1 f201013e;

    /* renamed from: f */
    public final n1 f201014f;

    /* renamed from: g */
    public SavedState f201015g;

    /* renamed from: h */
    public c f201016h;

    /* renamed from: i */
    public f f201017i;

    /* renamed from: l1 */
    public int f201018l1;

    /* renamed from: m */
    public final l2 f201019m;

    /* renamed from: n */
    public boolean f201020n;

    /* renamed from: o */
    public final Runnable f201021o;

    /* renamed from: p */
    public final Rect f201022p;

    /* renamed from: p0 */
    public int f201023p0;

    /* renamed from: p1 */
    public i1 f201024p1;

    /* renamed from: q */
    public final Rect f201025q;

    /* renamed from: q1 */
    public final int f201026q1;

    /* renamed from: r */
    public final RectF f201027r;

    /* renamed from: r1 */
    public final int f201028r1;

    /* renamed from: s */
    public u0 f201029s;

    /* renamed from: s1 */
    public final float f201030s1;

    /* renamed from: t */
    public g1 f201031t;

    /* renamed from: t1 */
    public final float f201032t1;

    /* renamed from: u */
    public final List f201033u;

    /* renamed from: u1 */
    public boolean f201034u1;

    /* renamed from: v */
    public final ArrayList f201035v;

    /* renamed from: v1 */
    public final x1 f201036v1;

    /* renamed from: w */
    public final ArrayList f201037w;

    /* renamed from: w1 */
    public z f201038w1;

    /* renamed from: x */
    public j1 f201039x;

    /* renamed from: x0 */
    public int f201040x0;

    /* renamed from: x1 */
    public final x f201041x1;

    /* renamed from: y */
    public boolean f201042y;

    /* renamed from: y0 */
    public int f201043y0;

    /* renamed from: y1 */
    public final u1 f201044y1;

    /* renamed from: z */
    public boolean f201045z;

    /* renamed from: z1 */
    public k1 f201046z1;

    /* loaded from: classes12.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new q1();

        /* renamed from: f */
        public Parcelable f201051f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f201051f = parcel.readParcelable(classLoader == null ? g1.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeParcelable(this.f201051f, 0);
        }
    }

    static {
        Class cls = Integer.TYPE;
        Y1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        Z1 = new p0();
        f201010a2 = new v1();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.ld);
    }

    public static RecyclerView G(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            RecyclerView recyclerViewG = G(viewGroup.getChildAt(i16));
            if (recyclerViewG != null) {
                return recyclerViewG;
            }
        }
        return null;
    }

    public static y1 K(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f201047a;
    }

    private g4.i0 getScrollingChildHelper() {
        if (this.H1 == null) {
            this.H1 = new g4.i0(this);
        }
        return this.H1;
    }

    public static void j(y1 y1Var) {
        WeakReference weakReference = y1Var.f201326e;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == y1Var.f201325d) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            y1Var.f201326e = null;
        }
    }

    public static void setDebugAssertionsEnabled(boolean z16) {
        R1 = z16;
    }

    public static void setVerboseLoggingEnabled(boolean z16) {
        S1 = z16;
    }

    public void A() {
        if (this.P != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.M.a(this, 1);
        this.P = edgeEffectA;
        if (this.f201020n) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String B() {
        return " " + super.toString() + ", adapter:" + this.f201029s + ", layout:" + this.f201031t + ", context:" + getContext();
    }

    public final void C(u1 u1Var) {
        if (getScrollState() != 2) {
            u1Var.getClass();
            return;
        }
        OverScroller overScroller = this.f201036v1.f201314f;
        overScroller.getFinalX();
        overScroller.getCurrX();
        u1Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View D(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean E(MotionEvent motionEvent) {
        boolean z16;
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f201037w;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            j1 j1Var = (j1) arrayList.get(i16);
            v vVar = (v) j1Var;
            int i17 = vVar.f201303v;
            if (i17 == 1) {
                boolean zB = vVar.b(motionEvent.getX(), motionEvent.getY());
                boolean zA = vVar.a(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zB || zA)) {
                    if (zA) {
                        vVar.f201304w = 1;
                        vVar.f201297p = (int) motionEvent.getX();
                    } else if (zB) {
                        vVar.f201304w = 2;
                        vVar.f201294m = (int) motionEvent.getY();
                    }
                    vVar.c(2);
                }
            } else {
                z16 = i17 == 2;
            }
            if (z16 && action != 3) {
                this.f201039x = j1Var;
                return true;
            }
        }
        return false;
    }

    public final void F(int[] iArr) {
        int iE = this.f201017i.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i16 = Integer.MAX_VALUE;
        int i17 = Integer.MIN_VALUE;
        for (int i18 = 0; i18 < iE; i18++) {
            y1 y1VarK = K(this.f201017i.d(i18));
            if (!y1VarK.y()) {
                int iG = y1VarK.g();
                if (iG < i16) {
                    i16 = iG;
                }
                if (iG > i17) {
                    i17 = iG;
                }
            }
        }
        iArr[0] = i16;
        iArr[1] = i17;
    }

    public y1 H(int i16) {
        y1 y1Var = null;
        if (this.I) {
            return null;
        }
        int iH = this.f201017i.h();
        for (int i17 = 0; i17 < iH; i17++) {
            y1 y1VarK = K(this.f201017i.g(i17));
            if (y1VarK != null && !y1VarK.r() && I(y1VarK) == i16) {
                if (!this.f201017i.j(y1VarK.f201325d)) {
                    return y1VarK;
                }
                y1Var = y1VarK;
            }
        }
        return y1Var;
    }

    public int I(y1 y1Var) {
        if (!((y1Var.f201334p & 524) != 0) && y1Var.j()) {
            c cVar = this.f201016h;
            int i16 = y1Var.f201327f;
            ArrayList arrayList = cVar.f201091b;
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                b bVar = (b) arrayList.get(i17);
                int i18 = bVar.f201075a;
                if (i18 != 1) {
                    if (i18 == 2) {
                        int i19 = bVar.f201076b;
                        if (i19 <= i16) {
                            int i26 = bVar.f201078d;
                            if (i19 + i26 <= i16) {
                                i16 -= i26;
                            }
                        } else {
                            continue;
                        }
                    } else if (i18 == 8) {
                        int i27 = bVar.f201076b;
                        if (i27 == i16) {
                            i16 = bVar.f201078d;
                        } else {
                            if (i27 < i16) {
                                i16--;
                            }
                            if (bVar.f201078d <= i16) {
                                i16++;
                            }
                        }
                    }
                } else if (bVar.f201076b <= i16) {
                    i16 += bVar.f201078d;
                }
            }
            return i16;
        }
        return -1;
    }

    public y1 J(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return K(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public boolean L() {
        return this.K > 0;
    }

    public void M(int i16) {
        if (this.f201031t == null) {
            return;
        }
        setScrollState(2);
        g1 g1Var = this.f201031t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(g1Var, arrayList.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/RecyclerView", "jumpToPositionForSmoothScroller", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        g1Var.y(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(g1Var, "com/tencent/mm/xcompat/recyclerview/widget/RecyclerView", "jumpToPositionForSmoothScroller", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        awakenScrollBars();
    }

    public void N() {
        int iH = this.f201017i.h();
        for (int i16 = 0; i16 < iH; i16++) {
            ((LayoutParams) this.f201017i.g(i16).getLayoutParams()).f201049c = true;
        }
        ArrayList arrayList = this.f201014f.f201212c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            LayoutParams layoutParams = (LayoutParams) ((y1) arrayList.get(i17)).f201325d.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.f201049c = true;
            }
        }
    }

    public void O(int i16, int i17, boolean z16) {
        int i18 = i16 + i17;
        int iH = this.f201017i.h();
        for (int i19 = 0; i19 < iH; i19++) {
            y1 y1VarK = K(this.f201017i.g(i19));
            if (y1VarK != null && !y1VarK.y()) {
                int i26 = y1VarK.f201327f;
                u1 u1Var = this.f201044y1;
                if (i26 >= i18) {
                    if (S1) {
                        y1VarK.toString();
                    }
                    y1VarK.v(-i17, z16);
                    u1Var.f201273f = true;
                } else if (i26 >= i16) {
                    if (S1) {
                        y1VarK.toString();
                    }
                    y1VarK.d(8);
                    y1VarK.v(-i17, z16);
                    y1VarK.f201327f = i16 - 1;
                    u1Var.f201273f = true;
                }
            }
        }
        n1 n1Var = this.f201014f;
        ArrayList arrayList = n1Var.f201212c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            y1 y1Var = (y1) arrayList.get(size);
            if (y1Var != null) {
                int i27 = y1Var.f201327f;
                if (i27 >= i18) {
                    if (S1) {
                        y1Var.toString();
                    }
                    y1Var.v(-i17, z16);
                } else if (i27 >= i16) {
                    y1Var.d(8);
                    n1Var.f(size);
                }
            }
        }
    }

    public void P() {
        this.K++;
    }

    public void Q(boolean z16) {
        int i16;
        int i17 = this.K - 1;
        this.K = i17;
        if (i17 < 1) {
            if (R1 && i17 < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + B());
            }
            this.K = 0;
            if (z16) {
                int i18 = this.F;
                this.F = 0;
                if (i18 != 0) {
                    AccessibilityManager accessibilityManager = this.G;
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(2048);
                        h4.b.b(accessibilityEventObtain, i18);
                        sendAccessibilityEventUnchecked(accessibilityEventObtain);
                    }
                }
                ArrayList arrayList = (ArrayList) this.L1;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    y1 y1Var = (y1) arrayList.get(size);
                    if (y1Var.f201325d.getParent() == this && !y1Var.y() && (i16 = y1Var.f201341w) != -1) {
                        WeakHashMap weakHashMap = g4.o1.f235921a;
                        g4.x0.s(y1Var.f201325d, i16);
                        y1Var.f201341w = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void R(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.U) {
            int i16 = actionIndex == 0 ? 1 : 0;
            this.U = motionEvent.getPointerId(i16);
            int x16 = (int) (motionEvent.getX(i16) + 0.5f);
            this.f201040x0 = x16;
            this.W = x16;
            int y16 = (int) (motionEvent.getY(i16) + 0.5f);
            this.f201043y0 = y16;
            this.f201023p0 = y16;
        }
    }

    public void S() {
        if (this.E1 || !this.f201042y) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.m(this, this.M1);
        this.E1 = true;
    }

    public void T(boolean z16) {
        this.f201011J = z16 | this.f201011J;
        this.I = true;
        int iH = this.f201017i.h();
        for (int i16 = 0; i16 < iH; i16++) {
            y1 y1VarK = K(this.f201017i.g(i16));
            if (y1VarK != null && !y1VarK.y()) {
                y1VarK.d(6);
            }
        }
        N();
        n1 n1Var = this.f201014f;
        ArrayList arrayList = n1Var.f201212c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            y1 y1Var = (y1) arrayList.get(i17);
            if (y1Var != null) {
                y1Var.d(6);
                y1Var.c(null);
            }
        }
        u0 u0Var = n1Var.f201217h.f201029s;
        n1Var.e();
    }

    public void U(y1 y1Var, a1 a1Var) {
        int i16 = (y1Var.f201334p & (-8193)) | 0;
        y1Var.f201334p = i16;
        boolean z16 = this.f201044y1.f201275h;
        l2 l2Var = this.f201019m;
        if (z16) {
            if (((i16 & 2) != 0) && !y1Var.r() && !y1Var.y()) {
                this.f201029s.getClass();
                l2Var.f201195b.d(y1Var.f201327f, y1Var);
            }
        }
        t0.n nVar = l2Var.f201194a;
        j2 j2VarA = (j2) nVar.getOrDefault(y1Var, null);
        if (j2VarA == null) {
            j2VarA = j2.a();
            nVar.put(y1Var, j2VarA);
        }
        j2VarA.f201174b = a1Var;
        j2VarA.f201173a |= 4;
    }

    public final int V(int i16, float f16) {
        float height = f16 / getHeight();
        float width = i16 / getWidth();
        EdgeEffect edgeEffect = this.N;
        float f17 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.i.a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.Q;
            if (edgeEffect2 != null && androidx.core.widget.i.a(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.Q.onRelease();
                } else {
                    float fD = androidx.core.widget.i.d(this.Q, width, height);
                    if (androidx.core.widget.i.a(this.Q) == 0.0f) {
                        this.Q.onRelease();
                    }
                    f17 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.N.onRelease();
            } else {
                float f18 = -androidx.core.widget.i.d(this.N, -width, 1.0f - height);
                if (androidx.core.widget.i.a(this.N) == 0.0f) {
                    this.N.onRelease();
                }
                f17 = f18;
            }
            invalidate();
        }
        return Math.round(f17 * getWidth());
    }

    public final int W(int i16, float f16) {
        float width = f16 / getWidth();
        float height = i16 / getHeight();
        EdgeEffect edgeEffect = this.P;
        float f17 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.i.a(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.R;
            if (edgeEffect2 != null && androidx.core.widget.i.a(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.R.onRelease();
                } else {
                    float fD = androidx.core.widget.i.d(this.R, height, 1.0f - width);
                    if (androidx.core.widget.i.a(this.R) == 0.0f) {
                        this.R.onRelease();
                    }
                    f17 = fD;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.P.onRelease();
            } else {
                float f18 = -androidx.core.widget.i.d(this.P, -height, width);
                if (androidx.core.widget.i.a(this.P) == 0.0f) {
                    this.P.onRelease();
                }
                f17 = f18;
            }
            invalidate();
        }
        return Math.round(f17 * getHeight());
    }

    public final void X(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f201022p;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f201049c) {
                int i16 = rect.left;
                Rect rect2 = layoutParams2.f201048b;
                rect.left = i16 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f201031t.getClass();
    }

    public final void Y() {
        VelocityTracker velocityTracker = this.V;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        o(0);
        EdgeEffect edgeEffect = this.N;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.N.isFinished();
        }
        EdgeEffect edgeEffect2 = this.P;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.P.isFinished();
        }
        EdgeEffect edgeEffect3 = this.Q;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.Q.isFinished();
        }
        EdgeEffect edgeEffect4 = this.R;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.R.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.x0.k(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Z(int r21, int r22, android.view.MotionEvent r23, int r24) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.Z(int, int, android.view.MotionEvent, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a0(int r10, int r11, int[] r12) {
        /*
            r9 = this;
            r9.f0()
            r9.P()
            java.lang.reflect.Method r0 = c4.v.f19481b
            java.lang.String r0 = "RV Scroll"
            c4.t.a(r0)
            com.tencent.mm.xcompat.recyclerview.widget.u1 r0 = r9.f201044y1
            r9.C(r0)
            com.tencent.mm.xcompat.recyclerview.widget.n1 r1 = r9.f201014f
            r2 = 1
            r3 = 0
            if (r10 == 0) goto L26
            com.tencent.mm.xcompat.recyclerview.widget.g1 r4 = r9.f201031t
            com.tencent.mm.xcompat.recyclerview.widget.e0 r4 = (com.tencent.mm.xcompat.recyclerview.widget.e0) r4
            int r5 = r4.f201115n
            if (r5 != r2) goto L21
            goto L26
        L21:
            int r10 = r4.X(r10, r1, r0)
            goto L27
        L26:
            r10 = r3
        L27:
            if (r11 == 0) goto L31
            com.tencent.mm.xcompat.recyclerview.widget.g1 r4 = r9.f201031t
            com.tencent.mm.xcompat.recyclerview.widget.e0 r4 = (com.tencent.mm.xcompat.recyclerview.widget.e0) r4
            int r5 = r4.f201115n
            if (r5 != 0) goto L33
        L31:
            r11 = r3
            goto L37
        L33:
            int r11 = r4.X(r11, r1, r0)
        L37:
            c4.t.b()
            com.tencent.mm.xcompat.recyclerview.widget.f r0 = r9.f201017i
            int r0 = r0.e()
            r1 = r3
        L41:
            if (r1 >= r0) goto L79
            com.tencent.mm.xcompat.recyclerview.widget.f r4 = r9.f201017i
            android.view.View r4 = r4.d(r1)
            com.tencent.mm.xcompat.recyclerview.widget.y1 r5 = r9.J(r4)
            if (r5 == 0) goto L76
            com.tencent.mm.xcompat.recyclerview.widget.y1 r5 = r5.f201333o
            if (r5 == 0) goto L76
            int r6 = r4.getLeft()
            int r4 = r4.getTop()
            android.view.View r5 = r5.f201325d
            int r7 = r5.getLeft()
            if (r6 != r7) goto L69
            int r7 = r5.getTop()
            if (r4 == r7) goto L76
        L69:
            int r7 = r5.getWidth()
            int r7 = r7 + r6
            int r8 = r5.getHeight()
            int r8 = r8 + r4
            r5.layout(r6, r4, r7, r8)
        L76:
            int r1 = r1 + 1
            goto L41
        L79:
            r9.Q(r2)
            r9.g0(r3)
            if (r12 == 0) goto L85
            r12[r3] = r10
            r12[r2] = r11
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.a0(int, int, int[]):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i16, int i17) {
        g1 g1Var = this.f201031t;
        if (g1Var != null) {
            g1Var.getClass();
        }
        super.addFocusables(arrayList, i16, i17);
    }

    public void b0(int i16) {
        t1 t1Var;
        if (this.D) {
            return;
        }
        setScrollState(0);
        x1 x1Var = this.f201036v1;
        x1Var.f201318m.removeCallbacks(x1Var);
        x1Var.f201314f.abortAnimation();
        g1 g1Var = this.f201031t;
        if (g1Var != null && (t1Var = g1Var.f201147e) != null) {
            t1Var.c();
        }
        g1 g1Var2 = this.f201031t;
        if (g1Var2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(g1Var2, arrayList.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/RecyclerView", "scrollToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        g1Var2.y(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(g1Var2, "com/tencent/mm/xcompat/recyclerview/widget/RecyclerView", "scrollToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        awakenScrollBars();
    }

    public final boolean c0(EdgeEffect edgeEffect, int i16, int i17) {
        if (i16 > 0) {
            return true;
        }
        float fA = androidx.core.widget.i.a(edgeEffect) * i17;
        float fAbs = Math.abs(-i16) * 0.35f;
        float f16 = this.f201012d * 0.015f;
        double dLog = Math.log(fAbs / f16);
        double d16 = U1;
        return ((float) (((double) f16) * Math.exp((d16 / (d16 - 1.0d)) * dLog))) < fA;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        this.f201031t.getClass();
        return layoutParams2 != null;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        g1 g1Var = this.f201031t;
        if (g1Var != null && g1Var.b()) {
            return ((e0) this.f201031t).F(this.f201044y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        g1 g1Var = this.f201031t;
        if (g1Var != null && g1Var.b()) {
            return ((e0) this.f201031t).G(this.f201044y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        g1 g1Var = this.f201031t;
        if (g1Var != null && g1Var.b()) {
            return ((e0) this.f201031t).H(this.f201044y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        g1 g1Var = this.f201031t;
        if (g1Var != null && g1Var.c()) {
            return ((e0) this.f201031t).F(this.f201044y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        g1 g1Var = this.f201031t;
        if (g1Var != null && g1Var.c()) {
            return ((e0) this.f201031t).G(this.f201044y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        g1 g1Var = this.f201031t;
        if (g1Var != null && g1Var.c()) {
            return ((e0) this.f201031t).H(this.f201044y1);
        }
        return 0;
    }

    public void d0(int i16, int i17, Interpolator interpolator, int i18, boolean z16) {
        g1 g1Var = this.f201031t;
        if (g1Var == null || this.D) {
            return;
        }
        if (!g1Var.b()) {
            i16 = 0;
        }
        if (!this.f201031t.c()) {
            i17 = 0;
        }
        if (i16 == 0 && i17 == 0) {
            return;
        }
        if (!(i18 == Integer.MIN_VALUE || i18 > 0)) {
            scrollBy(i16, i17);
            return;
        }
        if (z16) {
            int i19 = i16 != 0 ? 1 : 0;
            if (i17 != 0) {
                i19 |= 2;
            }
            getScrollingChildHelper().j(i19, 1);
        }
        this.f201036v1.c(i16, i17, i18, interpolator);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f16, float f17, boolean z16) {
        return getScrollingChildHelper().a(f16, f17, z16);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f16, float f17) {
        return getScrollingChildHelper().b(f16, f17);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i16, i17, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i16, int i17, int i18, int i19, int[] iArr) {
        return getScrollingChildHelper().e(i16, i17, i18, i19, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z16;
        super.draw(canvas);
        ArrayList arrayList = this.f201035v;
        int size = arrayList.size();
        boolean z17 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                break;
            }
            v vVar = (v) ((d1) arrayList.get(i16));
            if (vVar.f201298q != vVar.f201300s.getWidth() || vVar.f201299r != vVar.f201300s.getHeight()) {
                vVar.f201298q = vVar.f201300s.getWidth();
                vVar.f201299r = vVar.f201300s.getHeight();
                vVar.c(0);
            } else if (vVar.A != 0) {
                if (vVar.f201301t) {
                    int i17 = vVar.f201298q;
                    int i18 = vVar.f201286e;
                    int i19 = i17 - i18;
                    int i26 = vVar.f201293l;
                    int i27 = vVar.f201292k;
                    int i28 = i26 - (i27 / 2);
                    StateListDrawable stateListDrawable = vVar.f201284c;
                    stateListDrawable.setBounds(0, 0, i18, i27);
                    int i29 = vVar.f201299r;
                    Drawable drawable = vVar.f201285d;
                    drawable.setBounds(0, 0, vVar.f201287f, i29);
                    RecyclerView recyclerView = vVar.f201300s;
                    WeakHashMap weakHashMap = g4.o1.f235921a;
                    if (g4.y0.d(recyclerView) == 1) {
                        drawable.draw(canvas);
                        canvas.translate(i18, i28);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(-1.0f, 1.0f);
                        canvas.translate(-i18, -i28);
                    } else {
                        canvas.translate(i19, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i28);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i19, -i28);
                    }
                }
                if (vVar.f201302u) {
                    int i36 = vVar.f201299r;
                    int i37 = vVar.f201290i;
                    int i38 = i36 - i37;
                    int i39 = vVar.f201296o;
                    int i46 = vVar.f201295n;
                    int i47 = i39 - (i46 / 2);
                    StateListDrawable stateListDrawable2 = vVar.f201288g;
                    stateListDrawable2.setBounds(0, 0, i46, i37);
                    int i48 = vVar.f201298q;
                    Drawable drawable2 = vVar.f201289h;
                    drawable2.setBounds(0, 0, i48, vVar.f201291j);
                    canvas.translate(0.0f, i38);
                    drawable2.draw(canvas);
                    canvas.translate(i47, 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-i47, -i38);
                }
            }
            i16++;
        }
        EdgeEffect edgeEffect = this.N;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z16 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f201020n ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.N;
            z16 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.P;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f201020n) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.P;
            z16 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.Q;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f201020n ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.Q;
            z16 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.R;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f201020n) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.R;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z17 = true;
            }
            z16 |= z17;
            canvas.restoreToCount(iSave4);
        }
        if ((z16 || this.S == null || arrayList.size() <= 0 || !this.S.f()) ? z16 : true) {
            WeakHashMap weakHashMap2 = g4.o1.f235921a;
            g4.x0.k(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        return super.drawChild(canvas, view, j16);
    }

    public void e0(int i16) {
        g1 g1Var;
        if (this.D || (g1Var = this.f201031t) == null) {
            return;
        }
        e0 e0Var = (e0) g1Var;
        e0Var.getClass();
        f0 f0Var = new f0(getContext());
        f0Var.f201258a = i16;
        e0Var.D(f0Var);
    }

    public void f0() {
        int i16 = this.B + 1;
        this.B = i16;
        if (i16 != 1 || this.D) {
            return;
        }
        this.C = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x019f  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(y1 y1Var) {
        View view = y1Var.f201325d;
        boolean z16 = view.getParent() == this;
        this.f201014f.k(J(view));
        if (y1Var.u()) {
            this.f201017i.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z16) {
            this.f201017i.a(view, -1, true);
            return;
        }
        f fVar = this.f201017i;
        int iIndexOfChild = ((r0) fVar.f201129a).f201245a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            fVar.f201130b.h(iIndexOfChild);
            fVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public void g0(boolean z16) {
        if (this.B < 1) {
            if (R1) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + B());
            }
            this.B = 1;
        }
        if (!z16 && !this.D) {
            this.C = false;
        }
        if (this.B == 1) {
            if (z16 && this.C && !this.D && this.f201031t != null && this.f201029s != null) {
                r();
            }
            if (!this.D) {
                this.C = false;
            }
        }
        this.B--;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        g1 g1Var = this.f201031t;
        if (g1Var != null) {
            ((e0) g1Var).getClass();
            return new LayoutParams(-2, -2);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + B());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        g1 g1Var = this.f201031t;
        if (g1Var != null) {
            Context context = getContext();
            g1Var.getClass();
            return new LayoutParams(context, attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + B());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public u0 getAdapter() {
        return this.f201029s;
    }

    @Override // android.view.View
    public int getBaseline() {
        g1 g1Var = this.f201031t;
        if (g1Var == null) {
            return super.getBaseline();
        }
        g1Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i16, int i17) {
        return super.getChildDrawingOrder(i16, i17);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f201020n;
    }

    public a2 getCompatAccessibilityDelegate() {
        return this.F1;
    }

    public y0 getEdgeEffectFactory() {
        return this.M;
    }

    public b1 getItemAnimator() {
        return this.S;
    }

    public int getItemDecorationCount() {
        return this.f201035v.size();
    }

    public g1 getLayoutManager() {
        return this.f201031t;
    }

    public int getMaxFlingVelocity() {
        return this.f201028r1;
    }

    public int getMinFlingVelocity() {
        return this.f201026q1;
    }

    public long getNanoTime() {
        if (X1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public i1 getOnFlingListener() {
        return this.f201024p1;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f201034u1;
    }

    public m1 getRecycledViewPool() {
        return this.f201014f.b();
    }

    public int getScrollState() {
        return this.T;
    }

    public void h(k1 k1Var) {
        if (this.A1 == null) {
            this.A1 = new ArrayList();
        }
        this.A1.add(k1Var);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().h(0);
    }

    public void i(String str) {
        if (L()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + B());
        }
        if (this.L > 0) {
            new IllegalStateException("" + B());
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f201042y;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.D;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f235894d;
    }

    public void k() {
        int iH = this.f201017i.h();
        for (int i16 = 0; i16 < iH; i16++) {
            y1 y1VarK = K(this.f201017i.g(i16));
            if (!y1VarK.y()) {
                y1VarK.f201328g = -1;
                y1VarK.f201331m = -1;
            }
        }
        n1 n1Var = this.f201014f;
        ArrayList arrayList = n1Var.f201212c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            y1 y1Var = (y1) arrayList.get(i17);
            y1Var.f201328g = -1;
            y1Var.f201331m = -1;
        }
        ArrayList arrayList2 = n1Var.f201210a;
        int size2 = arrayList2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            y1 y1Var2 = (y1) arrayList2.get(i18);
            y1Var2.f201328g = -1;
            y1Var2.f201331m = -1;
        }
        ArrayList arrayList3 = n1Var.f201211b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                y1 y1Var3 = (y1) n1Var.f201211b.get(i19);
                y1Var3.f201328g = -1;
                y1Var3.f201331m = -1;
            }
        }
    }

    public void l(int i16, int i17) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.N;
        if (edgeEffect == null || edgeEffect.isFinished() || i16 <= 0) {
            zIsFinished = false;
        } else {
            this.N.onRelease();
            zIsFinished = this.N.isFinished();
        }
        EdgeEffect edgeEffect2 = this.Q;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i16 < 0) {
            this.Q.onRelease();
            zIsFinished |= this.Q.isFinished();
        }
        EdgeEffect edgeEffect3 = this.P;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i17 > 0) {
            this.P.onRelease();
            zIsFinished |= this.P.isFinished();
        }
        EdgeEffect edgeEffect4 = this.R;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i17 < 0) {
            this.R.onRelease();
            zIsFinished |= this.R.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.x0.k(this);
        }
    }

    public final int m(int i16, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i17) {
        if (i16 > 0 && edgeEffect != null && androidx.core.widget.i.a(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i17) / 4.0f) * androidx.core.widget.i.d(edgeEffect, ((-i16) * 4.0f) / i17, 0.5f));
            if (iRound != i16) {
                edgeEffect.finish();
            }
            return i16 - iRound;
        }
        if (i16 >= 0 || edgeEffect2 == null || androidx.core.widget.i.a(edgeEffect2) == 0.0f) {
            return i16;
        }
        float f16 = i17;
        int iRound2 = Math.round((f16 / 4.0f) * androidx.core.widget.i.d(edgeEffect2, (i16 * 4.0f) / f16, 0.5f));
        if (iRound2 != i16) {
            edgeEffect2.finish();
        }
        return i16 - iRound2;
    }

    public void n() {
        if (!this.A || this.I) {
            Method method = c4.v.f19481b;
            c4.t.a("RV FullInvalidate");
            r();
            c4.t.b();
            return;
        }
        if (this.f201016h.g()) {
            c cVar = this.f201016h;
            int i16 = cVar.f201095f;
            boolean z16 = false;
            if ((4 & i16) != 0) {
                if (!((i16 & 11) != 0)) {
                    Method method2 = c4.v.f19481b;
                    c4.t.a("RV PartialInvalidate");
                    f0();
                    P();
                    this.f201016h.j();
                    if (!this.C) {
                        int iE = this.f201017i.e();
                        int i17 = 0;
                        while (true) {
                            if (i17 >= iE) {
                                break;
                            }
                            y1 y1VarK = K(this.f201017i.d(i17));
                            if (y1VarK != null && !y1VarK.y()) {
                                if ((y1VarK.f201334p & 2) != 0) {
                                    z16 = true;
                                    break;
                                }
                            }
                            i17++;
                        }
                        if (z16) {
                            r();
                        } else {
                            this.f201016h.b();
                        }
                    }
                    g0(true);
                    Q(true);
                    c4.t.b();
                    return;
                }
            }
            if (cVar.g()) {
                Method method3 = c4.v.f19481b;
                c4.t.a("RV FullInvalidate");
                r();
                c4.t.b();
            }
        }
    }

    @Override // g4.g0
    public void o(int i16) {
        getScrollingChildHelper().k(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0055  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.K = r0
            r1 = 1
            r5.f201042y = r1
            boolean r2 = r5.A
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            r5.A = r1
            com.tencent.mm.xcompat.recyclerview.widget.n1 r1 = r5.f201014f
            r1.c()
            com.tencent.mm.xcompat.recyclerview.widget.g1 r1 = r5.f201031t
            if (r1 == 0) goto L23
            r1.getClass()
        L23:
            r5.E1 = r0
            boolean r0 = com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.X1
            if (r0 == 0) goto L80
            java.lang.ThreadLocal r0 = com.tencent.mm.xcompat.recyclerview.widget.z.f201344h
            java.lang.Object r1 = r0.get()
            com.tencent.mm.xcompat.recyclerview.widget.z r1 = (com.tencent.mm.xcompat.recyclerview.widget.z) r1
            r5.f201038w1 = r1
            if (r1 != 0) goto L63
            com.tencent.mm.xcompat.recyclerview.widget.z r1 = new com.tencent.mm.xcompat.recyclerview.widget.z
            r1.<init>()
            r5.f201038w1 = r1
            java.util.WeakHashMap r1 = g4.o1.f235921a
            android.view.Display r1 = g4.y0.b(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L55
            if (r1 == 0) goto L55
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L55
            goto L57
        L55:
            r1 = 1114636288(0x42700000, float:60.0)
        L57:
            com.tencent.mm.xcompat.recyclerview.widget.z r2 = r5.f201038w1
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f201348f = r3
            r0.set(r2)
        L63:
            com.tencent.mm.xcompat.recyclerview.widget.z r0 = r5.f201038w1
            r0.getClass()
            boolean r1 = com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.R1
            java.util.ArrayList r0 = r0.f201346d
            if (r1 == 0) goto L7d
            boolean r1 = r0.contains(r5)
            if (r1 != 0) goto L75
            goto L7d
        L75:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "RecyclerView already present in worker list!"
            r0.<init>(r1)
            throw r0
        L7d:
            r0.add(r5)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        n1 n1Var;
        z zVar;
        t1 t1Var;
        super.onDetachedFromWindow();
        b1 b1Var = this.S;
        if (b1Var != null) {
            b1Var.e();
        }
        setScrollState(0);
        x1 x1Var = this.f201036v1;
        x1Var.f201318m.removeCallbacks(x1Var);
        x1Var.f201314f.abortAnimation();
        g1 g1Var = this.f201031t;
        if (g1Var != null && (t1Var = g1Var.f201147e) != null) {
            t1Var.c();
        }
        this.f201042y = false;
        ((ArrayList) this.L1).clear();
        removeCallbacks(this.M1);
        this.f201019m.getClass();
        while (((f4.f) j2.f201172d).a() != null) {
        }
        int i16 = 0;
        while (true) {
            n1Var = this.f201014f;
            ArrayList arrayList = n1Var.f201212c;
            if (i16 >= arrayList.size()) {
                break;
            }
            l4.a.a(((y1) arrayList.get(i16)).f201325d);
            i16++;
        }
        n1Var.d(n1Var.f201217h.f201029s, false);
        int i17 = 0;
        while (true) {
            if (!(i17 < getChildCount())) {
                if (!X1 || (zVar = this.f201038w1) == null) {
                    return;
                }
                boolean zRemove = zVar.f201346d.remove(this);
                if (R1 && !zRemove) {
                    throw new IllegalStateException("RecyclerView removal failed!");
                }
                this.f201038w1 = null;
                return;
            }
            int i18 = i17 + 1;
            View childAt = getChildAt(i17);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList arrayList2 = l4.a.b(childAt).f295633a;
            for (int iH = ph5.c0.h(arrayList2); -1 < iH; iH--) {
                ((i4) ((l4.b) arrayList2.get(iH))).f6275a.d();
            }
            i17 = i18;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f201035v;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((d1) arrayList.get(i16)).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x006d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r16) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z16;
        boolean z17;
        if (this.D) {
            return false;
        }
        this.f201039x = null;
        if (E(motionEvent)) {
            Y();
            setScrollState(0);
            return true;
        }
        g1 g1Var = this.f201031t;
        if (g1Var == null) {
            return false;
        }
        boolean zB = g1Var.b();
        boolean zC = this.f201031t.c();
        if (this.V == null) {
            this.V = VelocityTracker.obtain();
        }
        this.V.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.E) {
                this.E = false;
            }
            this.U = motionEvent.getPointerId(0);
            int x16 = (int) (motionEvent.getX() + 0.5f);
            this.f201040x0 = x16;
            this.W = x16;
            int y16 = (int) (motionEvent.getY() + 0.5f);
            this.f201043y0 = y16;
            this.f201023p0 = y16;
            EdgeEffect edgeEffect = this.N;
            if (edgeEffect == null || androidx.core.widget.i.a(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                z16 = false;
            } else {
                androidx.core.widget.i.d(this.N, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                z16 = true;
            }
            EdgeEffect edgeEffect2 = this.Q;
            boolean z18 = z16;
            if (edgeEffect2 != null) {
                z18 = z16;
                if (androidx.core.widget.i.a(edgeEffect2) != 0.0f) {
                    z18 = z16;
                    if (!canScrollHorizontally(1)) {
                        androidx.core.widget.i.d(this.Q, 0.0f, motionEvent.getY() / getHeight());
                        z18 = true;
                    }
                }
            }
            EdgeEffect edgeEffect3 = this.P;
            boolean z19 = z18;
            if (edgeEffect3 != null) {
                z19 = z18;
                if (androidx.core.widget.i.a(edgeEffect3) != 0.0f) {
                    z19 = z18;
                    if (!canScrollVertically(-1)) {
                        androidx.core.widget.i.d(this.P, 0.0f, motionEvent.getX() / getWidth());
                        z19 = true;
                    }
                }
            }
            EdgeEffect edgeEffect4 = this.R;
            boolean z26 = z19;
            if (edgeEffect4 != null) {
                z26 = z19;
                if (androidx.core.widget.i.a(edgeEffect4) != 0.0f) {
                    z26 = z19;
                    if (!canScrollVertically(1)) {
                        androidx.core.widget.i.d(this.R, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                        z26 = true;
                    }
                }
            }
            if (z26 || this.T == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                o(1);
            }
            int[] iArr = this.J1;
            iArr[1] = 0;
            iArr[0] = 0;
            int i16 = zB;
            if (zC) {
                i16 = (zB ? 1 : 0) | 2;
            }
            getScrollingChildHelper().j(i16, 0);
        } else if (actionMasked == 1) {
            this.V.clear();
            o(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.U);
            if (iFindPointerIndex < 0) {
                return false;
            }
            int x17 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y17 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.T != 1) {
                int i17 = x17 - this.W;
                int i18 = y17 - this.f201023p0;
                if (zB == 0 || Math.abs(i17) <= this.f201018l1) {
                    z17 = false;
                } else {
                    this.f201040x0 = x17;
                    z17 = true;
                }
                if (zC && Math.abs(i18) > this.f201018l1) {
                    this.f201043y0 = y17;
                    z17 = true;
                }
                if (z17) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            Y();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.U = motionEvent.getPointerId(actionIndex);
            int x18 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f201040x0 = x18;
            this.W = x18;
            int y18 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f201043y0 = y18;
            this.f201023p0 = y18;
        } else if (actionMasked == 6) {
            R(motionEvent);
        }
        return this.T == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Method method = c4.v.f19481b;
        c4.t.a("RV OnLayout");
        r();
        c4.t.b();
        this.A = true;
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        boolean z16;
        if (this.f201031t == null) {
            p(i16, i17);
            return;
        }
        int mode = View.MeasureSpec.getMode(i16);
        int mode2 = View.MeasureSpec.getMode(i17);
        this.f201031t.f201144b.p(i16, i17);
        boolean z17 = false;
        boolean z18 = mode == 1073741824 && mode2 == 1073741824;
        this.N1 = z18;
        if (z18 || this.f201029s == null) {
            return;
        }
        u1 u1Var = this.f201044y1;
        if (u1Var.f201271d == 1) {
            s();
        }
        this.f201031t.A(i16, i17);
        u1Var.f201276i = true;
        t();
        this.f201031t.B(i16, i17);
        e0 e0Var = (e0) this.f201031t;
        if (e0Var.f201153k != 1073741824 && e0Var.f201152j != 1073741824) {
            int iH = e0Var.h();
            int i18 = 0;
            while (true) {
                if (i18 >= iH) {
                    z16 = false;
                    break;
                }
                ViewGroup.LayoutParams layoutParams = e0Var.g(i18).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    z16 = true;
                    break;
                }
                i18++;
            }
            if (z16) {
                z17 = true;
            }
        }
        if (z17) {
            this.f201031t.A(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            u1Var.f201276i = true;
            t();
            this.f201031t.B(i16, i17);
        }
        this.O1 = getMeasuredWidth();
        this.P1 = getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i16, Rect rect) {
        if (L()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i16, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f201015g = savedState;
        super.onRestoreInstanceState(savedState.f6787d);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        LinearLayoutManager$SavedState linearLayoutManager$SavedState;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f201015g;
        if (savedState2 != null) {
            savedState.f201051f = savedState2.f201051f;
        } else {
            g1 g1Var = this.f201031t;
            if (g1Var != null) {
                e0 e0Var = (e0) g1Var;
                LinearLayoutManager$SavedState linearLayoutManager$SavedState2 = e0Var.f201123v;
                if (linearLayoutManager$SavedState2 != null) {
                    linearLayoutManager$SavedState = new LinearLayoutManager$SavedState(linearLayoutManager$SavedState2);
                } else {
                    LinearLayoutManager$SavedState linearLayoutManager$SavedState3 = new LinearLayoutManager$SavedState();
                    if (e0Var.h() > 0) {
                        e0Var.J();
                        boolean z16 = e0Var.f201119r;
                        linearLayoutManager$SavedState3.f201009f = z16;
                        if (z16) {
                            View viewS = e0Var.S();
                            linearLayoutManager$SavedState3.f201008e = e0Var.f201117p.f() - e0Var.f201117p.a(viewS);
                            linearLayoutManager$SavedState3.f201007d = e0Var.o(viewS);
                        } else {
                            View viewT = e0Var.T();
                            linearLayoutManager$SavedState3.f201007d = e0Var.o(viewT);
                            linearLayoutManager$SavedState3.f201008e = e0Var.f201117p.d(viewT) - e0Var.f201117p.i();
                        }
                    } else {
                        linearLayoutManager$SavedState3.f201007d = -1;
                    }
                    linearLayoutManager$SavedState = linearLayoutManager$SavedState3;
                }
                savedState.f201051f = linearLayoutManager$SavedState;
            } else {
                savedState.f201051f = null;
            }
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        if (i16 == i18 && i17 == i19) {
            return;
        }
        this.R = null;
        this.P = null;
        this.Q = null;
        this.N = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:402:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x01ff A[PHI: r0
  0x01ff: PHI (r0v62 int) = (r0v48 int), (r0v66 int) binds: [B:458:0x01e8, B:462:0x01fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x05b4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r27) {
        /*
            Method dump skipped, instructions count: 1470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p(int i16, int i17) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        WeakHashMap weakHashMap = g4.o1.f235921a;
        setMeasuredDimension(g1.d(i16, paddingLeft, g4.x0.e(this)), g1.d(i17, getPaddingTop() + getPaddingBottom(), g4.x0.d(this)));
    }

    public void q(View view) {
        y1 y1VarK = K(view);
        u0 u0Var = this.f201029s;
        if (u0Var != null && y1VarK != null) {
            u0Var.getClass();
        }
        List list = this.H;
        if (list != null) {
            for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
                ((h1) ((ArrayList) this.H).get(size)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:334:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x025b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r() {
        /*
            Method dump skipped, instructions count: 904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.r():void");
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z16) {
        y1 y1VarK = K(view);
        if (y1VarK != null) {
            if (y1VarK.u()) {
                y1VarK.f201334p &= -257;
            } else if (!y1VarK.y()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + y1VarK + B());
            }
        } else if (R1) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + B());
        }
        view.clearAnimation();
        q(view);
        super.removeDetachedView(view, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        t1 t1Var = this.f201031t.f201147e;
        boolean z16 = true;
        if (!(t1Var != null && t1Var.f201262e) && !L()) {
            z16 = false;
        }
        if (!z16 && view2 != null) {
            X(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z16) {
        this.f201031t.getClass();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        ArrayList arrayList = this.f201037w;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((j1) arrayList.get(i16)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z16);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.B != 0 || this.D) {
            this.C = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s() {
        /*
            Method dump skipped, instructions count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.s():void");
    }

    @Override // android.view.View
    public void scrollBy(int i16, int i17) {
        g1 g1Var = this.f201031t;
        if (g1Var == null || this.D) {
            return;
        }
        boolean zB = g1Var.b();
        boolean zC = this.f201031t.c();
        if (zB || zC) {
            if (!zB) {
                i16 = 0;
            }
            if (!zC) {
                i17 = 0;
            }
            Z(i16, i17, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i16, int i17) {
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (L()) {
            int iA = accessibilityEvent != null ? h4.b.a(accessibilityEvent) : 0;
            this.F |= iA != 0 ? iA : 0;
            i = 1;
        }
        if (i != 0) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(a2 a2Var) {
        this.F1 = a2Var;
        g4.o1.l(this, a2Var);
    }

    public void setAdapter(u0 u0Var) {
        setLayoutFrozen(false);
        u0 u0Var2 = this.f201029s;
        p1 p1Var = this.f201013e;
        if (u0Var2 != null) {
            u0Var2.f201266a.unregisterObserver(p1Var);
            this.f201029s.getClass();
        }
        b1 b1Var = this.S;
        if (b1Var != null) {
            b1Var.e();
        }
        g1 g1Var = this.f201031t;
        n1 n1Var = this.f201014f;
        if (g1Var != null) {
            g1Var.v(n1Var);
            this.f201031t.w(n1Var);
        }
        n1Var.f201210a.clear();
        n1Var.e();
        c cVar = this.f201016h;
        cVar.l(cVar.f201091b);
        cVar.l(cVar.f201092c);
        cVar.f201095f = 0;
        u0 u0Var3 = this.f201029s;
        this.f201029s = u0Var;
        if (u0Var != null) {
            u0Var.f201266a.registerObserver(p1Var);
        }
        u0 u0Var4 = this.f201029s;
        n1Var.f201210a.clear();
        n1Var.e();
        n1Var.d(u0Var3, true);
        m1 m1VarB = n1Var.b();
        if (u0Var3 != null) {
            m1VarB.f201203b--;
        }
        if (m1VarB.f201203b == 0) {
            int i16 = 0;
            while (true) {
                SparseArray sparseArray = m1VarB.f201202a;
                if (i16 >= sparseArray.size()) {
                    break;
                }
                l1 l1Var = (l1) sparseArray.valueAt(i16);
                Iterator it = l1Var.f201190a.iterator();
                while (it.hasNext()) {
                    l4.a.a(((y1) it.next()).f201325d);
                }
                l1Var.f201190a.clear();
                i16++;
            }
        }
        if (u0Var4 != null) {
            m1VarB.f201203b++;
        }
        n1Var.c();
        this.f201044y1.f201273f = true;
        T(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(x0 x0Var) {
        if (x0Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z16) {
        if (z16 != this.f201020n) {
            this.R = null;
            this.P = null;
            this.Q = null;
            this.N = null;
        }
        this.f201020n = z16;
        super.setClipToPadding(z16);
        if (this.A) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(y0 y0Var) {
        y0Var.getClass();
        this.M = y0Var;
        this.R = null;
        this.P = null;
        this.Q = null;
        this.N = null;
    }

    public void setHasFixedSize(boolean z16) {
        this.f201045z = z16;
    }

    public void setItemAnimator(b1 b1Var) {
        b1 b1Var2 = this.S;
        if (b1Var2 != null) {
            b1Var2.e();
            this.S.f201083a = null;
        }
        this.S = b1Var;
        if (b1Var != null) {
            b1Var.f201083a = this.D1;
        }
    }

    public void setItemViewCacheSize(int i16) {
        n1 n1Var = this.f201014f;
        n1Var.f201214e = i16;
        n1Var.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z16) {
        suppressLayout(z16);
    }

    public void setLayoutManager(g1 g1Var) {
        e eVar;
        RecyclerView recyclerView;
        t1 t1Var;
        if (g1Var == this.f201031t) {
            return;
        }
        int i16 = 0;
        setScrollState(0);
        x1 x1Var = this.f201036v1;
        x1Var.f201318m.removeCallbacks(x1Var);
        x1Var.f201314f.abortAnimation();
        g1 g1Var2 = this.f201031t;
        if (g1Var2 != null && (t1Var = g1Var2.f201147e) != null) {
            t1Var.c();
        }
        g1 g1Var3 = this.f201031t;
        n1 n1Var = this.f201014f;
        if (g1Var3 != null) {
            b1 b1Var = this.S;
            if (b1Var != null) {
                b1Var.e();
            }
            this.f201031t.v(n1Var);
            this.f201031t.w(n1Var);
            n1Var.f201210a.clear();
            n1Var.e();
            if (this.f201042y) {
                this.f201031t.getClass();
            }
            this.f201031t.C(null);
            this.f201031t = null;
        } else {
            n1Var.f201210a.clear();
            n1Var.e();
        }
        f fVar = this.f201017i;
        fVar.f201130b.g();
        ArrayList arrayList = (ArrayList) fVar.f201131c;
        int size = arrayList.size();
        while (true) {
            size--;
            eVar = fVar.f201129a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            r0 r0Var = (r0) eVar;
            r0Var.getClass();
            y1 y1VarK = K(view);
            if (y1VarK != null) {
                int i17 = y1VarK.f201340v;
                RecyclerView recyclerView2 = r0Var.f201245a;
                if (recyclerView2.L()) {
                    y1VarK.f201341w = i17;
                    ((ArrayList) recyclerView2.L1).add(y1VarK);
                } else {
                    WeakHashMap weakHashMap = g4.o1.f235921a;
                    g4.x0.s(y1VarK.f201325d, i17);
                }
                y1VarK.f201340v = 0;
            }
            arrayList.remove(size);
        }
        r0 r0Var2 = (r0) eVar;
        int iA = r0Var2.a();
        while (true) {
            recyclerView = r0Var2.f201245a;
            if (i16 >= iA) {
                break;
            }
            View childAt = recyclerView.getChildAt(i16);
            recyclerView.q(childAt);
            childAt.clearAnimation();
            i16++;
        }
        recyclerView.removeAllViews();
        this.f201031t = g1Var;
        if (g1Var != null) {
            if (g1Var.f201144b != null) {
                throw new IllegalArgumentException("LayoutManager " + g1Var + " is already attached to a RecyclerView:" + g1Var.f201144b.B());
            }
            g1Var.C(this);
            if (this.f201042y) {
                this.f201031t.getClass();
            }
        }
        n1Var.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z16) {
        getScrollingChildHelper().i(z16);
    }

    public void setOnFlingListener(i1 i1Var) {
        this.f201024p1 = i1Var;
    }

    @Deprecated
    public void setOnScrollListener(k1 k1Var) {
        this.f201046z1 = k1Var;
    }

    public void setPreserveFocusAfterLayout(boolean z16) {
        this.f201034u1 = z16;
    }

    public void setRecycledViewPool(m1 m1Var) {
        n1 n1Var = this.f201014f;
        RecyclerView recyclerView = n1Var.f201217h;
        n1Var.d(recyclerView.f201029s, false);
        if (n1Var.f201216g != null) {
            r2.f201203b--;
        }
        n1Var.f201216g = m1Var;
        if (m1Var != null && recyclerView.getAdapter() != null) {
            n1Var.f201216g.f201203b++;
        }
        n1Var.c();
    }

    @Deprecated
    public void setRecyclerListener(o1 o1Var) {
    }

    public void setScrollState(int i16) {
        t1 t1Var;
        if (i16 == this.T) {
            return;
        }
        if (S1) {
            new Exception();
        }
        this.T = i16;
        if (i16 != 2) {
            x1 x1Var = this.f201036v1;
            x1Var.f201318m.removeCallbacks(x1Var);
            x1Var.f201314f.abortAnimation();
            g1 g1Var = this.f201031t;
            if (g1Var != null && (t1Var = g1Var.f201147e) != null) {
                t1Var.c();
            }
        }
        k1 k1Var = this.f201046z1;
        if (k1Var != null) {
            k1Var.a(this, i16);
        }
        List list = this.A1;
        if (list == null) {
            return;
        }
        int size = ((ArrayList) list).size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((k1) ((ArrayList) this.A1).get(size)).a(this, i16);
            }
        }
    }

    public void setScrollingTouchSlop(int i16) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i16 != 1) {
            this.f201018l1 = viewConfiguration.getScaledTouchSlop();
        } else {
            this.f201018l1 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(w1 w1Var) {
        this.f201014f.getClass();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i16) {
        return getScrollingChildHelper().j(i16, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().k(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z16) {
        t1 t1Var;
        if (z16 != this.D) {
            i("Do not suppressLayout in layout or scroll");
            if (!z16) {
                this.D = false;
                if (this.C && this.f201031t != null && this.f201029s != null) {
                    requestLayout();
                }
                this.C = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.D = true;
            this.E = true;
            setScrollState(0);
            x1 x1Var = this.f201036v1;
            x1Var.f201318m.removeCallbacks(x1Var);
            x1Var.f201314f.abortAnimation();
            g1 g1Var = this.f201031t;
            if (g1Var == null || (t1Var = g1Var.f201147e) == null) {
                return;
            }
            t1Var.c();
        }
    }

    public final void t() {
        f0();
        P();
        u1 u1Var = this.f201044y1;
        u1Var.a(6);
        this.f201016h.c();
        u1Var.f201272e = this.f201029s.a();
        u1Var.f201270c = 0;
        if (this.f201015g != null) {
            u0 u0Var = this.f201029s;
            int iOrdinal = u0Var.f201267b.ordinal();
            if (iOrdinal == 1 ? u0Var.a() > 0 : iOrdinal != 2) {
                Parcelable parcelable = this.f201015g.f201051f;
                if (parcelable != null) {
                    e0 e0Var = (e0) this.f201031t;
                    e0Var.getClass();
                    if (parcelable instanceof LinearLayoutManager$SavedState) {
                        LinearLayoutManager$SavedState linearLayoutManager$SavedState = (LinearLayoutManager$SavedState) parcelable;
                        e0Var.f201123v = linearLayoutManager$SavedState;
                        if (e0Var.f201121t != -1) {
                            linearLayoutManager$SavedState.f201007d = -1;
                        }
                        RecyclerView recyclerView = e0Var.f201144b;
                        if (recyclerView != null) {
                            recyclerView.requestLayout();
                        }
                    }
                }
                this.f201015g = null;
            }
        }
        u1Var.f201274g = false;
        this.f201031t.u(this.f201014f, u1Var);
        u1Var.f201273f = false;
        u1Var.f201277j = u1Var.f201277j && this.S != null;
        u1Var.f201271d = 4;
        Q(true);
        g0(false);
    }

    public boolean u(int i16, int i17, int[] iArr, int[] iArr2, int i18) {
        return getScrollingChildHelper().d(i16, i17, iArr, iArr2, i18);
    }

    public final void v(int i16, int i17, int i18, int i19, int[] iArr, int i26, int[] iArr2) {
        getScrollingChildHelper().f(i16, i17, i18, i19, iArr, i26, iArr2);
    }

    public void w(int i16, int i17) {
        this.L++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i16, scrollY - i17);
        k1 k1Var = this.f201046z1;
        if (k1Var != null) {
            k1Var.b(this, i16, i17);
        }
        List list = this.A1;
        if (list != null) {
            for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
                ((k1) ((ArrayList) this.A1).get(size)).b(this, i16, i17);
            }
        }
        this.L--;
    }

    public void x() {
        if (this.R != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.M.a(this, 3);
        this.R = edgeEffectA;
        if (this.f201020n) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void y() {
        if (this.N != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.M.a(this, 0);
        this.N = edgeEffectA;
        if (this.f201020n) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void z() {
        if (this.Q != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.M.a(this, 2);
        this.Q = edgeEffectA;
        if (this.f201020n) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i16) throws NoSuchMethodException, SecurityException {
        float fA;
        TypedArray typedArray;
        int i17;
        char c16;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i16);
        this.f201013e = new p1(this);
        this.f201014f = new n1(this);
        this.f201019m = new l2();
        this.f201021o = new n0(this);
        this.f201022p = new Rect();
        this.f201025q = new Rect();
        this.f201027r = new RectF();
        this.f201033u = new ArrayList();
        this.f201035v = new ArrayList();
        this.f201037w = new ArrayList();
        this.B = 0;
        this.I = false;
        this.f201011J = false;
        this.K = 0;
        this.L = 0;
        this.M = f201010a2;
        this.S = new q();
        this.T = 0;
        this.U = -1;
        this.f201030s1 = Float.MIN_VALUE;
        this.f201032t1 = Float.MIN_VALUE;
        this.f201034u1 = true;
        this.f201036v1 = new x1(this);
        this.f201041x1 = X1 ? new x() : null;
        this.f201044y1 = new u1();
        this.B1 = false;
        this.C1 = false;
        c1 c1Var = new c1(this);
        this.D1 = c1Var;
        this.E1 = false;
        this.G1 = new int[2];
        this.I1 = new int[2];
        this.J1 = new int[2];
        this.K1 = new int[2];
        this.L1 = new ArrayList();
        this.M1 = new o0(this);
        this.O1 = 0;
        this.P1 = 0;
        this.Q1 = new q0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f201018l1 = viewConfiguration.getScaledTouchSlop();
        int i18 = Build.VERSION.SDK_INT;
        if (i18 >= 26) {
            Method method = g4.r1.f235940a;
            fA = g4.p1.a(viewConfiguration);
        } else {
            fA = g4.r1.a(viewConfiguration, context);
        }
        this.f201030s1 = fA;
        this.f201032t1 = i18 >= 26 ? g4.p1.b(viewConfiguration) : g4.r1.a(viewConfiguration, context);
        this.f201026q1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f201028r1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f201012d = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.S.f201083a = c1Var;
        this.f201016h = new c(new s0(this));
        this.f201017i = new f(new r0(this));
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if ((i18 >= 26 ? g4.g1.c(this) : 0) == 0 && i18 >= 26) {
            g4.g1.m(this, 8);
        }
        if (g4.x0.c(this) == 0) {
            g4.x0.s(this, 1);
        }
        this.G = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new a2(this));
        int[] iArr = pa5.a.f326218a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i16, 0);
        if (i18 >= 29) {
            typedArray = typedArrayObtainStyledAttributes;
            g4.i1.d(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i16, 0);
        } else {
            typedArray = typedArrayObtainStyledAttributes;
        }
        String string = typedArray.getString(8);
        if (typedArray.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f201020n = typedArray.getBoolean(1, true);
        if (typedArray.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArray.getDrawable(6);
            Drawable drawable = typedArray.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArray.getDrawable(4);
            Drawable drawable2 = typedArray.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + B());
            }
            Resources resources = getContext().getResources();
            i17 = 4;
            c16 = 2;
            new v(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.tencent.mm.R.dimen.x2), resources.getDimensionPixelSize(com.tencent.mm.R.dimen.x4), resources.getDimensionPixelOffset(com.tencent.mm.R.dimen.x3));
        } else {
            i17 = 4;
            c16 = 2;
        }
        typedArray.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(strTrim, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(g1.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(Y1);
                        objArr = new Object[i17];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[c16] = Integer.valueOf(i16);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e16) {
                        try {
                            constructor = clsAsSubclass.getConstructor(new Class[0]);
                            objArr = null;
                        } catch (NoSuchMethodException e17) {
                            e17.initCause(e16);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strTrim, e17);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((g1) constructor.newInstance(objArr));
                } catch (ClassCastException e18) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strTrim, e18);
                } catch (ClassNotFoundException e19) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strTrim, e19);
                } catch (IllegalAccessException e26) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strTrim, e26);
                } catch (InstantiationException e27) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e27);
                } catch (InvocationTargetException e28) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e28);
                }
            }
        }
        int[] iArr2 = T1;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i16, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            g4.i1.d(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i16, 0);
        }
        boolean z16 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z16);
        setTag(com.tencent.mm.R.id.hgw, Boolean.TRUE);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public y1 f201047a;

        /* renamed from: b */
        public final Rect f201048b;

        /* renamed from: c */
        public boolean f201049c;

        /* renamed from: d */
        public boolean f201050d;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f201048b = new Rect();
            this.f201049c = true;
            this.f201050d = false;
        }

        public int a() {
            return this.f201047a.g();
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f201048b = new Rect();
            this.f201049c = true;
            this.f201050d = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f201048b = new Rect();
            this.f201049c = true;
            this.f201050d = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f201048b = new Rect();
            this.f201049c = true;
            this.f201050d = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.f201048b = new Rect();
            this.f201049c = true;
            this.f201050d = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        g1 g1Var = this.f201031t;
        if (g1Var != null) {
            g1Var.getClass();
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new LayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + B());
    }
}
