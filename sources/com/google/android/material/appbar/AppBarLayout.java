package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.tencent.mm.R;
import g4.a1;
import g4.d1;
import g4.o1;
import g4.v2;
import g4.x0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import v9.d0;

@androidx.coordinatorlayout.widget.b(Behavior.class)
/* loaded from: classes12.dex */
public class AppBarLayout extends LinearLayout {

    /* renamed from: d */
    public int f25907d;

    /* renamed from: e */
    public int f25908e;

    /* renamed from: f */
    public int f25909f;

    /* renamed from: g */
    public boolean f25910g;

    /* renamed from: h */
    public int f25911h;

    /* renamed from: i */
    public v2 f25912i;

    /* renamed from: m */
    public List f25913m;

    /* renamed from: n */
    public boolean f25914n;

    /* renamed from: o */
    public boolean f25915o;

    /* renamed from: p */
    public boolean f25916p;

    /* renamed from: q */
    public int[] f25917q;

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public View A(List list) {
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                View view = (View) list.get(i16);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public float B(View view) {
            int i16;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.Behavior behavior = ((androidx.coordinatorlayout.widget.c) appBarLayout.getLayoutParams()).f6681a;
                int iX = behavior instanceof BaseBehavior ? ((BaseBehavior) behavior).x() : 0;
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iX > downNestedPreScrollRange) && (i16 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iX / i16) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public int C(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : view.getMeasuredHeight();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            int iB;
            CoordinatorLayout.Behavior behavior = ((androidx.coordinatorlayout.widget.c) view2.getLayoutParams()).f6681a;
            if (behavior instanceof BaseBehavior) {
                int bottom = (view2.getBottom() - view.getTop()) + ((BaseBehavior) behavior).f25918p + this.f25962h;
                if (this.f25963i == 0) {
                    iB = 0;
                } else {
                    float fB = B(view2);
                    int i16 = this.f25963i;
                    iB = a4.a.b((int) (fB * i16), 0, i16);
                }
                int i17 = bottom - iB;
                WeakHashMap weakHashMap = o1.f235921a;
                view.offsetTopAndBottom(i17);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f25916p) {
                    boolean z16 = view.getScrollY() > 0;
                    if (appBarLayout.f25915o != z16) {
                        appBarLayout.f25915o = z16;
                        appBarLayout.refreshDrawableState();
                    }
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean o(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z16) {
            AppBarLayout appBarLayout;
            ArrayList arrayList = (ArrayList) coordinatorLayout.l(view);
            int size = arrayList.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    appBarLayout = null;
                    break;
                }
                View view2 = (View) arrayList.get(i16);
                if (view2 instanceof AppBarLayout) {
                    appBarLayout = (AppBarLayout) view2;
                    break;
                }
                i16++;
            }
            if (appBarLayout != null) {
                rect.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect2 = this.f25960f;
                rect2.set(0, 0, width, height);
                if (!rect2.contains(rect)) {
                    appBarLayout.d(false, !z16, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296768r);
            this.f25963i = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Finally extract failed */
    public AppBarLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f25907d = -1;
        this.f25908e = -1;
        this.f25909f = -1;
        this.f25911h = 0;
        setOrientation(1);
        int i16 = Build.VERSION.SDK_INT;
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        Context context2 = getContext();
        TypedArray typedArrayD = d0.d(context2, attributeSet, m.f25980a, 0, R.style.v1, new int[0]);
        try {
            if (typedArrayD.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context2, typedArrayD.getResourceId(0, 0)));
            }
            typedArrayD.recycle();
            TypedArray typedArrayD2 = d0.d(context, attributeSet, l9.a.f296751a, 0, R.style.v1, new int[0]);
            Drawable drawable = typedArrayD2.getDrawable(0);
            WeakHashMap weakHashMap = o1.f235921a;
            x0.q(this, drawable);
            if (typedArrayD2.hasValue(4)) {
                d(typedArrayD2.getBoolean(4, false), false, false);
            }
            if (typedArrayD2.hasValue(3)) {
                m.a(this, typedArrayD2.getDimensionPixelSize(3, 0));
            }
            if (i16 >= 26) {
                if (typedArrayD2.hasValue(2)) {
                    setKeyboardNavigationCluster(typedArrayD2.getBoolean(2, false));
                }
                if (typedArrayD2.hasValue(1)) {
                    setTouchscreenBlocksFocus(typedArrayD2.getBoolean(1, false));
                }
            }
            this.f25916p = typedArrayD2.getBoolean(5, false);
            typedArrayD2.recycle();
            d1.u(this, new a(this));
        } catch (Throwable th6) {
            typedArrayD.recycle();
            throw th6;
        }
    }

    public void a(e eVar) {
        if (this.f25913m == null) {
            this.f25913m = new ArrayList();
        }
        if (eVar == null || this.f25913m.contains(eVar)) {
            return;
        }
        this.f25913m.add(eVar);
    }

    public void b(int i16) {
        List list = this.f25913m;
        if (list != null) {
            int size = ((ArrayList) list).size();
            for (int i17 = 0; i17 < size; i17++) {
                e eVar = (e) ((ArrayList) this.f25913m).get(i17);
                if (eVar != null) {
                    eVar.a(this, i16);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: c */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void d(boolean z16, boolean z17, boolean z18) {
        this.f25911h = (z16 ? 1 : 2) | (z17 ? 4 : 0) | (z18 ? 8 : 0);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    public int getDownNestedPreScrollRange() {
        int topInset;
        int i16 = this.f25908e;
        if (i16 != -1) {
            return i16;
        }
        int iD = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i17 = layoutParams.f25929a;
            if ((i17 & 5) != 5) {
                if (iD > 0) {
                    break;
                }
            } else {
                int i18 = iD + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                if ((i17 & 8) != 0) {
                    WeakHashMap weakHashMap = o1.f235921a;
                    iD = i18 + x0.d(childAt);
                } else {
                    if ((i17 & 2) != 0) {
                        WeakHashMap weakHashMap2 = o1.f235921a;
                        topInset = x0.d(childAt);
                    } else {
                        topInset = getTopInset();
                    }
                    iD = i18 + (measuredHeight - topInset);
                }
            }
        }
        int iMax = Math.max(0, iD);
        this.f25908e = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i16 = this.f25909f;
        if (i16 != -1) {
            return i16;
        }
        int childCount = getChildCount();
        int i17 = 0;
        int iD = 0;
        while (true) {
            if (i17 >= childCount) {
                break;
            }
            View childAt = getChildAt(i17);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
            int i18 = layoutParams.f25929a;
            if ((i18 & 1) == 0) {
                break;
            }
            iD += measuredHeight;
            if ((i18 & 2) != 0) {
                WeakHashMap weakHashMap = o1.f235921a;
                iD -= x0.d(childAt) + getTopInset();
                break;
            }
            i17++;
        }
        int iMax = Math.max(0, iD);
        this.f25909f = iMax;
        return iMax;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = o1.f235921a;
        int iD = x0.d(this);
        if (iD == 0) {
            int childCount = getChildCount();
            iD = childCount >= 1 ? x0.d(getChildAt(childCount - 1)) : 0;
            if (iD == 0) {
                return getHeight() / 3;
            }
        }
        return (iD * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f25911h;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        v2 v2Var = this.f25912i;
        if (v2Var != null) {
            return v2Var.e();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i16 = this.f25907d;
        if (i16 != -1) {
            return i16;
        }
        int childCount = getChildCount();
        int i17 = 0;
        int iD = 0;
        while (true) {
            if (i17 >= childCount) {
                break;
            }
            View childAt = getChildAt(i17);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i18 = layoutParams.f25929a;
            if ((i18 & 1) == 0) {
                break;
            }
            iD += measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
            if ((i18 & 2) != 0) {
                WeakHashMap weakHashMap = o1.f235921a;
                iD -= x0.d(childAt);
                break;
            }
            i17++;
        }
        int iMax = Math.max(0, iD - getTopInset());
        this.f25907d = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i16) {
        if (this.f25917q == null) {
            this.f25917q = new int[4];
        }
        int[] iArr = this.f25917q;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i16 + iArr.length);
        boolean z16 = this.f25914n;
        iArr[0] = z16 ? R.attr.j0 : -2130969896;
        iArr[1] = (z16 && this.f25915o) ? R.attr.j1 : -2130969897;
        iArr[2] = z16 ? R.attr.iz : -2130969895;
        iArr[3] = (z16 && this.f25915o) ? R.attr.iy : -2130969894;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0055  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        /*
            r1 = this;
            super.onLayout(r2, r3, r4, r5, r6)
            r2 = -1
            r1.f25907d = r2
            r1.f25908e = r2
            r1.f25909f = r2
            r2 = 0
            r1.f25910g = r2
            int r3 = r1.getChildCount()
            r4 = r2
        L12:
            r5 = 1
            if (r4 >= r3) goto L29
            android.view.View r6 = r1.getChildAt(r4)
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$LayoutParams r6 = (com.google.android.material.appbar.AppBarLayout.LayoutParams) r6
            android.view.animation.Interpolator r6 = r6.f25930b
            if (r6 == 0) goto L26
            r1.f25910g = r5
            goto L29
        L26:
            int r4 = r4 + 1
            goto L12
        L29:
            boolean r3 = r1.f25916p
            if (r3 != 0) goto L55
            int r3 = r1.getChildCount()
            r4 = r2
        L32:
            if (r4 >= r3) goto L52
            android.view.View r6 = r1.getChildAt(r4)
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$LayoutParams r6 = (com.google.android.material.appbar.AppBarLayout.LayoutParams) r6
            int r6 = r6.f25929a
            r0 = r6 & 1
            if (r0 != r5) goto L4a
            r6 = r6 & 10
            if (r6 == 0) goto L4a
            r6 = r5
            goto L4b
        L4a:
            r6 = r2
        L4b:
            if (r6 == 0) goto L4f
            r3 = r5
            goto L53
        L4f:
            int r4 = r4 + 1
            goto L32
        L52:
            r3 = r2
        L53:
            if (r3 == 0) goto L56
        L55:
            r2 = r5
        L56:
            boolean r3 = r1.f25914n
            if (r3 == r2) goto L5f
            r1.f25914n = r2
            r1.refreshDrawableState()
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f25907d = -1;
        this.f25908e = -1;
        this.f25909f = -1;
    }

    public void setExpanded(boolean z16) {
        WeakHashMap weakHashMap = o1.f235921a;
        d(z16, a1.c(this), true);
    }

    public void setLiftOnScroll(boolean z16) {
        this.f25916p = z16;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i16) {
        if (i16 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i16);
    }

    @Deprecated
    public void setTargetElevation(float f16) throws Resources.NotFoundException {
        m.a(this, f16);
    }

    public static class BaseBehavior<T extends AppBarLayout> extends HeaderBehavior<T> {

        /* renamed from: p */
        public int f25918p;

        /* renamed from: q */
        public int f25919q;

        /* renamed from: r */
        public ValueAnimator f25920r;

        /* renamed from: s */
        public int f25921s;

        /* renamed from: t */
        public boolean f25922t;

        /* renamed from: u */
        public float f25923u;

        /* renamed from: v */
        public WeakReference f25924v;

        /* renamed from: w */
        public c f25925w;

        /* loaded from: classes10.dex */
        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new d();

            /* renamed from: f */
            public int f25926f;

            /* renamed from: g */
            public float f25927g;

            /* renamed from: h */
            public boolean f25928h;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f25926f = parcel.readInt();
                this.f25927g = parcel.readFloat();
                this.f25928h = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i16) {
                parcel.writeParcelable(this.f6787d, i16);
                parcel.writeInt(this.f25926f);
                parcel.writeFloat(this.f25927g);
                parcel.writeByte(this.f25928h ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
            this.f25921s = -1;
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        public boolean A(View view) {
            View view2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            c cVar = this.f25925w;
            if (cVar != null) {
                return cVar.a(appBarLayout);
            }
            WeakReference weakReference = this.f25924v;
            return weakReference == null || !((view2 = (View) weakReference.get()) == null || !view2.isShown() || view2.canScrollVertically(-1));
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        public int B(View view) {
            return -((AppBarLayout) view).getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        public int C(View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        public void D(CoordinatorLayout coordinatorLayout, View view) {
            L(coordinatorLayout, (AppBarLayout) view);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        public int F(CoordinatorLayout coordinatorLayout, View view, int i16, int i17, int i18) {
            int iSignum;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iX = x();
            int topInset = 0;
            if (i17 == 0 || iX < i17 || iX > i18) {
                this.f25918p = 0;
                return 0;
            }
            int iB = a4.a.b(i16, i17, i18);
            if (iX == iB) {
                return 0;
            }
            if (appBarLayout.f25910g) {
                int iAbs = Math.abs(iB);
                int childCount = appBarLayout.getChildCount();
                int i19 = 0;
                while (true) {
                    if (i19 >= childCount) {
                        break;
                    }
                    View childAt = appBarLayout.getChildAt(i19);
                    LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                    Interpolator interpolator = layoutParams.f25930b;
                    if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                        i19++;
                    } else if (interpolator != null) {
                        int i26 = layoutParams.f25929a;
                        if ((i26 & 1) != 0) {
                            topInset = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                            if ((i26 & 2) != 0) {
                                WeakHashMap weakHashMap = o1.f235921a;
                                topInset -= x0.d(childAt);
                            }
                        }
                        WeakHashMap weakHashMap2 = o1.f235921a;
                        if (x0.b(childAt)) {
                            topInset -= appBarLayout.getTopInset();
                        }
                        if (topInset > 0) {
                            float f16 = topInset;
                            iSignum = Integer.signum(iB) * (childAt.getTop() + Math.round(f16 * interpolator.getInterpolation((iAbs - childAt.getTop()) / f16)));
                        }
                    }
                }
                iSignum = iB;
            } else {
                iSignum = iB;
            }
            boolean z16 = super.z(iSignum);
            int i27 = iX - iB;
            this.f25918p = iB - iSignum;
            if (!z16 && appBarLayout.f25910g) {
                coordinatorLayout.i(appBarLayout);
            }
            appBarLayout.b(super.w());
            M(coordinatorLayout, appBarLayout, iB, iB < iX ? -1 : 1, false);
            return i27;
        }

        public final void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i16, float f16) {
            int iAbs = Math.abs(x() - i16);
            float fAbs = Math.abs(f16);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iX = x();
            if (iX == i16) {
                ValueAnimator valueAnimator = this.f25920r;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f25920r.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f25920r;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f25920r = valueAnimator3;
                valueAnimator3.setInterpolator(m9.a.f303592e);
                this.f25920r.addUpdateListener(new b(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f25920r.setDuration(Math.min(iRound, 600));
            this.f25920r.setIntValues(iX, i16);
            this.f25920r.start();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: H */
        public boolean f(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i16) {
            int iRound;
            super.f(coordinatorLayout, appBarLayout, i16);
            int pendingAction = appBarLayout.getPendingAction();
            int i17 = this.f25921s;
            if (i17 >= 0 && (pendingAction & 8) == 0) {
                View childAt = appBarLayout.getChildAt(i17);
                int i18 = -childAt.getBottom();
                if (this.f25922t) {
                    WeakHashMap weakHashMap = o1.f235921a;
                    iRound = x0.d(childAt) + appBarLayout.getTopInset();
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f25923u);
                }
                E(coordinatorLayout, appBarLayout, i18 + iRound);
            } else if (pendingAction != 0) {
                boolean z16 = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i19 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z16) {
                        G(coordinatorLayout, appBarLayout, i19, 0.0f);
                    } else {
                        E(coordinatorLayout, appBarLayout, i19);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z16) {
                        G(coordinatorLayout, appBarLayout, 0, 0.0f);
                    } else {
                        E(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.f25911h = 0;
            this.f25921s = -1;
            super.z(a4.a.b(super.w(), -appBarLayout.getTotalScrollRange(), 0));
            M(coordinatorLayout, appBarLayout, super.w(), 0, true);
            appBarLayout.b(super.w());
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: I */
        public void k(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i16, int i17, int[] iArr, int i18) {
            int i19;
            int downNestedPreScrollRange;
            if (i17 != 0) {
                if (i17 < 0) {
                    i19 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i19;
                } else {
                    i19 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i26 = i19;
                int i27 = downNestedPreScrollRange;
                if (i26 != i27) {
                    iArr[1] = F(coordinatorLayout, appBarLayout, x() - i17, i26, i27);
                    if (i18 == 1) {
                        int iX = x();
                        if ((i17 >= 0 || iX != 0) && (i17 <= 0 || iX != (-appBarLayout.getDownNestedScrollRange()))) {
                            return;
                        }
                        o1.o(view, 1);
                    }
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: J */
        public void m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i16, int i17, int i18, int i19, int i26) {
            if (i19 < 0) {
                F(coordinatorLayout, appBarLayout, x() - i19, -appBarLayout.getDownNestedScrollRange(), 0);
                if (i26 == 1) {
                    int iX = x();
                    if ((i19 < 0 && iX == 0) || (i19 > 0 && iX == (-appBarLayout.getDownNestedScrollRange()))) {
                        o1.o(view, 1);
                    }
                }
            }
            if (appBarLayout.f25916p) {
                boolean z16 = view.getScrollY() > 0;
                if (appBarLayout.f25915o != z16) {
                    appBarLayout.f25915o = z16;
                    appBarLayout.refreshDrawableState();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0029  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: K */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean s(androidx.coordinatorlayout.widget.CoordinatorLayout r2, com.google.android.material.appbar.AppBarLayout r3, android.view.View r4, android.view.View r5, int r6, int r7) {
            /*
                r1 = this;
                r5 = r6 & 2
                r6 = 0
                if (r5 == 0) goto L2a
                boolean r5 = r3.f25916p
                r0 = 1
                if (r5 != 0) goto L29
                int r5 = r3.getTotalScrollRange()
                if (r5 == 0) goto L12
                r5 = r0
                goto L13
            L12:
                r5 = r6
            L13:
                if (r5 == 0) goto L26
                int r2 = r2.getHeight()
                int r4 = r4.getHeight()
                int r2 = r2 - r4
                int r3 = r3.getHeight()
                if (r2 > r3) goto L26
                r2 = r0
                goto L27
            L26:
                r2 = r6
            L27:
                if (r2 == 0) goto L2a
            L29:
                r6 = r0
            L2a:
                if (r6 == 0) goto L33
                android.animation.ValueAnimator r2 = r1.f25920r
                if (r2 == 0) goto L33
                r2.cancel()
            L33:
                r2 = 0
                r1.f25924v = r2
                r1.f25919q = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.s(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, android.view.View, int, int):boolean");
        }

        public final void L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int iX = x();
            int childCount = appBarLayout.getChildCount();
            int i16 = 0;
            while (true) {
                if (i16 >= childCount) {
                    i16 = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i16);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if ((layoutParams.f25929a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i17 = -iX;
                if (top <= i17 && bottom >= i17) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 >= 0) {
                View childAt2 = appBarLayout.getChildAt(i16);
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                int i18 = layoutParams2.f25929a;
                if ((i18 & 17) == 17) {
                    int i19 = -childAt2.getTop();
                    int iD = -childAt2.getBottom();
                    if (i16 == appBarLayout.getChildCount() - 1) {
                        iD += appBarLayout.getTopInset();
                    }
                    if ((i18 & 2) == 2) {
                        WeakHashMap weakHashMap = o1.f235921a;
                        iD += x0.d(childAt2);
                    } else {
                        if ((i18 & 5) == 5) {
                            WeakHashMap weakHashMap2 = o1.f235921a;
                            int iD2 = x0.d(childAt2) + iD;
                            if (iX < iD2) {
                                i19 = iD2;
                            } else {
                                iD = iD2;
                            }
                        }
                    }
                    if ((i18 & 32) == 32) {
                        i19 += ((LinearLayout.LayoutParams) layoutParams2).topMargin;
                        iD -= ((LinearLayout.LayoutParams) layoutParams2).bottomMargin;
                    }
                    if (iX < (iD + i19) / 2) {
                        i19 = iD;
                    }
                    G(coordinatorLayout, appBarLayout, a4.a.b(i19, -appBarLayout.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void M(androidx.coordinatorlayout.widget.CoordinatorLayout r8, com.google.android.material.appbar.AppBarLayout r9, int r10, int r11, boolean r12) {
            /*
                Method dump skipped, instructions count: 210
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.M(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, int, int, boolean):void");
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean g(CoordinatorLayout coordinatorLayout, View view, int i16, int i17, int i18, int i19) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((androidx.coordinatorlayout.widget.c) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.u(appBarLayout, i16, i17, View.MeasureSpec.makeMeasureSpec(0, 0), i19);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void p(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            if (!(parcelable instanceof SavedState)) {
                this.f25921s = -1;
                return;
            }
            SavedState savedState = (SavedState) parcelable;
            Parcelable parcelable2 = savedState.f6787d;
            this.f25921s = savedState.f25926f;
            this.f25923u = savedState.f25927g;
            this.f25922t = savedState.f25928h;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public Parcelable q(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            android.view.AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            int iW = super.w();
            int childCount = appBarLayout.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = appBarLayout.getChildAt(i16);
                int bottom = childAt.getBottom() + iW;
                if (childAt.getTop() + iW <= 0 && bottom >= 0) {
                    SavedState savedState = new SavedState(absSavedState);
                    savedState.f25926f = i16;
                    WeakHashMap weakHashMap = o1.f235921a;
                    savedState.f25928h = bottom == x0.d(childAt) + appBarLayout.getTopInset();
                    savedState.f25927g = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return absSavedState;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i16) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f25919q == 0 || i16 == 1) {
                L(coordinatorLayout, appBarLayout);
            }
            this.f25924v = new WeakReference(view2);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public int x() {
            return super.w() + this.f25918p;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25921s = -1;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: a */
        public int f25929a;

        /* renamed from: b */
        public final Interpolator f25930b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25929a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296752b);
            this.f25929a = typedArrayObtainStyledAttributes.getInt(0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.f25930b = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f25929a = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25929a = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f25929a = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25929a = 1;
        }
    }
}
