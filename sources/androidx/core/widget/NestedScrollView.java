package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import g4.f0;
import g4.g0;
import g4.i0;
import g4.k0;
import g4.m0;
import g4.o1;
import g4.r0;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class NestedScrollView extends FrameLayout implements k0, g0, r0 {
    public static final float H = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final m I = new m();

    /* renamed from: J, reason: collision with root package name */
    public static final int[] f6727J = {R.attr.fillViewport};
    public int A;
    public int B;
    public SavedState C;
    public final m0 D;
    public final i0 E;
    public float F;
    public o G;

    /* renamed from: d, reason: collision with root package name */
    public final float f6728d;

    /* renamed from: e, reason: collision with root package name */
    public long f6729e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f6730f;

    /* renamed from: g, reason: collision with root package name */
    public OverScroller f6731g;

    /* renamed from: h, reason: collision with root package name */
    public final EdgeEffect f6732h;

    /* renamed from: i, reason: collision with root package name */
    public final EdgeEffect f6733i;

    /* renamed from: m, reason: collision with root package name */
    public int f6734m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6735n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6736o;

    /* renamed from: p, reason: collision with root package name */
    public View f6737p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6738q;

    /* renamed from: r, reason: collision with root package name */
    public VelocityTracker f6739r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f6740s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6741t;

    /* renamed from: u, reason: collision with root package name */
    public int f6742u;

    /* renamed from: v, reason: collision with root package name */
    public int f6743v;

    /* renamed from: w, reason: collision with root package name */
    public int f6744w;

    /* renamed from: x, reason: collision with root package name */
    public int f6745x;

    /* renamed from: y, reason: collision with root package name */
    public final int[] f6746y;

    /* renamed from: z, reason: collision with root package name */
    public final int[] f6747z;

    /* loaded from: classes10.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new p();

        /* renamed from: d, reason: collision with root package name */
        public int f6748d;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f6748d = parcel.readInt();
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f6748d + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f6748d);
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.f35193hj);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.F == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.F = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.F;
    }

    public static boolean h(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && h((View) parent, view2);
    }

    @Override // g4.k0
    public void A(View view, int i16, int i17, int i18, int i19, int i26, int[] iArr) {
        k(i19, i26, iArr);
    }

    @Override // g4.j0
    public boolean C(View view, View view2, int i16, int i17) {
        return (i16 & 2) != 0;
    }

    public boolean a(int i16) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i16);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !i(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i16 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i16 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i16 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            q(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f6730f;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            q(b(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i16);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!i(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public int b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i16 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i17 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i16 - verticalFadingEdgeLength : i16;
        int i18 = rect.bottom;
        if (i18 > i17 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i17) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i16);
        }
        if (rect.top >= scrollY || i18 >= i17) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i17 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(android.view.KeyEvent r6) {
        /*
            r5 = this;
            android.graphics.Rect r0 = r5.f6730f
            r0.setEmpty()
            int r0 = r5.getChildCount()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L33
            android.view.View r0 = r5.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3
            int r0 = r0.getHeight()
            int r4 = r3.topMargin
            int r0 = r0 + r4
            int r3 = r3.bottomMargin
            int r0 = r0 + r3
            int r3 = r5.getHeight()
            int r4 = r5.getPaddingTop()
            int r3 = r3 - r4
            int r4 = r5.getPaddingBottom()
            int r3 = r3 - r4
            if (r0 <= r3) goto L33
            r0 = r1
            goto L34
        L33:
            r0 = r2
        L34:
            r3 = 130(0x82, float:1.82E-43)
            if (r0 != 0) goto L62
            boolean r0 = r5.isFocused()
            if (r0 == 0) goto L61
            int r6 = r6.getKeyCode()
            r0 = 4
            if (r6 == r0) goto L61
            android.view.View r6 = r5.findFocus()
            if (r6 != r5) goto L4c
            r6 = 0
        L4c:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r6 = r0.findNextFocus(r5, r6, r3)
            if (r6 == 0) goto L5f
            if (r6 == r5) goto L5f
            boolean r6 = r6.requestFocus(r3)
            if (r6 == 0) goto L5f
            goto L60
        L5f:
            r1 = r2
        L60:
            return r1
        L61:
            return r2
        L62:
            int r0 = r6.getAction()
            if (r0 != 0) goto Lc7
            int r0 = r6.getKeyCode()
            r1 = 19
            r4 = 33
            if (r0 == r1) goto Lb8
            r1 = 20
            if (r0 == r1) goto La8
            r1 = 62
            if (r0 == r1) goto L9d
            r6 = 92
            if (r0 == r6) goto L98
            r6 = 93
            if (r0 == r6) goto L93
            r6 = 122(0x7a, float:1.71E-43)
            if (r0 == r6) goto L8f
            r6 = 123(0x7b, float:1.72E-43)
            if (r0 == r6) goto L8b
            goto Lc7
        L8b:
            r5.n(r3)
            goto Lc7
        L8f:
            r5.n(r4)
            goto Lc7
        L93:
            boolean r2 = r5.f(r3)
            goto Lc7
        L98:
            boolean r2 = r5.f(r4)
            goto Lc7
        L9d:
            boolean r6 = r6.isShiftPressed()
            if (r6 == 0) goto La4
            r3 = r4
        La4:
            r5.n(r3)
            goto Lc7
        La8:
            boolean r6 = r6.isAltPressed()
            if (r6 == 0) goto Lb3
            boolean r2 = r5.f(r3)
            goto Lc7
        Lb3:
            boolean r2 = r5.a(r3)
            goto Lc7
        Lb8:
            boolean r6 = r6.isAltPressed()
            if (r6 == 0) goto Lc3
            boolean r2 = r5.f(r4)
            goto Lc7
        Lc3:
            boolean r2 = r5.a(r4)
        Lc7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.c(android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void computeScroll() {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.computeScroll():void");
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public void d(int i16) {
        if (getChildCount() > 0) {
            this.f6731g.fling(getScrollX(), getScrollY(), 0, i16, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            u(2, 1);
            this.B = getScrollY();
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || c(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f16, float f17, boolean z16) {
        return this.E.a(f16, f17, z16);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f16, float f17) {
        return this.E.b(f16, f17);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i16, int i17, int[] iArr, int[] iArr2) {
        return this.E.d(i16, i17, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i16, int i17, int i18, int i19, int[] iArr) {
        return this.E.e(i16, i17, i18, i19, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f6732h;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (n.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft() + 0;
            } else {
                paddingLeft = 0;
            }
            if (n.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                WeakHashMap weakHashMap = o1.f235921a;
                x0.k(this);
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f6733i;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (n.a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = 0 + getPaddingLeft();
        }
        if (n.a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            WeakHashMap weakHashMap2 = o1.f235921a;
            x0.k(this);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // g4.j0
    public void e(View view, View view2, int i16, int i17) {
        this.D.a(view, view2, i16, i17);
        u(2, i17);
    }

    public boolean f(int i16) {
        int childCount;
        boolean z16 = i16 == 130;
        int height = getHeight();
        Rect rect = this.f6730f;
        rect.top = 0;
        rect.bottom = height;
        if (z16 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            rect.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            rect.top = rect.bottom - height;
        }
        return p(i16, rect.top, rect.bottom);
    }

    @Override // g4.j0
    public void g(View view, int i16) {
        this.D.b(view, i16);
        o(i16);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        m0 m0Var = this.D;
        return m0Var.f235916b | m0Var.f235915a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.E.h(0);
    }

    public final boolean i(View view, int i16, int i17) {
        Rect rect = this.f6730f;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i16 >= getScrollY() && rect.top - i16 <= getScrollY() + i17;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.E.f235894d;
    }

    @Override // g4.j0
    public void j(View view, int i16, int i17, int i18, int i19, int i26) {
        k(i19, i26, null);
    }

    public final void k(int i16, int i17, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i16);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.E.f(0, scrollY2, 0, i16 - scrollY2, null, i17, iArr);
    }

    public final void l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6745x) {
            int i16 = actionIndex == 0 ? 1 : 0;
            this.f6734m = (int) motionEvent.getY(i16);
            this.f6745x = motionEvent.getPointerId(i16);
            VelocityTracker velocityTracker = this.f6739r;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean m(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16) {
        boolean z17;
        boolean z18;
        int overScrollMode = getOverScrollMode();
        boolean z19 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z26 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z27 = overScrollMode == 0 || (overScrollMode == 1 && z19);
        boolean z28 = overScrollMode == 0 || (overScrollMode == 1 && z26);
        int i36 = i18 + i16;
        int i37 = !z27 ? 0 : i28;
        int i38 = i19 + i17;
        int i39 = !z28 ? 0 : i29;
        int i46 = -i37;
        int i47 = i37 + i26;
        int i48 = -i39;
        int i49 = i39 + i27;
        if (i36 > i47) {
            i36 = i47;
            z17 = true;
        } else if (i36 < i46) {
            z17 = true;
            i36 = i46;
        } else {
            z17 = false;
        }
        if (i38 > i49) {
            i38 = i49;
            z18 = true;
        } else if (i38 < i48) {
            z18 = true;
            i38 = i48;
        } else {
            z18 = false;
        }
        if (z18 && !this.E.h(1)) {
            this.f6731g.springBack(i36, i38, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i36, i38, z17, z18);
        return z17 || z18;
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i16, int i17) {
        view.measure(ViewGroup.getChildMeasureSpec(i16, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i16, int i17, int i18, int i19) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i16, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i17, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public boolean n(int i16) {
        boolean z16 = i16 == 130;
        int height = getHeight();
        Rect rect = this.f6730f;
        if (z16) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            rect.top = getScrollY() - height;
            if (rect.top < 0) {
                rect.top = 0;
            }
        }
        int i17 = rect.top;
        int i18 = height + i17;
        rect.bottom = i18;
        return p(i16, i17, i18);
    }

    @Override // g4.g0
    public void o(int i16) {
        this.E.k(i16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6736o = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int width;
        float axisValue;
        if (motionEvent.getAction() != 8 || this.f6738q) {
            return false;
        }
        if (f0.a(motionEvent, 2)) {
            axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
        } else if (f0.a(motionEvent, 4194304)) {
            float axisValue2 = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            axisValue = axisValue2;
        } else {
            width = 0;
            axisValue = 0.0f;
        }
        if (axisValue == 0.0f) {
            return false;
        }
        q(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, f0.a(motionEvent, 8194));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int measuredHeight;
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = 0;
        this.f6735n = false;
        View view = this.f6737p;
        if (view != null && h(view, this)) {
            View view2 = this.f6737p;
            Rect rect = this.f6730f;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        this.f6737p = null;
        if (!this.f6736o) {
            if (this.C != null) {
                scrollTo(getScrollX(), this.C.f6748d);
                this.C = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i19 - i17) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i26 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i26 != scrollY) {
                scrollTo(getScrollX(), i26);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f6736o = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f6740s && View.MeasureSpec.getMode(i17) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i16, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f16, float f17, boolean z16) {
        if (z16) {
            return false;
        }
        dispatchNestedFling(0.0f, f17, true);
        d((int) f17);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f16, float f17) {
        return dispatchNestedPreFling(f16, f17);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i16, int i17, int[] iArr) {
        s(view, i16, i17, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i16, int i17, int i18, int i19) {
        k(i19, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i16) {
        e(view, view2, i16, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i16, int i17, boolean z16, boolean z17) {
        super.scrollTo(i16, i17);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i16, Rect rect) {
        if (i16 == 2) {
            i16 = 130;
        } else if (i16 == 1) {
            i16 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i16) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i16);
        if (viewFindNextFocus == null || (true ^ i(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i16, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.C = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6748d = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        o oVar = this.G;
        if (oVar != null) {
            oVar.a(this, i16, i17, i18, i19);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !i(viewFindFocus, 0, i19)) {
            return;
        }
        Rect rect = this.f6730f;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iB = b(rect);
        if (iB != 0) {
            if (this.f6741t) {
                t(0, iB, 250, false);
            } else {
                scrollBy(0, iB);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i16) {
        return C(view, view2, i16, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        g(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p(int r18, int r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            int r4 = r17.getHeight()
            int r5 = r17.getScrollY()
            int r4 = r4 + r5
            r6 = 33
            if (r1 != r6) goto L17
            r6 = 1
            goto L18
        L17:
            r6 = 0
        L18:
            r9 = 2
            java.util.ArrayList r9 = r0.getFocusables(r9)
            int r10 = r9.size()
            r11 = 0
            r12 = 0
            r13 = 0
        L24:
            if (r12 >= r10) goto L6c
            java.lang.Object r14 = r9.get(r12)
            android.view.View r14 = (android.view.View) r14
            int r15 = r14.getTop()
            int r7 = r14.getBottom()
            if (r2 >= r7) goto L69
            if (r15 >= r3) goto L69
            if (r2 >= r15) goto L3f
            if (r7 >= r3) goto L3f
            r16 = 1
            goto L41
        L3f:
            r16 = 0
        L41:
            if (r11 != 0) goto L47
            r11 = r14
            r13 = r16
            goto L69
        L47:
            if (r6 == 0) goto L4f
            int r8 = r11.getTop()
            if (r15 < r8) goto L57
        L4f:
            if (r6 != 0) goto L59
            int r8 = r11.getBottom()
            if (r7 <= r8) goto L59
        L57:
            r7 = 1
            goto L5a
        L59:
            r7 = 0
        L5a:
            if (r13 == 0) goto L61
            if (r16 == 0) goto L69
            if (r7 == 0) goto L69
            goto L68
        L61:
            if (r16 == 0) goto L66
            r11 = r14
            r13 = 1
            goto L69
        L66:
            if (r7 == 0) goto L69
        L68:
            r11 = r14
        L69:
            int r12 = r12 + 1
            goto L24
        L6c:
            if (r11 != 0) goto L6f
            r11 = r0
        L6f:
            if (r2 < r5) goto L75
            if (r3 > r4) goto L75
            r7 = 0
            goto L81
        L75:
            if (r6 == 0) goto L79
            int r2 = r2 - r5
            goto L7b
        L79:
            int r2 = r3 - r4
        L7b:
            r3 = 0
            r4 = 1
            r0.q(r2, r3, r4, r4)
            r7 = r4
        L81:
            android.view.View r2 = r17.findFocus()
            if (r11 == r2) goto L8a
            r11.requestFocus(r1)
        L8a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.p(int, int, int):boolean");
    }

    public final int q(int i16, int i17, int i18, boolean z16) {
        int i19;
        int i26;
        if (i18 == 1) {
            u(2, i18);
        }
        boolean zD = this.E.d(0, i16, this.f6747z, this.f6746y, i18);
        boolean z17 = false;
        int[] iArr = this.f6747z;
        int[] iArr2 = this.f6746y;
        if (zD) {
            i19 = i16 - iArr[1];
            i26 = iArr2[1] + 0;
        } else {
            i19 = i16;
            i26 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z18 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z16;
        boolean z19 = m(0, i19, 0, scrollY, 0, scrollRange, 0, 0, true) && !this.E.h(i18);
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        this.E.f(0, scrollY2, 0, i19 - scrollY2, this.f6746y, i18, iArr);
        int i27 = i26 + iArr2[1];
        int i28 = i19 - iArr[1];
        int i29 = scrollY + i28;
        EdgeEffect edgeEffect = this.f6733i;
        EdgeEffect edgeEffect2 = this.f6732h;
        if (i29 < 0) {
            if (z18) {
                i.d(edgeEffect2, (-i28) / getHeight(), i17 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i29 > scrollRange && z18) {
            i.d(edgeEffect, i28 / getHeight(), 1.0f - (i17 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z17 = z19;
        } else {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
        if (z17 && i18 == 0) {
            this.f6739r.clear();
        }
        if (i18 == 1) {
            o(i18);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i27;
    }

    public final boolean r(EdgeEffect edgeEffect, int i16) {
        if (i16 > 0) {
            return true;
        }
        float fA = i.a(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i16) * 0.35f;
        float f16 = this.f6728d * 0.015f;
        double dLog = Math.log(fAbs / f16);
        double d16 = H;
        return ((float) (((double) f16) * Math.exp((d16 / (d16 - 1.0d)) * dLog))) < fA;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f6735n) {
            this.f6737p = view2;
        } else {
            Rect rect = this.f6730f;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z16) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iB = b(rect);
        boolean z17 = iB != 0;
        if (z17) {
            if (z16) {
                scrollBy(0, iB);
            } else {
                t(0, iB, 250, false);
            }
        }
        return z17;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        VelocityTracker velocityTracker;
        if (z16 && (velocityTracker = this.f6739r) != null) {
            velocityTracker.recycle();
            this.f6739r = null;
        }
        super.requestDisallowInterceptTouchEvent(z16);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f6735n = true;
        super.requestLayout();
    }

    @Override // g4.j0
    public void s(View view, int i16, int i17, int[] iArr, int i18) {
        this.E.d(i16, i17, iArr, null, i18);
    }

    @Override // android.view.View
    public void scrollTo(int i16, int i17) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i16 < 0) {
                i16 = 0;
            } else if (width + i16 > width2) {
                i16 = width2 - width;
            }
            if (height >= height2 || i17 < 0) {
                i17 = 0;
            } else if (height + i17 > height2) {
                i17 = height2 - height;
            }
            if (i16 == getScrollX() && i17 == getScrollY()) {
                return;
            }
            super.scrollTo(i16, i17);
        }
    }

    public void setFillViewport(boolean z16) {
        if (z16 != this.f6740s) {
            this.f6740s = z16;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z16) {
        this.E.i(z16);
    }

    public void setOnScrollChangeListener(o oVar) {
        this.G = oVar;
    }

    public void setSmoothScrollingEnabled(boolean z16) {
        this.f6741t = z16;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i16) {
        return u(i16, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        o(0);
    }

    public final void t(int i16, int i17, int i18, boolean z16) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f6729e > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f6731g.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i17 + scrollY, Math.max(0, height - height2))) - scrollY, i18);
            if (z16) {
                u(2, 1);
            } else {
                o(1);
            }
            this.B = getScrollY();
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        } else {
            if (!this.f6731g.isFinished()) {
                this.f6731g.abortAnimation();
                o(1);
            }
            scrollBy(i16, i17);
        }
        this.f6729e = AnimationUtils.currentAnimationTimeMillis();
    }

    public boolean u(int i16, int i17) {
        return this.E.j(i16, i17);
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z16;
        EdgeEffect edgeEffect = this.f6732h;
        if (i.a(edgeEffect) != 0.0f) {
            i.d(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z16 = true;
        } else {
            z16 = false;
        }
        EdgeEffect edgeEffect2 = this.f6733i;
        if (i.a(edgeEffect2) == 0.0f) {
            return z16;
        }
        i.d(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f6730f = new Rect();
        this.f6735n = true;
        this.f6736o = false;
        this.f6737p = null;
        this.f6738q = false;
        this.f6741t = true;
        this.f6745x = -1;
        this.f6746y = new int[2];
        this.f6747z = new int[2];
        int i17 = Build.VERSION.SDK_INT;
        this.f6732h = i17 >= 31 ? h.a(context, attributeSet) : new EdgeEffect(context);
        this.f6733i = i17 >= 31 ? h.a(context, attributeSet) : new EdgeEffect(context);
        this.f6728d = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f6731g = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f6742u = viewConfiguration.getScaledTouchSlop();
        this.f6743v = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6744w = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6727J, i16, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.D = new m0(this);
        this.E = new i0(this);
        setNestedScrollingEnabled(true);
        o1.l(this, I);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16) {
        if (getChildCount() <= 0) {
            super.addView(view, i16);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i16, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
