package androidx.recyclerview.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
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
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class RecyclerView extends ViewGroup implements g4.r0, g4.g0 {
    public static final int[] Q1 = {R.attr.nestedScrollingEnabled};
    public static final int[] R1 = {R.attr.clipToPadding};
    public static final Class[] S1;
    public static final Interpolator T1;
    public int A;
    public List A1;
    public boolean B;
    public boolean B1;
    public boolean C;
    public boolean C1;
    public boolean D;
    public final i2 D1;
    public int E;
    public boolean E1;
    public boolean F;
    public j3 F1;
    public final AccessibilityManager G;
    public f2 G1;
    public List H;
    public final int[] H1;
    public boolean I;
    public g4.i0 I1;

    /* renamed from: J */
    public boolean f7561J;
    public final int[] J1;
    public int K;
    public final int[] K1;
    public int L;
    public final int[] L1;
    public g2 M;
    public final int[] M1;
    public EdgeEffect N;
    public final List N1;
    public final Runnable O1;
    public EdgeEffect P;
    public final z3 P1;
    public EdgeEffect Q;
    public EdgeEffect R;
    public k2 S;
    public int T;
    public int U;
    public VelocityTracker V;
    public int W;

    /* renamed from: d */
    public final y2 f7562d;

    /* renamed from: e */
    public final w2 f7563e;

    /* renamed from: f */
    public SavedState f7564f;

    /* renamed from: g */
    public c f7565g;

    /* renamed from: h */
    public o f7566h;

    /* renamed from: i */
    public final a4 f7567i;

    /* renamed from: l1 */
    public int f7568l1;

    /* renamed from: m */
    public boolean f7569m;

    /* renamed from: n */
    public final Runnable f7570n;

    /* renamed from: o */
    public final Rect f7571o;

    /* renamed from: p */
    public final Rect f7572p;

    /* renamed from: p0 */
    public int f7573p0;

    /* renamed from: p1 */
    public r2 f7574p1;

    /* renamed from: q */
    public final RectF f7575q;

    /* renamed from: q1 */
    public final int f7576q1;

    /* renamed from: r */
    public c2 f7577r;

    /* renamed from: r1 */
    public final int f7578r1;

    /* renamed from: s */
    public LayoutManager f7579s;

    /* renamed from: s1 */
    public final float f7580s1;

    /* renamed from: t */
    public x2 f7581t;

    /* renamed from: t1 */
    public final float f7582t1;

    /* renamed from: u */
    public final ArrayList f7583u;

    /* renamed from: u1 */
    public boolean f7584u1;

    /* renamed from: v */
    public final ArrayList f7585v;

    /* renamed from: v1 */
    public final g3 f7586v1;

    /* renamed from: w */
    public s2 f7587w;

    /* renamed from: w1 */
    public r0 f7588w1;

    /* renamed from: x */
    public boolean f7589x;

    /* renamed from: x0 */
    public int f7590x0;

    /* renamed from: x1 */
    public final p0 f7591x1;

    /* renamed from: y */
    public boolean f7592y;

    /* renamed from: y0 */
    public int f7593y0;

    /* renamed from: y1 */
    public final e3 f7594y1;

    /* renamed from: z */
    public boolean f7595z;

    /* renamed from: z1 */
    public t2 f7596z1;

    public static abstract class LayoutManager {
        boolean mAutoMeasure;
        o mChildHelper;
        private int mHeight;
        private int mHeightMode;
        x3 mHorizontalBoundCheck;
        private final w3 mHorizontalBoundCheckCallback;
        boolean mIsAttachedToWindow;
        private boolean mItemPrefetchEnabled;
        private boolean mMeasurementCacheEnabled;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        boolean mRequestedSimpleAnimations;
        d3 mSmoothScroller;
        x3 mVerticalBoundCheck;
        private final w3 mVerticalBoundCheckCallback;
        private int mWidth;
        private int mWidthMode;

        public LayoutManager() {
            n2 n2Var = new n2(this);
            this.mHorizontalBoundCheckCallback = n2Var;
            o2 o2Var = new o2(this);
            this.mVerticalBoundCheckCallback = o2Var;
            this.mHorizontalBoundCheck = new x3(n2Var);
            this.mVerticalBoundCheck = new x3(o2Var);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mAutoMeasure = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        private void addViewInt(View view, int i16, boolean z16) {
            h3 h3VarW0 = RecyclerView.w0(view);
            if (z16 || h3VarW0.isRemoved()) {
                t0.b bVar = this.mRecyclerView.f7567i.f7641a;
                y3 y3VarA = (y3) bVar.getOrDefault(h3VarW0, null);
                if (y3VarA == null) {
                    y3VarA = y3.a();
                    bVar.put(h3VarW0, y3VarA);
                }
                y3VarA.f7982a |= 1;
            } else {
                this.mRecyclerView.f7567i.c(h3VarW0);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (h3VarW0.wasReturnedFromScrap() || h3VarW0.isScrap()) {
                if (h3VarW0.isScrap()) {
                    h3VarW0.unScrap();
                } else {
                    h3VarW0.clearReturnedFromScrapFlag();
                }
                this.mChildHelper.b(view, i16, view.getLayoutParams(), false);
            } else if (view.getParent() == this.mRecyclerView) {
                int iJ = this.mChildHelper.j(view);
                if (i16 == -1) {
                    i16 = this.mChildHelper.e();
                }
                if (iJ == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(view) + this.mRecyclerView.h0());
                }
                if (iJ != i16) {
                    this.mRecyclerView.f7579s.moveView(iJ, i16);
                }
            } else {
                this.mChildHelper.a(view, i16, false);
                layoutParams.f7599f = true;
                d3 d3Var = this.mSmoothScroller;
                if (d3Var != null && d3Var.f7688e && d3Var.f7685b.u0(view) == d3Var.f7684a) {
                    d3Var.f7689f = view;
                }
            }
            if (layoutParams.f7600g) {
                h3VarW0.itemView.invalidate();
                layoutParams.f7600g = false;
            }
        }

        public static int chooseSize(int i16, int i17, int i18) {
            int mode = View.MeasureSpec.getMode(i16);
            int size = View.MeasureSpec.getSize(i16);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i17, i18) : size : Math.min(size, Math.max(i17, i18));
        }

        private void detachViewInternal(int i16, View view) {
            this.mChildHelper.c(i16);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x000d  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0011 A[PHI: r3
  0x0011: PHI (r3v3 int) = (r3v0 int), (r3v2 int), (r3v0 int) binds: [B:24:0x000f, B:28:0x0016, B:21:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
        @java.lang.Deprecated
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
            /*
                int r1 = r1 - r2
                r2 = 0
                int r1 = java.lang.Math.max(r2, r1)
                r0 = 1073741824(0x40000000, float:2.0)
                if (r4 == 0) goto Lf
                if (r3 < 0) goto Ld
                goto L11
            Ld:
                r3 = r2
                goto L1e
            Lf:
                if (r3 < 0) goto L13
            L11:
                r2 = r0
                goto L1e
            L13:
                r4 = -1
                if (r3 != r4) goto L18
                r3 = r1
                goto L11
            L18:
                r4 = -2
                if (r3 != r4) goto Ld
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1
            L1e:
                int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.LayoutManager.getChildMeasureSpec(int, int, int, boolean):int");
        }

        private int[] getChildRectangleOnScreenScrollAmount(RecyclerView recyclerView, View view, Rect rect, boolean z16) {
            int[] iArr = new int[2];
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i16 = left - paddingLeft;
            int iMin = Math.min(0, i16);
            int i17 = top - paddingTop;
            int iMin2 = Math.min(0, i17);
            int i18 = iWidth - width;
            int iMax = Math.max(0, i18);
            int iMax2 = Math.max(0, iHeight - height);
            if (getLayoutDirection() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i16, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i18);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i17, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            return iArr;
        }

        public static q2 getProperties(Context context, AttributeSet attributeSet, int i16, int i17) {
            q2 q2Var = new q2();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d5.a.f208169a, i16, i17);
            q2Var.f7881a = typedArrayObtainStyledAttributes.getInt(0, 1);
            q2Var.f7882b = typedArrayObtainStyledAttributes.getInt(9, 1);
            q2Var.f7883c = typedArrayObtainStyledAttributes.getBoolean(8, false);
            q2Var.f7884d = typedArrayObtainStyledAttributes.getBoolean(10, false);
            typedArrayObtainStyledAttributes.recycle();
            return q2Var;
        }

        private boolean isFocusedChildVisibleAfterScrolling(RecyclerView recyclerView, int i16, int i17) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            Rect rect = this.mRecyclerView.f7571o;
            getDecoratedBoundsWithMargins(focusedChild, rect);
            return rect.left - i16 < width && rect.right - i16 > paddingLeft && rect.top - i17 < height && rect.bottom - i17 > paddingTop;
        }

        private static boolean isMeasurementUpToDate(int i16, int i17, int i18) {
            int mode = View.MeasureSpec.getMode(i17);
            int size = View.MeasureSpec.getSize(i17);
            if (i18 > 0 && i16 != i18) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i16;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i16;
            }
            return true;
        }

        private void scrapOrRecycleView(w2 w2Var, int i16, View view) {
            h3 h3VarW0 = RecyclerView.w0(view);
            if (h3VarW0.shouldIgnore()) {
                return;
            }
            if (h3VarW0.isInvalid() && !h3VarW0.isRemoved() && !this.mRecyclerView.f7577r.hasStableIds()) {
                removeViewAt(i16);
                w2Var.j(h3VarW0);
            } else {
                detachViewAt(i16);
                w2Var.k(view);
                this.mRecyclerView.f7567i.c(h3VarW0);
            }
        }

        public void addDisappearingView(View view) {
            addDisappearingView(view, -1);
        }

        public void addView(View view) {
            addView(view, -1);
        }

        public void assertInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || recyclerView.D0()) {
                return;
            }
            if (str == null) {
                throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + recyclerView.h0());
            }
            throw new IllegalStateException(str + recyclerView.h0());
        }

        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.Q(str);
            }
        }

        public void attachView(View view, int i16, LayoutParams layoutParams) {
            h3 h3VarW0 = RecyclerView.w0(view);
            if (h3VarW0.isRemoved()) {
                t0.b bVar = this.mRecyclerView.f7567i.f7641a;
                y3 y3VarA = (y3) bVar.getOrDefault(h3VarW0, null);
                if (y3VarA == null) {
                    y3VarA = y3.a();
                    bVar.put(h3VarW0, y3VarA);
                }
                y3VarA.f7982a |= 1;
            } else {
                this.mRecyclerView.f7567i.c(h3VarW0);
            }
            this.mChildHelper.b(view, i16, layoutParams, h3VarW0.isRemoved());
        }

        public void calculateItemDecorationsForChild(View view, Rect rect) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.z0(view));
            }
        }

        /* renamed from: canScrollHorizontally */
        public boolean getF92972n() {
            return false;
        }

        /* renamed from: canScrollVertically */
        public boolean getF116385r() {
            return false;
        }

        public boolean checkLayoutParams(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        public void collectAdjacentPrefetchPositions(int i16, int i17, e3 e3Var, p2 p2Var) {
        }

        public void collectInitialPrefetchPositions(int i16, p2 p2Var) {
        }

        public int computeHorizontalScrollExtent(e3 e3Var) {
            return 0;
        }

        public int computeHorizontalScrollOffset(e3 e3Var) {
            return 0;
        }

        public int computeHorizontalScrollRange(e3 e3Var) {
            return 0;
        }

        public int computeVerticalScrollExtent(e3 e3Var) {
            return 0;
        }

        public int computeVerticalScrollOffset(e3 e3Var) {
            return 0;
        }

        public int computeVerticalScrollRange(e3 e3Var) {
            return 0;
        }

        public void detachAndScrapAttachedViews(w2 w2Var) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                scrapOrRecycleView(w2Var, childCount, getChildAt(childCount));
            }
        }

        public void detachAndScrapView(View view, w2 w2Var) {
            scrapOrRecycleView(w2Var, this.mChildHelper.j(view), view);
        }

        public void detachAndScrapViewAt(int i16, w2 w2Var) {
            scrapOrRecycleView(w2Var, i16, getChildAt(i16));
        }

        public void detachView(View view) {
            int iJ = this.mChildHelper.j(view);
            if (iJ >= 0) {
                detachViewInternal(iJ, view);
            }
        }

        public void detachViewAt(int i16) {
            detachViewInternal(i16, getChildAt(i16));
        }

        public void dispatchAttachedToWindow(RecyclerView recyclerView) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(recyclerView);
        }

        public void dispatchDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(recyclerView, w2Var);
        }

        public void endAnimation(View view) {
            k2 k2Var = this.mRecyclerView.S;
            if (k2Var != null) {
                k2Var.j(RecyclerView.w0(view));
            }
        }

        public View findContainingItemView(View view) {
            View viewK0;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (viewK0 = recyclerView.k0(view)) == null || this.mChildHelper.k(viewK0)) {
                return null;
            }
            return viewK0;
        }

        public View findViewByPosition(int i16) {
            int childCount = getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = getChildAt(i17);
                h3 h3VarW0 = RecyclerView.w0(childAt);
                if (h3VarW0 != null && h3VarW0.getLayoutPosition() == i16 && !h3VarW0.shouldIgnore() && (this.mRecyclerView.f7594y1.f7703g || !h3VarW0.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        public abstract LayoutParams generateDefaultLayoutParams();

        public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        public int getBaseline() {
            return -1;
        }

        public int getBottomDecorationHeight(View view) {
            return ((LayoutParams) view.getLayoutParams()).f7598e.bottom;
        }

        public View getChildAt(int i16) {
            o oVar = this.mChildHelper;
            if (oVar != null) {
                return oVar.d(i16);
            }
            return null;
        }

        public int getChildCount() {
            o oVar = this.mChildHelper;
            if (oVar != null) {
                return oVar.e();
            }
            return 0;
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.f7569m;
        }

        public int getColumnCountForAccessibility(w2 w2Var, e3 e3Var) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || recyclerView.f7577r == null || !getF92972n()) {
                return 1;
            }
            return this.mRecyclerView.f7577r.getItemCount();
        }

        public int getDecoratedBottom(View view) {
            return view.getBottom() + getBottomDecorationHeight(view);
        }

        public void getDecoratedBoundsWithMargins(View view, Rect rect) {
            RecyclerView.y0(view, rect);
        }

        public int getDecoratedLeft(View view) {
            return view.getLeft() - getLeftDecorationWidth(view);
        }

        public int getDecoratedMeasuredHeight(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f7598e;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int getDecoratedMeasuredWidth(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f7598e;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int getDecoratedRight(View view) {
            return view.getRight() + getRightDecorationWidth(view);
        }

        public int getDecoratedTop(View view) {
            return view.getTop() - getTopDecorationHeight(view);
        }

        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.k(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getItemCount() {
            RecyclerView recyclerView = this.mRecyclerView;
            c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public int getItemViewType(View view) {
            return RecyclerView.w0(view).getItemViewType();
        }

        public int getLayoutDirection() {
            RecyclerView recyclerView = this.mRecyclerView;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            return g4.y0.d(recyclerView);
        }

        public int getLeftDecorationWidth(View view) {
            return ((LayoutParams) view.getLayoutParams()).f7598e.left;
        }

        public int getMinimumHeight() {
            RecyclerView recyclerView = this.mRecyclerView;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            return g4.x0.d(recyclerView);
        }

        public int getMinimumWidth() {
            RecyclerView recyclerView = this.mRecyclerView;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            return g4.x0.e(recyclerView);
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                return 0;
            }
            WeakHashMap weakHashMap = g4.o1.f235921a;
            return g4.y0.e(recyclerView);
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                return 0;
            }
            WeakHashMap weakHashMap = g4.o1.f235921a;
            return g4.y0.f(recyclerView);
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getPosition(View view) {
            return ((LayoutParams) view.getLayoutParams()).b();
        }

        public int getRightDecorationWidth(View view) {
            return ((LayoutParams) view.getLayoutParams()).f7598e.right;
        }

        public int getRowCountForAccessibility(w2 w2Var, e3 e3Var) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || recyclerView.f7577r == null || !getF116385r()) {
                return 1;
            }
            return this.mRecyclerView.f7577r.getItemCount();
        }

        public int getSelectionModeForAccessibility(w2 w2Var, e3 e3Var) {
            return 0;
        }

        public int getTopDecorationHeight(View view) {
            return ((LayoutParams) view.getLayoutParams()).f7598e.top;
        }

        public void getTransformedBoundingBox(View view, boolean z16, Rect rect) {
            Matrix matrix;
            if (z16) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).f7598e;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.mRecyclerView.f7575q;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        public boolean hasFlexibleChildInBothOrientations() {
            int childCount = getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i16).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean hasFocus() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public void ignoreView(View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.mRecyclerView;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.h0());
            }
            h3 h3VarW0 = RecyclerView.w0(view);
            h3VarW0.addFlags(128);
            this.mRecyclerView.f7567i.d(h3VarW0);
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public boolean isAutoMeasureEnabled() {
            return this.mAutoMeasure;
        }

        public boolean isFocused() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.isFocused();
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        public boolean isLayoutHierarchical(w2 w2Var, e3 e3Var) {
            return false;
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public boolean isSmoothScrolling() {
            d3 d3Var = this.mSmoothScroller;
            return d3Var != null && d3Var.f7688e;
        }

        public boolean isViewPartiallyVisible(View view, boolean z16, boolean z17) {
            boolean z18 = this.mHorizontalBoundCheck.b(view, 24579) && this.mVerticalBoundCheck.b(view, 24579);
            return z16 ? z18 : !z18;
        }

        public void layoutDecorated(View view, int i16, int i17, int i18, int i19) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f7598e;
            view.layout(i16 + rect.left, i17 + rect.top, i18 - rect.right, i19 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(View view, int i16, int i17, int i18, int i19) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.f7598e;
            view.layout(i16 + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i17 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i18 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i19 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        public void measureChild(View view, int i16, int i17) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rectZ0 = this.mRecyclerView.z0(view);
            int i18 = i16 + rectZ0.left + rectZ0.right;
            int i19 = i17 + rectZ0.top + rectZ0.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i18, ((ViewGroup.MarginLayoutParams) layoutParams).width, getF92972n());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i19, ((ViewGroup.MarginLayoutParams) layoutParams).height, getF116385r());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, layoutParams)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void measureChildWithMargins(View view, int i16, int i17) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rectZ0 = this.mRecyclerView.z0(view);
            int i18 = i16 + rectZ0.left + rectZ0.right;
            int i19 = i17 + rectZ0.top + rectZ0.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i18, ((ViewGroup.MarginLayoutParams) layoutParams).width, getF92972n());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i19, ((ViewGroup.MarginLayoutParams) layoutParams).height, getF116385r());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, layoutParams)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void moveView(int i16, int i17) {
            View childAt = getChildAt(i16);
            if (childAt != null) {
                detachViewAt(i16);
                attachView(childAt, i17);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i16 + this.mRecyclerView.toString());
            }
        }

        public void offsetChildrenHorizontal(int i16) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                int iE = recyclerView.f7566h.e();
                for (int i17 = 0; i17 < iE; i17++) {
                    recyclerView.f7566h.d(i17).offsetLeftAndRight(i16);
                }
            }
        }

        public void offsetChildrenVertical(int i16) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                int iE = recyclerView.f7566h.e();
                for (int i17 = 0; i17 < iE; i17++) {
                    recyclerView.f7566h.d(i17).offsetTopAndBottom(i16);
                }
            }
        }

        public void onAdapterChanged(c2 c2Var, c2 c2Var2) {
        }

        public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i16, int i17) {
            return false;
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        public View onFocusSearchFailed(View view, int i16, w2 w2Var, e3 e3Var) {
            return null;
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityEvent(recyclerView.f7563e, recyclerView.f7594y1, accessibilityEvent);
        }

        public void onInitializeAccessibilityNodeInfo(h4.l lVar) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfo(recyclerView.f7563e, recyclerView.f7594y1, lVar);
        }

        public void onInitializeAccessibilityNodeInfoForItem(View view, h4.l lVar) {
            h3 h3VarW0 = RecyclerView.w0(view);
            if (h3VarW0 == null || h3VarW0.isRemoved() || this.mChildHelper.k(h3VarW0.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.f7563e, recyclerView.f7594y1, view, lVar);
        }

        public View onInterceptFocusSearch(View view, int i16) {
            return null;
        }

        public void onItemsAdded(RecyclerView recyclerView, int i16, int i17) {
        }

        public void onItemsChanged(RecyclerView recyclerView) {
        }

        public void onItemsMoved(RecyclerView recyclerView, int i16, int i17, int i18) {
        }

        public void onItemsRemoved(RecyclerView recyclerView, int i16, int i17) {
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17) {
        }

        public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        }

        public void onLayoutCompleted(e3 e3Var) {
        }

        public void onMeasure(w2 w2Var, e3 e3Var, int i16, int i17) {
            this.mRecyclerView.V(i16, i17);
        }

        @Deprecated
        public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
            return isSmoothScrolling() || recyclerView.D0();
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int i16) {
        }

        public void onSmoothScrollerStopped(d3 d3Var) {
            if (this.mSmoothScroller == d3Var) {
                this.mSmoothScroller = null;
            }
        }

        public boolean performAccessibilityAction(int i16, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityAction(recyclerView.f7563e, recyclerView.f7594y1, i16, bundle);
        }

        public boolean performAccessibilityActionForItem(w2 w2Var, e3 e3Var, View view, int i16, Bundle bundle) {
            return false;
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                WeakHashMap weakHashMap = g4.o1.f235921a;
                g4.x0.m(recyclerView, runnable);
            }
        }

        public void removeAllViews() {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                this.mChildHelper.l(childCount);
            }
        }

        public void removeAndRecycleAllViews(w2 w2Var) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.w0(getChildAt(childCount)).shouldIgnore()) {
                    removeAndRecycleViewAt(childCount, w2Var);
                }
            }
        }

        public void removeAndRecycleScrapInt(w2 w2Var) {
            int size = w2Var.f7954a.size();
            for (int i16 = size - 1; i16 >= 0; i16--) {
                View view = ((h3) w2Var.f7954a.get(i16)).itemView;
                h3 h3VarW0 = RecyclerView.w0(view);
                if (!h3VarW0.shouldIgnore()) {
                    h3VarW0.setIsRecyclable(false);
                    if (h3VarW0.isTmpDetached()) {
                        this.mRecyclerView.removeDetachedView(view, false);
                    }
                    k2 k2Var = this.mRecyclerView.S;
                    if (k2Var != null) {
                        k2Var.j(h3VarW0);
                    }
                    h3VarW0.setIsRecyclable(true);
                    h3 h3VarW02 = RecyclerView.w0(view);
                    h3VarW02.mScrapContainer = null;
                    h3VarW02.mInChangeScrap = false;
                    h3VarW02.clearReturnedFromScrapFlag();
                    w2Var.j(h3VarW02);
                }
            }
            w2Var.f7954a.clear();
            ArrayList arrayList = w2Var.f7955b;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (size > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public void removeAndRecycleView(View view, w2 w2Var) {
            removeView(view);
            w2Var.i(view);
        }

        public void removeAndRecycleViewAt(int i16, w2 w2Var) {
            View childAt = getChildAt(i16);
            removeViewAt(i16);
            w2Var.i(childAt);
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void removeDetachedView(View view) {
            this.mRecyclerView.removeDetachedView(view, false);
        }

        public void removeView(View view) {
            o oVar = this.mChildHelper;
            a2 a2Var = (a2) oVar.f7859a;
            int iIndexOfChild = a2Var.f7640a.indexOfChild(view);
            if (iIndexOfChild < 0) {
                return;
            }
            if (oVar.f7860b.f(iIndexOfChild)) {
                oVar.m(view);
            }
            a2Var.b(iIndexOfChild);
        }

        public void removeViewAt(int i16) {
            if (getChildAt(i16) != null) {
                this.mChildHelper.l(i16);
            }
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z16) {
            return requestChildRectangleOnScreen(recyclerView, view, rect, z16, false);
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
            return 0;
        }

        public void scrollToPosition(int i16) {
        }

        public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
            return 0;
        }

        @Deprecated
        public void setAutoMeasureEnabled(boolean z16) {
            this.mAutoMeasure = z16;
        }

        public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public final void setItemPrefetchEnabled(boolean z16) {
            if (z16 != this.mItemPrefetchEnabled) {
                this.mItemPrefetchEnabled = z16;
                this.mPrefetchMaxCountObserved = 0;
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.f7563e.o();
                }
            }
        }

        public void setMeasureSpecs(int i16, int i17) {
            this.mWidth = View.MeasureSpec.getSize(i16);
            int mode = View.MeasureSpec.getMode(i16);
            this.mWidthMode = mode;
            if (mode == 0) {
                int[] iArr = RecyclerView.Q1;
            }
            this.mHeight = View.MeasureSpec.getSize(i17);
            int mode2 = View.MeasureSpec.getMode(i17);
            this.mHeightMode = mode2;
            if (mode2 == 0) {
                int[] iArr2 = RecyclerView.Q1;
            }
        }

        public void setMeasuredDimension(Rect rect, int i16, int i17) {
            setMeasuredDimension(chooseSize(i16, rect.width() + getPaddingLeft() + getPaddingRight(), getMinimumWidth()), chooseSize(i17, rect.height() + getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
        }

        public void setMeasuredDimensionFromChildren(int i16, int i17) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.mRecyclerView.V(i16, i17);
                return;
            }
            int i18 = Integer.MIN_VALUE;
            int i19 = Integer.MAX_VALUE;
            int i26 = Integer.MIN_VALUE;
            int i27 = Integer.MAX_VALUE;
            for (int i28 = 0; i28 < childCount; i28++) {
                View childAt = getChildAt(i28);
                Rect rect = this.mRecyclerView.f7571o;
                getDecoratedBoundsWithMargins(childAt, rect);
                int i29 = rect.left;
                if (i29 < i27) {
                    i27 = i29;
                }
                int i36 = rect.right;
                if (i36 > i18) {
                    i18 = i36;
                }
                int i37 = rect.top;
                if (i37 < i19) {
                    i19 = i37;
                }
                int i38 = rect.bottom;
                if (i38 > i26) {
                    i26 = i38;
                }
            }
            this.mRecyclerView.f7571o.set(i27, i19, i18, i26);
            setMeasuredDimension(this.mRecyclerView.f7571o, i16, i17);
        }

        public void setMeasurementCacheEnabled(boolean z16) {
            this.mMeasurementCacheEnabled = z16;
        }

        public void setRecyclerView(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.mRecyclerView = null;
                this.mChildHelper = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mRecyclerView = recyclerView;
                this.mChildHelper = recyclerView.f7566h;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.mWidthMode = 1073741824;
            this.mHeightMode = 1073741824;
        }

        public boolean shouldMeasureChild(View view, int i16, int i17, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getWidth(), i16, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i17, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public boolean shouldMeasureTwice() {
            return false;
        }

        public boolean shouldReMeasureChild(View view, int i16, int i17, LayoutParams layoutParams) {
            return (this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getMeasuredWidth(), i16, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getMeasuredHeight(), i17, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        }

        public void startSmoothScroll(d3 d3Var) {
            d3 d3Var2 = this.mSmoothScroller;
            if (d3Var2 != null && d3Var != d3Var2 && d3Var2.f7688e) {
                d3Var2.f();
            }
            this.mSmoothScroller = d3Var;
            RecyclerView recyclerView = this.mRecyclerView;
            d3Var.f7685b = recyclerView;
            d3Var.f7686c = this;
            int i16 = d3Var.f7684a;
            if (i16 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f7594y1.f7697a = i16;
            d3Var.f7688e = true;
            d3Var.f7687d = true;
            d3Var.f7689f = recyclerView.f7579s.findViewByPosition(i16);
            d3Var.c();
            d3Var.f7685b.f7586v1.b();
        }

        public void stopIgnoringView(View view) {
            h3 h3VarW0 = RecyclerView.w0(view);
            h3VarW0.stopIgnoring();
            h3VarW0.resetInternal();
            h3VarW0.addFlags(4);
        }

        public void stopSmoothScroller() {
            d3 d3Var = this.mSmoothScroller;
            if (d3Var != null) {
                d3Var.f();
            }
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        public void addDisappearingView(View view, int i16) {
            addViewInt(view, i16, true);
        }

        public void addView(View view, int i16) {
            addViewInt(view, i16, false);
        }

        public void onDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
            onDetachedFromWindow(recyclerView);
        }

        public void onInitializeAccessibilityEvent(w2 w2Var, e3 e3Var, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z16 = true;
            if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                z16 = false;
            }
            accessibilityEvent.setScrollable(z16);
            c2 c2Var = this.mRecyclerView.f7577r;
            if (c2Var != null) {
                accessibilityEvent.setItemCount(c2Var.getItemCount());
            }
        }

        public void onInitializeAccessibilityNodeInfo(w2 w2Var, e3 e3Var, h4.l lVar) {
            if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
                lVar.a(8192);
                lVar.t(true);
            }
            if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
                lVar.a(4096);
                lVar.t(true);
            }
            AccessibilityNodeInfo.CollectionInfo collectionInfoObtain = AccessibilityNodeInfo.CollectionInfo.obtain(getRowCountForAccessibility(w2Var, e3Var), getColumnCountForAccessibility(w2Var, e3Var), isLayoutHierarchical(w2Var, e3Var), getSelectionModeForAccessibility(w2Var, e3Var));
            lVar.getClass();
            lVar.f258879a.setCollectionInfo(collectionInfoObtain);
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17, Object obj) {
            onItemsUpdated(recyclerView, i16, i17);
        }

        public boolean onRequestChildFocus(RecyclerView recyclerView, e3 e3Var, View view, View view2) {
            return onRequestChildFocus(recyclerView, view, view2);
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x006f A[PHI: r2
  0x006f: PHI (r2v8 int) = (r2v4 int), (r2v12 int) binds: [B:52:0x005e, B:45:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean performAccessibilityAction(androidx.recyclerview.widget.w2 r2, androidx.recyclerview.widget.e3 r3, int r4, android.os.Bundle r5) {
            /*
                r1 = this;
                androidx.recyclerview.widget.RecyclerView r2 = r1.mRecyclerView
                r3 = 0
                if (r2 != 0) goto L6
                return r3
            L6:
                r5 = 4096(0x1000, float:5.74E-42)
                r0 = 1
                if (r4 == r5) goto L42
                r5 = 8192(0x2000, float:1.148E-41)
                if (r4 == r5) goto L12
                r2 = r3
                r4 = r2
                goto L70
            L12:
                r4 = -1
                boolean r2 = r2.canScrollVertically(r4)
                if (r2 == 0) goto L29
                int r2 = r1.getHeight()
                int r5 = r1.getPaddingTop()
                int r2 = r2 - r5
                int r5 = r1.getPaddingBottom()
                int r2 = r2 - r5
                int r2 = -r2
                goto L2a
            L29:
                r2 = r3
            L2a:
                androidx.recyclerview.widget.RecyclerView r5 = r1.mRecyclerView
                boolean r4 = r5.canScrollHorizontally(r4)
                if (r4 == 0) goto L6f
                int r4 = r1.getWidth()
                int r5 = r1.getPaddingLeft()
                int r4 = r4 - r5
                int r5 = r1.getPaddingRight()
                int r4 = r4 - r5
                int r4 = -r4
                goto L70
            L42:
                boolean r2 = r2.canScrollVertically(r0)
                if (r2 == 0) goto L57
                int r2 = r1.getHeight()
                int r4 = r1.getPaddingTop()
                int r2 = r2 - r4
                int r4 = r1.getPaddingBottom()
                int r2 = r2 - r4
                goto L58
            L57:
                r2 = r3
            L58:
                androidx.recyclerview.widget.RecyclerView r4 = r1.mRecyclerView
                boolean r4 = r4.canScrollHorizontally(r0)
                if (r4 == 0) goto L6f
                int r4 = r1.getWidth()
                int r5 = r1.getPaddingLeft()
                int r4 = r4 - r5
                int r5 = r1.getPaddingRight()
                int r4 = r4 - r5
                goto L70
            L6f:
                r4 = r3
            L70:
                if (r2 != 0) goto L75
                if (r4 != 0) goto L75
                return r3
            L75:
                androidx.recyclerview.widget.RecyclerView r3 = r1.mRecyclerView
                r3.smoothScrollBy(r4, r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.LayoutManager.performAccessibilityAction(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3, int, android.os.Bundle):boolean");
        }

        public boolean performAccessibilityActionForItem(View view, int i16, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityActionForItem(recyclerView.f7563e, recyclerView.f7594y1, view, i16, bundle);
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z16, boolean z17) {
            int[] childRectangleOnScreenScrollAmount = getChildRectangleOnScreenScrollAmount(recyclerView, view, rect, z16);
            int i16 = childRectangleOnScreenScrollAmount[0];
            int i17 = childRectangleOnScreenScrollAmount[1];
            if ((z17 && !isFocusedChildVisibleAfterScrolling(recyclerView, i16, i17)) || (i16 == 0 && i17 == 0)) {
                return false;
            }
            if (z16) {
                recyclerView.scrollBy(i16, i17);
            } else {
                recyclerView.smoothScrollBy(i16, i17);
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0020  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x002f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int getChildMeasureSpec(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1a
                if (r7 < 0) goto L11
                goto L1c
            L11:
                if (r7 != r1) goto L2f
                if (r5 == r2) goto L20
                if (r5 == 0) goto L2f
                if (r5 == r3) goto L20
                goto L2f
            L1a:
                if (r7 < 0) goto L1e
            L1c:
                r5 = r3
                goto L31
            L1e:
                if (r7 != r1) goto L22
            L20:
                r7 = r4
                goto L31
            L22:
                if (r7 != r0) goto L2f
                if (r5 == r2) goto L2c
                if (r5 != r3) goto L29
                goto L2c
            L29:
                r7 = r4
                r5 = r6
                goto L31
            L2c:
                r7 = r4
                r5 = r2
                goto L31
            L2f:
                r5 = r6
                r7 = r5
            L31:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.LayoutManager.getChildMeasureSpec(int, int, int, int, boolean):int");
        }

        public void onInitializeAccessibilityNodeInfoForItem(w2 w2Var, e3 e3Var, View view, h4.l lVar) {
            lVar.o(h4.k.a(getF116385r() ? getPosition(view) : 0, 1, getF92972n() ? getPosition(view) : 0, 1, false, false));
        }

        public LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        public void setMeasuredDimension(int i16, int i17) {
            this.mRecyclerView.setMeasuredDimension(i16, i17);
        }

        public void attachView(View view, int i16) {
            attachView(view, i16, (LayoutParams) view.getLayoutParams());
        }

        public void attachView(View view) {
            attachView(view, -1);
        }
    }

    /* loaded from: classes10.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new z2();

        /* renamed from: f */
        public Parcelable f7601f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7601f = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeParcelable(this.f7601f, 0);
        }
    }

    /* loaded from: classes12.dex */
    public interface a {
        void V1(View view);

        void h2(View view);
    }

    static {
        Class cls = Integer.TYPE;
        S1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        T1 = new y1();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void R(h3 h3Var) {
        WeakReference<RecyclerView> weakReference = h3Var.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == h3Var.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            h3Var.mNestedRecyclerView = null;
        }
    }

    private void W0() {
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

    private g4.i0 getScrollingChildHelper() {
        if (this.I1 == null) {
            this.I1 = new g4.i0(this);
        }
        return this.I1;
    }

    public static RecyclerView n0(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            RecyclerView recyclerViewN0 = n0(viewGroup.getChildAt(i16));
            if (recyclerViewN0 != null) {
                return recyclerViewN0;
            }
        }
        return null;
    }

    public static h3 w0(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f7597d;
    }

    static void y0(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.f7598e;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    public m2 A0(int i16) {
        int itemDecorationCount = getItemDecorationCount();
        if (i16 >= 0 && i16 < itemDecorationCount) {
            return (m2) this.f7583u.get(i16);
        }
        throw new IndexOutOfBoundsException(i16 + " is an invalid index for size " + itemDecorationCount);
    }

    public boolean B0(int i16) {
        return getScrollingChildHelper().h(i16);
    }

    public void C0() {
        if (this.f7583u.size() == 0) {
            return;
        }
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            layoutManager.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        F0();
        requestLayout();
    }

    public boolean D0() {
        return this.K > 0;
    }

    void E0(int i16) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(layoutManager, arrayList.toArray(), "androidx/recyclerview/widget/RecyclerView", "jumpToPositionForSmoothScroller", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(layoutManager, "androidx/recyclerview/widget/RecyclerView", "jumpToPositionForSmoothScroller", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        awakenScrollBars();
    }

    void F0() {
        int iH = this.f7566h.h();
        for (int i16 = 0; i16 < iH; i16++) {
            ((LayoutParams) this.f7566h.g(i16).getLayoutParams()).f7599f = true;
        }
        ArrayList arrayList = this.f7563e.f7956c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            LayoutParams layoutParams = (LayoutParams) ((h3) arrayList.get(i17)).itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.f7599f = true;
            }
        }
    }

    void G0(int i16, int i17, boolean z16) {
        int i18 = i16 + i17;
        int iH = this.f7566h.h();
        for (int i19 = 0; i19 < iH; i19++) {
            h3 h3VarW0 = w0(this.f7566h.g(i19));
            if (h3VarW0 != null && !h3VarW0.shouldIgnore()) {
                int i26 = h3VarW0.mPosition;
                e3 e3Var = this.f7594y1;
                if (i26 >= i18) {
                    h3VarW0.offsetPosition(-i17, z16);
                    e3Var.f7702f = true;
                } else if (i26 >= i16) {
                    h3VarW0.flagRemovedAndOffsetPosition(i16 - 1, -i17, z16);
                    e3Var.f7702f = true;
                }
            }
        }
        w2 w2Var = this.f7563e;
        ArrayList arrayList = w2Var.f7956c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            h3 h3Var = (h3) arrayList.get(size);
            if (h3Var != null) {
                int i27 = h3Var.mPosition;
                if (i27 >= i18) {
                    h3Var.offsetPosition(-i17, z16);
                } else if (i27 >= i16) {
                    h3Var.addFlags(8);
                    w2Var.h(size);
                }
            }
        }
    }

    void H0() {
        this.K++;
    }

    void I0(boolean z16) {
        int i16;
        int i17 = this.K - 1;
        this.K = i17;
        if (i17 < 1) {
            this.K = 0;
            if (z16) {
                int i18 = this.E;
                this.E = 0;
                if (i18 != 0) {
                    AccessibilityManager accessibilityManager = this.G;
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(2048);
                        h4.b.b(accessibilityEventObtain, i18);
                        sendAccessibilityEventUnchecked(accessibilityEventObtain);
                    }
                }
                ArrayList arrayList = (ArrayList) this.N1;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    h3 h3Var = (h3) arrayList.get(size);
                    if (h3Var.itemView.getParent() == this && !h3Var.shouldIgnore() && (i16 = h3Var.mPendingAccessibilityState) != -1) {
                        View view = h3Var.itemView;
                        WeakHashMap weakHashMap = g4.o1.f235921a;
                        g4.x0.s(view, i16);
                        h3Var.mPendingAccessibilityState = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void J0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.U) {
            int i16 = actionIndex == 0 ? 1 : 0;
            this.U = motionEvent.getPointerId(i16);
            int x16 = (int) (motionEvent.getX(i16) + 0.5f);
            this.f7590x0 = x16;
            this.W = x16;
            int y16 = (int) (motionEvent.getY(i16) + 0.5f);
            this.f7593y0 = y16;
            this.f7573p0 = y16;
        }
    }

    public void K0(int i16) {
    }

    public void L0(int i16, int i17) {
    }

    public final void M(h3 h3Var) {
        View view = h3Var.itemView;
        boolean z16 = view.getParent() == this;
        this.f7563e.n(v0(view));
        if (h3Var.isTmpDetached()) {
            this.f7566h.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z16) {
            this.f7566h.a(view, -1, true);
            return;
        }
        o oVar = this.f7566h;
        int iIndexOfChild = ((a2) oVar.f7859a).f7640a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            oVar.f7860b.h(iIndexOfChild);
            oVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    void M0() {
        if (this.E1 || !this.f7589x) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.m(this, this.O1);
        this.E1 = true;
    }

    public void N(m2 m2Var) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            layoutManager.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f7583u;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(m2Var);
        F0();
        requestLayout();
    }

    public final void N0() {
        boolean z16;
        boolean z17 = false;
        if (this.I) {
            c cVar = this.f7565g;
            cVar.l(cVar.f7656b);
            cVar.l(cVar.f7657c);
            cVar.f7660f = 0;
            if (this.f7561J) {
                this.f7579s.onItemsChanged(this);
            }
        }
        if (this.S != null && this.f7579s.supportsPredictiveItemAnimations()) {
            this.f7565g.j();
        } else {
            this.f7565g.c();
        }
        boolean z18 = this.B1 || this.C1;
        boolean z19 = this.f7595z && this.S != null && ((z16 = this.I) || z18 || this.f7579s.mRequestedSimpleAnimations) && (!z16 || this.f7577r.hasStableIds());
        e3 e3Var = this.f7594y1;
        e3Var.f7706j = z19;
        if (z19 && z18 && !this.I) {
            if (this.S != null && this.f7579s.supportsPredictiveItemAnimations()) {
                z17 = true;
            }
        }
        e3Var.f7707k = z17;
    }

    public void O(a aVar) {
        if (this.H == null) {
            this.H = new ArrayList();
        }
        this.H.add(aVar);
    }

    void O0(boolean z16) {
        this.f7561J = z16 | this.f7561J;
        this.I = true;
        int iH = this.f7566h.h();
        for (int i16 = 0; i16 < iH; i16++) {
            h3 h3VarW0 = w0(this.f7566h.g(i16));
            if (h3VarW0 != null && !h3VarW0.shouldIgnore()) {
                h3VarW0.addFlags(6);
            }
        }
        F0();
        w2 w2Var = this.f7563e;
        ArrayList arrayList = w2Var.f7956c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            h3 h3Var = (h3) arrayList.get(i17);
            if (h3Var != null) {
                h3Var.addFlags(6);
                h3Var.addChangePayload(null);
            }
        }
        c2 c2Var = w2Var.f7962i.f7577r;
        if (c2Var == null || !c2Var.hasStableIds()) {
            w2Var.g();
        }
    }

    public void P(s2 s2Var) {
        this.f7585v.add(s2Var);
    }

    public void P0(h3 h3Var, j2 j2Var) {
        h3Var.setFlags(0, 8192);
        boolean z16 = this.f7594y1.f7704h;
        a4 a4Var = this.f7567i;
        if (z16 && h3Var.isUpdated() && !h3Var.isRemoved() && !h3Var.shouldIgnore()) {
            a4Var.f7642b.d(s0(h3Var), h3Var);
        }
        t0.b bVar = a4Var.f7641a;
        y3 y3VarA = (y3) bVar.getOrDefault(h3Var, null);
        if (y3VarA == null) {
            y3VarA = y3.a();
            bVar.put(h3Var, y3VarA);
        }
        y3VarA.f7983b = j2Var;
        y3VarA.f7982a |= 4;
    }

    void Q(String str) {
        if (D0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + h0());
        }
        if (this.L > 0) {
            new IllegalStateException("" + h0());
        }
    }

    void Q0() {
        k2 k2Var = this.S;
        if (k2Var != null) {
            k2Var.k();
        }
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            layoutManager.removeAndRecycleAllViews(this.f7563e);
            this.f7579s.removeAndRecycleScrapInt(this.f7563e);
        }
        this.f7563e.c();
    }

    public void R0(m2 m2Var) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            layoutManager.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f7583u;
        arrayList.remove(m2Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        F0();
        requestLayout();
    }

    void S() {
        int iH = this.f7566h.h();
        for (int i16 = 0; i16 < iH; i16++) {
            h3 h3VarW0 = w0(this.f7566h.g(i16));
            if (!h3VarW0.shouldIgnore()) {
                h3VarW0.clearOldPosition();
            }
        }
        w2 w2Var = this.f7563e;
        ArrayList arrayList = w2Var.f7956c;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            ((h3) arrayList.get(i17)).clearOldPosition();
        }
        int size2 = w2Var.f7954a.size();
        for (int i18 = 0; i18 < size2; i18++) {
            ((h3) w2Var.f7954a.get(i18)).clearOldPosition();
        }
        ArrayList arrayList2 = w2Var.f7955b;
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            for (int i19 = 0; i19 < size3; i19++) {
                ((h3) w2Var.f7955b.get(i19)).clearOldPosition();
            }
        }
    }

    public void S0(int i16) {
        int itemDecorationCount = getItemDecorationCount();
        if (i16 >= 0 && i16 < itemDecorationCount) {
            R0(A0(i16));
            return;
        }
        throw new IndexOutOfBoundsException(i16 + " is an invalid index for size " + itemDecorationCount);
    }

    void T(int i16, int i17) {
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

    public void T0(s2 s2Var) {
        this.f7585v.remove(s2Var);
        if (this.f7587w == s2Var) {
            this.f7587w = null;
        }
    }

    void U() {
        if (!this.f7595z || this.I) {
            Method method = c4.v.f19481b;
            c4.t.a("RV FullInvalidate");
            X();
            c4.t.b();
            return;
        }
        if (this.f7565g.g()) {
            c cVar = this.f7565g;
            int i16 = cVar.f7660f;
            boolean z16 = false;
            if ((4 & i16) != 0) {
                if (!((i16 & 11) != 0)) {
                    Method method2 = c4.v.f19481b;
                    c4.t.a("RV PartialInvalidate");
                    c1();
                    H0();
                    this.f7565g.j();
                    if (!this.B) {
                        int iE = this.f7566h.e();
                        int i17 = 0;
                        while (true) {
                            if (i17 < iE) {
                                h3 h3VarW0 = w0(this.f7566h.d(i17));
                                if (h3VarW0 != null && !h3VarW0.shouldIgnore() && h3VarW0.isUpdated()) {
                                    z16 = true;
                                    break;
                                }
                                i17++;
                            } else {
                                break;
                            }
                        }
                        if (z16) {
                            X();
                        } else {
                            this.f7565g.b();
                        }
                    }
                    d1(true);
                    I0(true);
                    c4.t.b();
                    return;
                }
            }
            if (cVar.g()) {
                Method method3 = c4.v.f19481b;
                c4.t.a("RV FullInvalidate");
                X();
                c4.t.b();
            }
        }
    }

    public void U0(t2 t2Var) {
        List list = this.A1;
        if (list != null) {
            ((ArrayList) list).remove(t2Var);
        }
    }

    void V(int i16, int i17) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        WeakHashMap weakHashMap = g4.o1.f235921a;
        setMeasuredDimension(LayoutManager.chooseSize(i16, paddingLeft, g4.x0.e(this)), LayoutManager.chooseSize(i17, getPaddingTop() + getPaddingBottom(), g4.x0.d(this)));
    }

    public final void V0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f7571o;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f7599f) {
                int i16 = rect.left;
                Rect rect2 = layoutParams2.f7598e;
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
        this.f7579s.requestChildRectangleOnScreen(this, view, this.f7571o, !this.f7595z, view2 == null);
    }

    void W(View view) {
        h3 h3VarW0 = w0(view);
        c2 c2Var = this.f7577r;
        if (c2Var != null && h3VarW0 != null) {
            c2Var.onViewDetachedFromWindow(h3VarW0);
        }
        List list = this.H;
        if (list != null) {
            for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
                ((a) ((ArrayList) this.H).get(size)).V1(view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:413:0x0337  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void X() {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.X():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean X0(int r19, int r20, android.view.MotionEvent r21) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.X0(int, int, android.view.MotionEvent):boolean");
    }

    public final void Y() {
        e3 e3Var = this.f7594y1;
        e3Var.a(1);
        i0(e3Var);
        e3Var.f7705i = false;
        c1();
        a4 a4Var = this.f7567i;
        a4Var.f7641a.clear();
        a4Var.f7642b.clear();
        H0();
        N0();
        View focusedChild = (this.f7584u1 && hasFocus() && this.f7577r != null) ? getFocusedChild() : null;
        h3 h3VarL0 = focusedChild == null ? null : l0(focusedChild);
        if (h3VarL0 == null) {
            e3Var.f7709m = -1L;
            e3Var.f7708l = -1;
            e3Var.f7710n = -1;
        } else {
            e3Var.f7709m = this.f7577r.hasStableIds() ? h3VarL0.getItemId() : -1L;
            e3Var.f7708l = this.I ? -1 : h3VarL0.isRemoved() ? h3VarL0.mOldPosition : h3VarL0.getAdapterPosition();
            View focusedChild2 = h3VarL0.itemView;
            int id6 = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id6 = focusedChild2.getId();
                }
            }
            e3Var.f7710n = id6;
        }
        e3Var.f7704h = e3Var.f7706j && this.C1;
        this.C1 = false;
        this.B1 = false;
        e3Var.f7703g = e3Var.f7707k;
        e3Var.f7701e = this.f7577r.getItemCount();
        m0(this.H1);
        boolean z16 = e3Var.f7706j;
        t0.b bVar = a4Var.f7641a;
        if (z16) {
            int iE = this.f7566h.e();
            for (int i16 = 0; i16 < iE; i16++) {
                h3 h3VarW0 = w0(this.f7566h.d(i16));
                if (!h3VarW0.shouldIgnore() && (!h3VarW0.isInvalid() || this.f7577r.hasStableIds())) {
                    j2 j2VarR = this.S.r(e3Var, h3VarW0, k2.e(h3VarW0), h3VarW0.getUnmodifiedPayloads());
                    y3 y3VarA = (y3) bVar.getOrDefault(h3VarW0, null);
                    if (y3VarA == null) {
                        y3VarA = y3.a();
                        bVar.put(h3VarW0, y3VarA);
                    }
                    y3VarA.f7983b = j2VarR;
                    y3VarA.f7982a |= 4;
                    if (e3Var.f7704h && h3VarW0.isUpdated() && !h3VarW0.isRemoved() && !h3VarW0.shouldIgnore() && !h3VarW0.isInvalid()) {
                        a4Var.f7642b.d(s0(h3VarW0), h3VarW0);
                    }
                }
            }
        }
        if (e3Var.f7707k) {
            int iH = this.f7566h.h();
            for (int i17 = 0; i17 < iH; i17++) {
                h3 h3VarW02 = w0(this.f7566h.g(i17));
                if (!h3VarW02.shouldIgnore()) {
                    h3VarW02.saveOldPosition();
                }
            }
            boolean z17 = e3Var.f7702f;
            e3Var.f7702f = false;
            this.f7579s.onLayoutChildren(this.f7563e, e3Var);
            e3Var.f7702f = z17;
            for (int i18 = 0; i18 < this.f7566h.e(); i18++) {
                h3 h3VarW03 = w0(this.f7566h.d(i18));
                if (!h3VarW03.shouldIgnore()) {
                    y3 y3Var = (y3) bVar.getOrDefault(h3VarW03, null);
                    if (!((y3Var == null || (y3Var.f7982a & 4) == 0) ? false : true)) {
                        int iE2 = k2.e(h3VarW03);
                        boolean zHasAnyOfTheFlags = h3VarW03.hasAnyOfTheFlags(8192);
                        if (!zHasAnyOfTheFlags) {
                            iE2 |= 4096;
                        }
                        j2 j2VarR2 = this.S.r(e3Var, h3VarW03, iE2, h3VarW03.getUnmodifiedPayloads());
                        if (zHasAnyOfTheFlags) {
                            P0(h3VarW03, j2VarR2);
                        } else {
                            y3 y3VarA2 = (y3) bVar.getOrDefault(h3VarW03, null);
                            if (y3VarA2 == null) {
                                y3VarA2 = y3.a();
                                bVar.put(h3VarW03, y3VarA2);
                            }
                            y3VarA2.f7982a |= 2;
                            y3VarA2.f7983b = j2VarR2;
                        }
                    }
                }
            }
            S();
        } else {
            S();
        }
        I0(true);
        d1(false);
        e3Var.f7700d = 2;
    }

    void Y0(int i16, int i17, int[] iArr) {
        h3 h3Var;
        c1();
        H0();
        Method method = c4.v.f19481b;
        c4.t.a("RV Scroll");
        e3 e3Var = this.f7594y1;
        i0(e3Var);
        int iScrollHorizontallyBy = i16 != 0 ? this.f7579s.scrollHorizontallyBy(i16, this.f7563e, e3Var) : 0;
        int iScrollVerticallyBy = i17 != 0 ? this.f7579s.scrollVerticallyBy(i17, this.f7563e, e3Var) : 0;
        c4.t.b();
        int iE = this.f7566h.e();
        for (int i18 = 0; i18 < iE; i18++) {
            View viewD = this.f7566h.d(i18);
            h3 h3VarV0 = v0(viewD);
            if (h3VarV0 != null && (h3Var = h3VarV0.mShadowingHolder) != null) {
                View view = h3Var.itemView;
                int left = viewD.getLeft();
                int top = viewD.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        I0(true);
        d1(false);
        if (iArr != null) {
            iArr[0] = iScrollHorizontallyBy;
            iArr[1] = iScrollVerticallyBy;
        }
    }

    public final void Z() {
        c1();
        H0();
        e3 e3Var = this.f7594y1;
        e3Var.a(6);
        this.f7565g.c();
        e3Var.f7701e = this.f7577r.getItemCount();
        e3Var.f7699c = 0;
        e3Var.f7703g = false;
        this.f7579s.onLayoutChildren(this.f7563e, e3Var);
        e3Var.f7702f = false;
        this.f7564f = null;
        e3Var.f7706j = e3Var.f7706j && this.S != null;
        e3Var.f7700d = 4;
        I0(true);
        d1(false);
    }

    public void Z0(int i16) {
        if (this.C) {
            return;
        }
        e1();
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(layoutManager, arrayList.toArray(), "androidx/recyclerview/widget/RecyclerView", "scrollToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(layoutManager, "androidx/recyclerview/widget/RecyclerView", "scrollToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        awakenScrollBars();
    }

    public boolean a0(int i16, int i17, int[] iArr, int[] iArr2, int i18) {
        return getScrollingChildHelper().d(i16, i17, iArr, iArr2, i18);
    }

    public void a1(int i16, int i17, Interpolator interpolator) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null || this.C) {
            return;
        }
        if (!layoutManager.getF92972n()) {
            i16 = 0;
        }
        if (!this.f7579s.getF116385r()) {
            i17 = 0;
        }
        if (i16 == 0 && i17 == 0) {
            return;
        }
        g3 g3Var = this.f7586v1;
        int iA = g3Var.a(i16, i17, 0, 0);
        if (interpolator == null) {
            interpolator = T1;
        }
        g3Var.c(i16, i17, iA, interpolator);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i16, int i17) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null || !layoutManager.onAddFocusables(this, arrayList, i16, i17)) {
            super.addFocusables(arrayList, i16, i17);
        }
    }

    public boolean b0(int i16, int i17, int i18, int i19, int[] iArr, int i26) {
        return getScrollingChildHelper().f(i16, i17, i18, i19, iArr, i26, null);
    }

    public void b1(int i16) {
        LayoutManager layoutManager;
        if (this.C || (layoutManager = this.f7579s) == null) {
            return;
        }
        layoutManager.smoothScrollToPosition(this, this.f7594y1, i16);
    }

    void c0(int i16, int i17) {
        this.L++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX, scrollY);
        L0(i16, i17);
        t2 t2Var = this.f7596z1;
        if (t2Var != null) {
            t2Var.onScrolled(this, i16, i17);
        }
        List list = this.A1;
        if (list != null) {
            for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
                ((t2) ((ArrayList) this.A1).get(size)).onScrolled(this, i16, i17);
            }
        }
        this.L--;
    }

    void c1() {
        int i16 = this.A + 1;
        this.A = i16;
        if (i16 != 1 || this.C) {
            return;
        }
        this.B = false;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.f7579s.checkLayoutParams((LayoutParams) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null && layoutManager.getF92972n()) {
            return this.f7579s.computeHorizontalScrollExtent(this.f7594y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null && layoutManager.getF92972n()) {
            return this.f7579s.computeHorizontalScrollOffset(this.f7594y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null && layoutManager.getF92972n()) {
            return this.f7579s.computeHorizontalScrollRange(this.f7594y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null && layoutManager.getF116385r()) {
            return this.f7579s.computeVerticalScrollExtent(this.f7594y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null && layoutManager.getF116385r()) {
            return this.f7579s.computeVerticalScrollOffset(this.f7594y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null && layoutManager.getF116385r()) {
            return this.f7579s.computeVerticalScrollRange(this.f7594y1);
        }
        return 0;
    }

    void d0() {
        if (this.R != null) {
            return;
        }
        this.M.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.R = edgeEffect;
        if (this.f7569m) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void d1(boolean z16) {
        if (this.A < 1) {
            this.A = 1;
        }
        if (!z16 && !this.C) {
            this.B = false;
        }
        if (this.A == 1) {
            if (z16 && this.B && !this.C && this.f7579s != null && this.f7577r != null) {
                X();
            }
            if (!this.C) {
                this.B = false;
            }
        }
        this.A--;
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
        ArrayList arrayList = this.f7583u;
        int size = arrayList.size();
        boolean z17 = false;
        for (int i16 = 0; i16 < size; i16++) {
            ((m2) arrayList.get(i16)).g(canvas, this, this.f7594y1);
        }
        EdgeEffect edgeEffect = this.N;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z16 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f7569m ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.N;
            z16 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.P;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f7569m) {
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
            int paddingTop = this.f7569m ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.Q;
            z16 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.R;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f7569m) {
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
        if ((z16 || this.S == null || arrayList.size() <= 0 || !this.S.o()) ? z16 : true) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.x0.k(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        return super.drawChild(canvas, view, j16);
    }

    void e0() {
        if (this.N != null) {
            return;
        }
        this.M.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.N = edgeEffect;
        if (this.f7569m) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void e1() {
        setScrollState(0);
        g3 g3Var = this.f7586v1;
        g3Var.f7758m.removeCallbacks(g3Var);
        g3Var.f7754f.abortAnimation();
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            layoutManager.stopSmoothScroller();
        }
    }

    public void f(t2 t2Var) {
        if (this.A1 == null) {
            this.A1 = new ArrayList();
        }
        this.A1.add(t2Var);
    }

    void f0() {
        if (this.Q != null) {
            return;
        }
        this.M.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.Q = edgeEffect;
        if (this.f7569m) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0167  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    void g0() {
        if (this.P != null) {
            return;
        }
        this.M.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.P = edgeEffect;
        if (this.f7569m) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            return layoutManager.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h0());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            return layoutManager.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h0());
    }

    public c2 getAdapter() {
        return this.f7577r;
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager layoutManager = this.f7579s;
        return layoutManager != null ? layoutManager.getBaseline() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i16, int i17) {
        f2 f2Var = this.G1;
        return f2Var == null ? super.getChildDrawingOrder(i16, i17) : ((ii1.q) f2Var).f270231a.f270249o ? i17 : (i16 - 1) - i17;
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f7569m;
    }

    public j3 getCompatAccessibilityDelegate() {
        return this.F1;
    }

    public g2 getEdgeEffectFactory() {
        return this.M;
    }

    public k2 getItemAnimator() {
        return this.S;
    }

    public int getItemDecorationCount() {
        return this.f7583u.size();
    }

    public LayoutManager getLayoutManager() {
        return this.f7579s;
    }

    public int getMaxFlingVelocity() {
        return this.f7578r1;
    }

    public int getMinFlingVelocity() {
        return this.f7576q1;
    }

    long getNanoTime() {
        return System.nanoTime();
    }

    public r2 getOnFlingListener() {
        return this.f7574p1;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f7584u1;
    }

    public v2 getRecycledViewPool() {
        return this.f7563e.e();
    }

    public int getScrollState() {
        return this.T;
    }

    String h0() {
        return " " + super.toString() + ", adapter:" + this.f7577r + ", layout:" + this.f7579s + ", context:" + getContext();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().h(0);
    }

    public final void i0(e3 e3Var) {
        if (getScrollState() != 2) {
            e3Var.getClass();
            return;
        }
        OverScroller overScroller = this.f7586v1.f7754f;
        overScroller.getFinalX();
        overScroller.getCurrX();
        e3Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f7589x;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f235894d;
    }

    public View j0(float f16, float f17) {
        for (int iE = this.f7566h.e() - 1; iE >= 0; iE--) {
            View viewD = this.f7566h.d(iE);
            float translationX = viewD.getTranslationX();
            float translationY = viewD.getTranslationY();
            if (f16 >= viewD.getLeft() + translationX && f16 <= viewD.getRight() + translationX && f17 >= viewD.getTop() + translationY && f17 <= viewD.getBottom() + translationY) {
                return viewD;
            }
        }
        return null;
    }

    public View k0(View view) {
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

    public h3 l0(View view) {
        View viewK0 = k0(view);
        if (viewK0 == null) {
            return null;
        }
        return v0(viewK0);
    }

    public final void m0(int[] iArr) {
        int iE = this.f7566h.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i16 = Integer.MAX_VALUE;
        int i17 = Integer.MIN_VALUE;
        for (int i18 = 0; i18 < iE; i18++) {
            h3 h3VarW0 = w0(this.f7566h.d(i18));
            if (!h3VarW0.shouldIgnore()) {
                int layoutPosition = h3VarW0.getLayoutPosition();
                if (layoutPosition < i16) {
                    i16 = layoutPosition;
                }
                if (layoutPosition > i17) {
                    i17 = layoutPosition;
                }
            }
        }
        iArr[0] = i16;
        iArr[1] = i17;
    }

    @Override // g4.g0
    public void o(int i16) {
        getScrollingChildHelper().k(i16);
    }

    public h3 o0(int i16) {
        h3 h3Var = null;
        if (this.I) {
            return null;
        }
        int iH = this.f7566h.h();
        for (int i17 = 0; i17 < iH; i17++) {
            h3 h3VarW0 = w0(this.f7566h.g(i17));
            if (h3VarW0 != null && !h3VarW0.isRemoved() && r0(h3VarW0) == i16) {
                if (!this.f7566h.k(h3VarW0.itemView)) {
                    return h3VarW0;
                }
                h3Var = h3VarW0;
            }
        }
        return h3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x004c  */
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
            r5.f7589x = r1
            boolean r2 = r5.f7595z
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            r5.f7595z = r1
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r5.f7579s
            if (r1 == 0) goto L1e
            r1.dispatchAttachedToWindow(r5)
        L1e:
            r5.E1 = r0
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.r0.f7894h
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.r0 r1 = (androidx.recyclerview.widget.r0) r1
            r5.f7588w1 = r1
            if (r1 != 0) goto L5a
            androidx.recyclerview.widget.r0 r1 = new androidx.recyclerview.widget.r0
            r1.<init>()
            r5.f7588w1 = r1
            java.util.WeakHashMap r1 = g4.o1.f235921a
            android.view.Display r1 = g4.y0.b(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L4c
            if (r1 == 0) goto L4c
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L4c
            goto L4e
        L4c:
            r1 = 1114636288(0x42700000, float:60.0)
        L4e:
            androidx.recyclerview.widget.r0 r2 = r5.f7588w1
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f7898f = r3
            r0.set(r2)
        L5a:
            androidx.recyclerview.widget.r0 r0 = r5.f7588w1
            java.util.ArrayList r0 = r0.f7896d
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k2 k2Var = this.S;
        if (k2Var != null) {
            k2Var.k();
        }
        e1();
        this.f7589x = false;
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            layoutManager.dispatchDetachedFromWindow(this, this.f7563e);
        }
        ((ArrayList) this.N1).clear();
        removeCallbacks(this.O1);
        this.f7567i.getClass();
        while (((f4.f) y3.f7981d).a() != null) {
        }
        r0 r0Var = this.f7588w1;
        if (r0Var != null) {
            r0Var.f7896d.remove(this);
            this.f7588w1 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f7583u;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((m2) arrayList.get(i16)).f(canvas, this, this.f7594y1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x006c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.f7579s
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.C
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L77
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.f7579s
            boolean r0 = r0.getF116385r()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = r2
        L2d:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f7579s
            boolean r3 = r3.getF92972n()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = r2
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f7579s
            boolean r3 = r3.getF116385r()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f7579s
            boolean r3 = r3.getF92972n()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = r2
            goto L64
        L62:
            r0 = r2
            r3 = r0
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L77
        L6c:
            float r2 = r5.f7580s1
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f7582t1
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.X0(r2, r0, r6)
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z16;
        boolean z17;
        if (this.C) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.f7587w = null;
        }
        ArrayList arrayList = this.f7585v;
        int size = arrayList.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                z16 = false;
                break;
            }
            s2 s2Var = (s2) arrayList.get(i16);
            if (s2Var.b(this, motionEvent) && action != 3) {
                this.f7587w = s2Var;
                z16 = true;
                break;
            }
            i16++;
        }
        if (z16) {
            W0();
            setScrollState(0);
            return true;
        }
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null) {
            return false;
        }
        boolean f92972n = layoutManager.getF92972n();
        boolean f116385r = this.f7579s.getF116385r();
        if (this.V == null) {
            this.V = VelocityTracker.obtain();
        }
        this.V.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.D) {
                this.D = false;
            }
            this.U = motionEvent.getPointerId(0);
            int x16 = (int) (motionEvent.getX() + 0.5f);
            this.f7590x0 = x16;
            this.W = x16;
            int y16 = (int) (motionEvent.getY() + 0.5f);
            this.f7593y0 = y16;
            this.f7573p0 = y16;
            if (this.T == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
            int[] iArr = this.L1;
            iArr[1] = 0;
            iArr[0] = 0;
            int i17 = f92972n;
            if (f116385r) {
                i17 = (f92972n ? 1 : 0) | 2;
            }
            getScrollingChildHelper().j(i17, 0);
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
                int i18 = x17 - this.W;
                int i19 = y17 - this.f7573p0;
                if (f92972n == 0 || Math.abs(i18) <= this.f7568l1) {
                    z17 = false;
                } else {
                    this.f7590x0 = x17;
                    z17 = true;
                }
                if (f116385r && Math.abs(i19) > this.f7568l1) {
                    this.f7593y0 = y17;
                    z17 = true;
                }
                if (z17) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            W0();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.U = motionEvent.getPointerId(actionIndex);
            int x18 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f7590x0 = x18;
            this.W = x18;
            int y18 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f7593y0 = y18;
            this.f7573p0 = y18;
        } else if (actionMasked == 6) {
            J0(motionEvent);
        }
        return this.T == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Method method = c4.v.f19481b;
        c4.t.a("RV OnLayout");
        X();
        c4.t.b();
        this.f7595z = true;
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null) {
            V(i16, i17);
            return;
        }
        boolean zIsAutoMeasureEnabled = layoutManager.isAutoMeasureEnabled();
        boolean z16 = false;
        e3 e3Var = this.f7594y1;
        if (zIsAutoMeasureEnabled) {
            int mode = View.MeasureSpec.getMode(i16);
            int mode2 = View.MeasureSpec.getMode(i17);
            this.f7579s.onMeasure(this.f7563e, e3Var, i16, i17);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z16 = true;
            }
            if (z16 || this.f7577r == null) {
                return;
            }
            if (e3Var.f7700d == 1) {
                Y();
            }
            this.f7579s.setMeasureSpecs(i16, i17);
            e3Var.f7705i = true;
            Z();
            this.f7579s.setMeasuredDimensionFromChildren(i16, i17);
            if (this.f7579s.shouldMeasureTwice()) {
                this.f7579s.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                e3Var.f7705i = true;
                Z();
                this.f7579s.setMeasuredDimensionFromChildren(i16, i17);
                return;
            }
            return;
        }
        if (this.f7592y) {
            this.f7579s.onMeasure(this.f7563e, e3Var, i16, i17);
            return;
        }
        if (this.F) {
            c1();
            H0();
            N0();
            I0(true);
            if (e3Var.f7707k) {
                e3Var.f7703g = true;
            } else {
                this.f7565g.c();
                e3Var.f7703g = false;
            }
            this.F = false;
            d1(false);
        } else if (e3Var.f7707k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        c2 c2Var = this.f7577r;
        if (c2Var != null) {
            e3Var.f7701e = c2Var.getItemCount();
        } else {
            e3Var.f7701e = 0;
        }
        c1();
        this.f7579s.onMeasure(this.f7563e, e3Var, i16, i17);
        d1(false);
        e3Var.f7703g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i16, Rect rect) {
        if (D0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i16, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f7564f = savedState;
        super.onRestoreInstanceState(savedState.f6787d);
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null || (parcelable2 = this.f7564f.f7601f) == null) {
            return;
        }
        layoutManager.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f7564f;
        if (savedState2 != null) {
            savedState.f7601f = savedState2.f7601f;
        } else {
            LayoutManager layoutManager = this.f7579s;
            if (layoutManager != null) {
                savedState.f7601f = layoutManager.onSaveInstanceState();
            } else {
                savedState.f7601f = null;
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
    /* JADX WARN: Removed duplicated region for block: B:136:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0127  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.h3 p0(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.o r0 = r5.f7566h
            int r0 = r0.h()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.o r3 = r5.f7566h
            android.view.View r3 = r3.g(r2)
            androidx.recyclerview.widget.h3 r3 = w0(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.isRemoved()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.mPosition
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.getLayoutPosition()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.o r1 = r5.f7566h
            android.view.View r4 = r3.itemView
            boolean r1 = r1.k(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.p0(int, boolean):androidx.recyclerview.widget.h3");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public boolean q0(int i16, int i17) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null || this.C) {
            return false;
        }
        int f92972n = layoutManager.getF92972n();
        boolean f116385r = this.f7579s.getF116385r();
        int i18 = this.f7576q1;
        int i19 = (f92972n == 0 || Math.abs(i16) < i18) ? 0 : i16;
        int i26 = (!f116385r || Math.abs(i17) < i18) ? 0 : i17;
        if (i19 == 0 && i26 == 0) {
            return false;
        }
        float f16 = i19;
        float f17 = i26;
        if (!dispatchNestedPreFling(f16, f17)) {
            boolean z16 = f92972n != 0 || f116385r;
            dispatchNestedFling(f16, f17, z16);
            r2 r2Var = this.f7574p1;
            if (r2Var != null && r2Var.a(i19, i26)) {
                return true;
            }
            if (z16) {
                if (f116385r) {
                    f92972n = (f92972n == true ? 1 : 0) | 2;
                }
                getScrollingChildHelper().j(f92972n, 1);
                int i27 = this.f7578r1;
                int i28 = -i27;
                int iMax = Math.max(i28, Math.min(i19, i27));
                int iMax2 = Math.max(i28, Math.min(i26, i27));
                g3 g3Var = this.f7586v1;
                g3Var.f7758m.setScrollState(2);
                g3Var.f7753e = 0;
                g3Var.f7752d = 0;
                g3Var.f7754f.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                g3Var.b();
                return true;
            }
        }
        return false;
    }

    public int r0(h3 h3Var) {
        if (h3Var.hasAnyOfTheFlags(524) || !h3Var.isBound()) {
            return -1;
        }
        c cVar = this.f7565g;
        int i16 = h3Var.mPosition;
        ArrayList arrayList = cVar.f7656b;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            b bVar = (b) arrayList.get(i17);
            int i18 = bVar.f7643a;
            if (i18 != 1) {
                if (i18 == 2) {
                    int i19 = bVar.f7644b;
                    if (i19 <= i16) {
                        int i26 = bVar.f7646d;
                        if (i19 + i26 > i16) {
                            return -1;
                        }
                        i16 -= i26;
                    } else {
                        continue;
                    }
                } else if (i18 == 8) {
                    int i27 = bVar.f7644b;
                    if (i27 == i16) {
                        i16 = bVar.f7646d;
                    } else {
                        if (i27 < i16) {
                            i16--;
                        }
                        if (bVar.f7646d <= i16) {
                            i16++;
                        }
                    }
                }
            } else if (bVar.f7644b <= i16) {
                i16 += bVar.f7646d;
            }
        }
        return i16;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z16) {
        h3 h3VarW0 = w0(view);
        if (h3VarW0 != null) {
            if (h3VarW0.isTmpDetached()) {
                h3VarW0.clearTmpDetachFlag();
            } else if (!h3VarW0.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + h3VarW0 + h0());
            }
        }
        view.clearAnimation();
        W(view);
        super.removeDetachedView(view, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f7579s.onRequestChildFocus(this, this.f7594y1, view, view2) && view2 != null) {
            V0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z16) {
        return this.f7579s.requestChildRectangleOnScreen(this, view, rect, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        ArrayList arrayList = this.f7585v;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((s2) arrayList.get(i16)).c(z16);
        }
        super.requestDisallowInterceptTouchEvent(z16);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.A != 0 || this.C) {
            this.B = true;
        } else {
            super.requestLayout();
        }
    }

    public long s0(h3 h3Var) {
        return this.f7577r.hasStableIds() ? h3Var.getItemId() : h3Var.mPosition;
    }

    @Override // android.view.View
    public void scrollBy(int i16, int i17) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager == null || this.C) {
            return;
        }
        boolean f92972n = layoutManager.getF92972n();
        boolean f116385r = this.f7579s.getF116385r();
        if (f92972n || f116385r) {
            if (!f92972n) {
                i16 = 0;
            }
            if (!f116385r) {
                i17 = 0;
            }
            X0(i16, i17, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i16, int i17) {
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (D0()) {
            int iA = accessibilityEvent != null ? h4.b.a(accessibilityEvent) : 0;
            this.E |= iA != 0 ? iA : 0;
            i = 1;
        }
        if (i != 0) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(j3 j3Var) {
        this.F1 = j3Var;
        g4.o1.l(this, j3Var);
    }

    public void setAdapter(c2 c2Var) {
        setLayoutFrozen(false);
        c2 c2Var2 = this.f7577r;
        y2 y2Var = this.f7562d;
        if (c2Var2 != null) {
            c2Var2.unregisterAdapterDataObserver(y2Var);
            this.f7577r.onDetachedFromRecyclerView(this);
        }
        Q0();
        c cVar = this.f7565g;
        cVar.l(cVar.f7656b);
        cVar.l(cVar.f7657c);
        cVar.f7660f = 0;
        c2 c2Var3 = this.f7577r;
        this.f7577r = c2Var;
        if (c2Var != null) {
            c2Var.registerAdapterDataObserver(y2Var);
            c2Var.onAttachedToRecyclerView(this);
        }
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            layoutManager.onAdapterChanged(c2Var3, this.f7577r);
        }
        w2 w2Var = this.f7563e;
        c2 c2Var4 = this.f7577r;
        w2Var.c();
        v2 v2VarE = w2Var.e();
        if (c2Var3 != null) {
            v2VarE.f7940b--;
        }
        if (v2VarE.f7940b == 0) {
            v2VarE.a();
        }
        if (c2Var4 != null) {
            v2VarE.f7940b++;
        }
        this.f7594y1.f7702f = true;
        O0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(f2 f2Var) {
        if (f2Var == this.G1) {
            return;
        }
        this.G1 = f2Var;
        setChildrenDrawingOrderEnabled(f2Var != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z16) {
        if (z16 != this.f7569m) {
            this.R = null;
            this.P = null;
            this.Q = null;
            this.N = null;
        }
        this.f7569m = z16;
        super.setClipToPadding(z16);
        if (this.f7595z) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(g2 g2Var) {
        g2Var.getClass();
        this.M = g2Var;
        this.R = null;
        this.P = null;
        this.Q = null;
        this.N = null;
    }

    public void setHasFixedSize(boolean z16) {
        this.f7592y = z16;
    }

    public void setItemAnimator(k2 k2Var) {
        k2 k2Var2 = this.S;
        if (k2Var2 != null) {
            k2Var2.k();
            this.S.f7807a = null;
        }
        this.S = k2Var;
        if (k2Var != null) {
            k2Var.f7807a = this.D1;
        }
    }

    public void setItemViewCacheSize(int i16) {
        w2 w2Var = this.f7563e;
        w2Var.f7958e = i16;
        w2Var.o();
    }

    public void setLayoutFrozen(boolean z16) {
        if (z16 != this.C) {
            Q("Do not setLayoutFrozen in layout or scroll");
            if (z16) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.C = true;
                this.D = true;
                e1();
                return;
            }
            this.C = false;
            if (this.B && this.f7579s != null && this.f7577r != null) {
                requestLayout();
            }
            this.B = false;
        }
    }

    public void setLayoutManager(LayoutManager layoutManager) {
        n nVar;
        RecyclerView recyclerView;
        if (layoutManager == this.f7579s) {
            return;
        }
        e1();
        if (this.f7579s != null) {
            k2 k2Var = this.S;
            if (k2Var != null) {
                k2Var.k();
            }
            this.f7579s.removeAndRecycleAllViews(this.f7563e);
            this.f7579s.removeAndRecycleScrapInt(this.f7563e);
            this.f7563e.c();
            if (this.f7589x) {
                this.f7579s.dispatchDetachedFromWindow(this, this.f7563e);
            }
            this.f7579s.setRecyclerView(null);
            this.f7579s = null;
        } else {
            this.f7563e.c();
        }
        o oVar = this.f7566h;
        oVar.f7860b.g();
        ArrayList arrayList = (ArrayList) oVar.f7861c;
        int size = arrayList.size();
        while (true) {
            size--;
            nVar = oVar.f7859a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            a2 a2Var = (a2) nVar;
            a2Var.getClass();
            h3 h3VarW0 = w0(view);
            if (h3VarW0 != null) {
                h3VarW0.onLeftHiddenState(a2Var.f7640a);
            }
            arrayList.remove(size);
        }
        a2 a2Var2 = (a2) nVar;
        int iA = a2Var2.a();
        int i16 = 0;
        while (true) {
            recyclerView = a2Var2.f7640a;
            if (i16 >= iA) {
                break;
            }
            View childAt = recyclerView.getChildAt(i16);
            recyclerView.W(childAt);
            childAt.clearAnimation();
            i16++;
        }
        recyclerView.removeAllViews();
        this.f7579s = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.mRecyclerView != null) {
                throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.mRecyclerView.h0());
            }
            layoutManager.setRecyclerView(this);
            if (this.f7589x) {
                this.f7579s.dispatchAttachedToWindow(this);
            }
        }
        this.f7563e.o();
        requestLayout();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z16) {
        getScrollingChildHelper().i(z16);
    }

    public void setOnFlingListener(r2 r2Var) {
        this.f7574p1 = r2Var;
    }

    @Deprecated
    public void setOnScrollListener(t2 t2Var) {
        this.f7596z1 = t2Var;
    }

    public void setPreserveFocusAfterLayout(boolean z16) {
        this.f7584u1 = z16;
    }

    public void setRecycledViewPool(v2 v2Var) {
        w2 w2Var = this.f7563e;
        if (w2Var.f7960g != null) {
            r1.f7940b--;
        }
        w2Var.f7960g = v2Var;
        if (v2Var == null || w2Var.f7962i.getAdapter() == null) {
            return;
        }
        w2Var.f7960g.f7940b++;
    }

    public void setRecyclerListener(x2 x2Var) {
        this.f7581t = x2Var;
    }

    void setScrollState(int i16) {
        if (i16 == this.T) {
            return;
        }
        this.T = i16;
        if (i16 != 2) {
            g3 g3Var = this.f7586v1;
            g3Var.f7758m.removeCallbacks(g3Var);
            g3Var.f7754f.abortAnimation();
            LayoutManager layoutManager = this.f7579s;
            if (layoutManager != null) {
                layoutManager.stopSmoothScroller();
            }
        }
        LayoutManager layoutManager2 = this.f7579s;
        if (layoutManager2 != null) {
            layoutManager2.onScrollStateChanged(i16);
        }
        K0(i16);
        t2 t2Var = this.f7596z1;
        if (t2Var != null) {
            t2Var.onScrollStateChanged(this, i16);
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
                ((t2) ((ArrayList) this.A1).get(size)).onScrollStateChanged(this, i16);
            }
        }
    }

    public void setScrollingTouchSlop(int i16) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i16 != 1) {
            this.f7568l1 = viewConfiguration.getScaledTouchSlop();
        } else {
            this.f7568l1 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(f3 f3Var) {
        this.f7563e.f7961h = f3Var;
    }

    public void smoothScrollBy(int i16, int i17) {
        a1(i16, i17, null);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i16) {
        return getScrollingChildHelper().j(i16, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().k(0);
    }

    public int t0(View view) {
        h3 h3VarW0 = w0(view);
        if (h3VarW0 != null) {
            return h3VarW0.getAdapterPosition();
        }
        return -1;
    }

    public int u0(View view) {
        h3 h3VarW0 = w0(view);
        if (h3VarW0 != null) {
            return h3VarW0.getLayoutPosition();
        }
        return -1;
    }

    public h3 v0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return w0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public void x0(View view, Rect rect) {
        y0(view, rect);
    }

    Rect z0(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        boolean z16 = layoutParams.f7599f;
        Rect rect = layoutParams.f7598e;
        if (!z16) {
            return rect;
        }
        e3 e3Var = this.f7594y1;
        if (e3Var.f7703g && (layoutParams.c() || layoutParams.f7597d.isInvalid())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f7583u;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            Rect rect2 = this.f7571o;
            rect2.set(0, 0, 0, 0);
            ((m2) arrayList.get(i16)).e(rect2, view, this, e3Var);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.f7599f = false;
        return rect;
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i16) throws NoSuchMethodException, SecurityException {
        float fA;
        char c16;
        int i17;
        TypedArray typedArray;
        char c17;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i16);
        this.f7562d = new y2(this);
        this.f7563e = new w2(this);
        this.f7567i = new a4();
        this.f7570n = new w1(this);
        this.f7571o = new Rect();
        this.f7572p = new Rect();
        this.f7575q = new RectF();
        this.f7583u = new ArrayList();
        this.f7585v = new ArrayList();
        this.A = 0;
        this.I = false;
        this.f7561J = false;
        this.K = 0;
        this.L = 0;
        this.M = new g2();
        this.S = new z();
        this.T = 0;
        this.U = -1;
        this.f7580s1 = Float.MIN_VALUE;
        this.f7582t1 = Float.MIN_VALUE;
        boolean z16 = true;
        this.f7584u1 = true;
        this.f7586v1 = new g3(this);
        this.f7591x1 = new p0();
        this.f7594y1 = new e3();
        this.B1 = false;
        this.C1 = false;
        l2 l2Var = new l2(this);
        this.D1 = l2Var;
        this.E1 = false;
        this.H1 = new int[2];
        this.J1 = new int[2];
        this.K1 = new int[2];
        this.L1 = new int[2];
        this.M1 = new int[2];
        this.N1 = new ArrayList();
        this.O1 = new x1(this);
        this.P1 = new z1(this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R1, i16, 0);
            this.f7569m = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f7569m = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f7568l1 = viewConfiguration.getScaledTouchSlop();
        int i18 = Build.VERSION.SDK_INT;
        if (i18 >= 26) {
            Method method = g4.r1.f235940a;
            fA = g4.p1.a(viewConfiguration);
        } else {
            fA = g4.r1.a(viewConfiguration, context);
        }
        this.f7580s1 = fA;
        this.f7582t1 = i18 >= 26 ? g4.p1.b(viewConfiguration) : g4.r1.a(viewConfiguration, context);
        this.f7576q1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7578r1 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.S.f7807a = l2Var;
        this.f7565g = new c(new b2(this));
        this.f7566h = new o(new a2(this));
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if ((i18 >= 26 ? g4.g1.c(this) : 0) == 0 && i18 >= 26) {
            g4.g1.m(this, 8);
        }
        if (g4.x0.c(this) == 0) {
            g4.x0.s(this, 1);
        }
        this.G = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new j3(this));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, d5.a.f208169a, i16, 0);
            String string = typedArrayObtainStyledAttributes2.getString(7);
            if (typedArrayObtainStyledAttributes2.getInt(1, -1) == -1) {
                setDescendantFocusability(262144);
            }
            if (typedArrayObtainStyledAttributes2.getBoolean(2, false)) {
                StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(5);
                Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(6);
                StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(3);
                Drawable drawable2 = typedArrayObtainStyledAttributes2.getDrawable(4);
                if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                    throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + h0());
                }
                Resources resources = getContext().getResources();
                c16 = 3;
                i17 = 4;
                typedArray = typedArrayObtainStyledAttributes2;
                c17 = 2;
                new n0(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.tencent.mm.R.dimen.x2), resources.getDimensionPixelSize(com.tencent.mm.R.dimen.x4), resources.getDimensionPixelOffset(com.tencent.mm.R.dimen.x3));
            } else {
                c16 = 3;
                i17 = 4;
                typedArray = typedArrayObtainStyledAttributes2;
                c17 = 2;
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
                        Class<? extends U> clsAsSubclass = (isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).loadClass(strTrim).asSubclass(LayoutManager.class);
                        try {
                            constructor = clsAsSubclass.getConstructor(S1);
                            objArr = new Object[i17];
                            objArr[0] = context;
                            objArr[1] = attributeSet;
                            objArr[c17] = Integer.valueOf(i16);
                            objArr[c16] = 0;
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
                        setLayoutManager((LayoutManager) constructor.newInstance(objArr));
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
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, Q1, i16, 0);
            z16 = typedArrayObtainStyledAttributes3.getBoolean(0, true);
            typedArrayObtainStyledAttributes3.recycle();
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z16);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: d */
        public h3 f7597d;

        /* renamed from: e */
        public final Rect f7598e;

        /* renamed from: f */
        public boolean f7599f;

        /* renamed from: g */
        public boolean f7600g;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7598e = new Rect();
            this.f7599f = true;
            this.f7600g = false;
        }

        public int a() {
            return this.f7597d.getAdapterPosition();
        }

        public int b() {
            return this.f7597d.getLayoutPosition();
        }

        public boolean c() {
            return this.f7597d.isUpdated();
        }

        public boolean d() {
            return this.f7597d.isRemoved();
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f7598e = new Rect();
            this.f7599f = true;
            this.f7600g = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7598e = new Rect();
            this.f7599f = true;
            this.f7600g = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7598e = new Rect();
            this.f7599f = true;
            this.f7600g = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.f7598e = new Rect();
            this.f7599f = true;
            this.f7600g = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.f7579s;
        if (layoutManager != null) {
            return layoutManager.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h0());
    }
}
