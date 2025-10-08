package androidx.appcompat.widget;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.OverScroller;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class ActionBarOverlayLayout extends ViewGroup implements w0, g4.l0 {
    public static final int[] H = {R.attr.f34905m, android.R.attr.windowContentOverlay};
    public h A;
    public OverScroller B;
    public ViewPropertyAnimator C;
    public final AnimatorListenerAdapter D;
    public final Runnable E;
    public final Runnable F;
    public final g4.m0 G;

    /* renamed from: d, reason: collision with root package name */
    public int f5168d;

    /* renamed from: e, reason: collision with root package name */
    public int f5169e;

    /* renamed from: f, reason: collision with root package name */
    public ContentFrameLayout f5170f;

    /* renamed from: g, reason: collision with root package name */
    public ActionBarContainer f5171g;

    /* renamed from: h, reason: collision with root package name */
    public x0 f5172h;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f5173i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5174m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5175n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5176o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f5177p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5178q;

    /* renamed from: r, reason: collision with root package name */
    public int f5179r;

    /* renamed from: s, reason: collision with root package name */
    public int f5180s;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f5181t;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f5182u;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f5183v;

    /* renamed from: w, reason: collision with root package name */
    public final Rect f5184w;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f5185x;

    /* renamed from: y, reason: collision with root package name */
    public final Rect f5186y;

    /* renamed from: z, reason: collision with root package name */
    public final Rect f5187z;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5169e = 0;
        this.f5181t = new Rect();
        this.f5182u = new Rect();
        this.f5183v = new Rect();
        this.f5184w = new Rect();
        this.f5185x = new Rect();
        this.f5186y = new Rect();
        this.f5187z = new Rect();
        this.D = new e(this);
        this.E = new f(this);
        this.F = new g(this);
        c(context);
        this.G = new g4.m0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.LayoutParams) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = r0
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = r0
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = r0
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            goto L36
        L35:
            r0 = r5
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.a(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    public void b() {
        removeCallbacks(this.E);
        removeCallbacks(this.F);
        ViewPropertyAnimator viewPropertyAnimator = this.C;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(H);
        this.f5168d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f5173i = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f5174m = context.getApplicationInfo().targetSdkVersion < 19;
        this.B = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void d(int i16) {
        f();
        if (i16 == 2) {
            this.f5172h.getClass();
        } else if (i16 == 5) {
            this.f5172h.getClass();
        } else {
            if (i16 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f5173i == null || this.f5174m) {
            return;
        }
        int bottom = this.f5171g.getVisibility() == 0 ? (int) (this.f5171g.getBottom() + this.f5171g.getTranslationY() + 0.5f) : 0;
        this.f5173i.setBounds(0, bottom, getWidth(), this.f5173i.getIntrinsicHeight() + bottom);
        this.f5173i.draw(canvas);
    }

    public void f() {
        x0 wrapper;
        if (this.f5170f == null) {
            this.f5170f = (ContentFrameLayout) findViewById(R.id.f39174eg);
            this.f5171g = (ActionBarContainer) findViewById(R.id.f39176ei);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.f39173ef);
            if (callbackFindViewById instanceof x0) {
                wrapper = (x0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f5172h = wrapper;
        }
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        f();
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.g(this);
        boolean zA = a(this.f5171g, rect, true, true, false, true);
        Rect rect2 = this.f5184w;
        rect2.set(rect);
        Method method = h3.f5463a;
        Rect rect3 = this.f5181t;
        if (method != null) {
            try {
                method.invoke(this, rect2, rect3);
            } catch (Exception unused) {
            }
        }
        Rect rect4 = this.f5185x;
        if (!rect4.equals(rect2)) {
            rect4.set(rect2);
            zA = true;
        }
        Rect rect5 = this.f5182u;
        if (!rect5.equals(rect3)) {
            rect5.set(rect3);
            zA = true;
        }
        if (zA) {
            requestLayout();
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f5171g;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        g4.m0 m0Var = this.G;
        return m0Var.f235916b | m0Var.f235915a;
    }

    public CharSequence getTitle() {
        f();
        return ((z2) this.f5172h).f5606a.getTitle();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.b1.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt = getChildAt(i26);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i27 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i28 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i27, i28, measuredWidth + i27, measuredHeight + i28);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int measuredHeight;
        f();
        measureChildWithMargins(this.f5171g, i16, 0, i17, 0);
        LayoutParams layoutParams = (LayoutParams) this.f5171g.getLayoutParams();
        int iMax = Math.max(0, this.f5171g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int iMax2 = Math.max(0, this.f5171g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f5171g.getMeasuredState());
        WeakHashMap weakHashMap = g4.o1.f235921a;
        boolean z16 = (g4.x0.g(this) & 256) != 0;
        if (z16) {
            measuredHeight = this.f5168d;
            if (this.f5176o && this.f5171g.getTabContainer() != null) {
                measuredHeight += this.f5168d;
            }
        } else {
            measuredHeight = this.f5171g.getVisibility() != 8 ? this.f5171g.getMeasuredHeight() : 0;
        }
        Rect rect = this.f5181t;
        Rect rect2 = this.f5183v;
        rect2.set(rect);
        Rect rect3 = this.f5184w;
        Rect rect4 = this.f5186y;
        rect4.set(rect3);
        if (this.f5175n || z16) {
            rect4.top += measuredHeight;
            rect4.bottom += 0;
        } else {
            rect2.top += measuredHeight;
            rect2.bottom += 0;
        }
        a(this.f5170f, this.f5183v, true, true, true, true);
        Rect rect5 = this.f5187z;
        if (!rect5.equals(rect4)) {
            rect5.set(rect4);
            this.f5170f.a(rect4);
        }
        measureChildWithMargins(this.f5170f, i16, 0, i17, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.f5170f.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f5170f.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f5170f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f5170f.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i16, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i17, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f16, float f17, boolean z16) {
        if (!this.f5177p || !z16) {
            return false;
        }
        this.B.fling(0, 0, 0, (int) f17, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.B.getFinalY() > this.f5171g.getHeight()) {
            b();
            ((g) this.F).run();
        } else {
            b();
            ((f) this.E).run();
        }
        this.f5178q = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f16, float f17) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i16, int i17, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i16, int i17, int i18, int i19) {
        int i26 = this.f5179r + i17;
        this.f5179r = i26;
        setActionBarHideOffset(i26);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i16) {
        this.G.a(view, view2, i16, 0);
        this.f5179r = getActionBarHideOffset();
        b();
        h hVar = this.A;
        if (hVar != null) {
            hVar.d();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i16) {
        if ((i16 & 2) == 0 || this.f5171g.getVisibility() != 0) {
            return false;
        }
        return this.f5177p;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f5177p && !this.f5178q) {
            if (this.f5179r <= this.f5171g.getHeight()) {
                b();
                postDelayed(this.E, 600L);
            } else {
                b();
                postDelayed(this.F, 600L);
            }
        }
        h hVar = this.A;
        if (hVar != null) {
            hVar.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i16) {
        super.onWindowSystemUiVisibilityChanged(i16);
        f();
        int i17 = this.f5180s ^ i16;
        this.f5180s = i16;
        boolean z16 = (i16 & 4) == 0;
        boolean z17 = (i16 & 256) != 0;
        h hVar = this.A;
        if (hVar != null) {
            hVar.f(!z17);
            if (z16 || !z17) {
                this.A.a();
            } else {
                this.A.c();
            }
        }
        if ((i17 & 256) == 0 || this.A == null) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.b1.c(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i16) {
        super.onWindowVisibilityChanged(i16);
        this.f5169e = i16;
        h hVar = this.A;
        if (hVar != null) {
            hVar.e(i16);
        }
    }

    public void setActionBarHideOffset(int i16) {
        b();
        this.f5171g.setTranslationY(-Math.max(0, Math.min(i16, this.f5171g.getHeight())));
    }

    public void setActionBarVisibilityCallback(h hVar) {
        this.A = hVar;
        if (getWindowToken() != null) {
            this.A.e(this.f5169e);
            int i16 = this.f5180s;
            if (i16 != 0) {
                onWindowSystemUiVisibilityChanged(i16);
                WeakHashMap weakHashMap = g4.o1.f235921a;
                g4.b1.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z16) {
        this.f5176o = z16;
    }

    public void setHideOnContentScrollEnabled(boolean z16) {
        if (z16 != this.f5177p) {
            this.f5177p = z16;
            if (z16) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i16) {
        f();
        ((z2) this.f5172h).e(i16);
    }

    public void setLogo(int i16) {
        f();
        z2 z2Var = (z2) this.f5172h;
        z2Var.f5611f = i16 != 0 ? h0.a.a(z2Var.a(), i16) : null;
        z2Var.h();
    }

    public void setOverlayMode(boolean z16) {
        this.f5175n = z16;
        this.f5174m = z16 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z16) {
    }

    public void setUiOptions(int i16) {
    }

    @Override // androidx.appcompat.widget.w0
    public void setWindowCallback(Window.Callback callback) {
        f();
        ((z2) this.f5172h).f5617l = callback;
    }

    @Override // androidx.appcompat.widget.w0
    public void setWindowTitle(CharSequence charSequence) {
        f();
        z2 z2Var = (z2) this.f5172h;
        if (z2Var.f5613h) {
            return;
        }
        z2Var.f5614i = charSequence;
        if ((z2Var.f5607b & 8) != 0) {
            z2Var.f5606a.setTitle(charSequence);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        f();
        z2 z2Var = (z2) this.f5172h;
        z2Var.f5610e = drawable;
        z2Var.h();
    }
}
