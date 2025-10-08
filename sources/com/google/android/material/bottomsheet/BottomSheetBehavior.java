package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.k;
import androidx.customview.widget.l;
import com.tencent.mm.R;
import g4.a1;
import g4.d1;
import g4.o1;
import g4.x0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import o9.b;
import o9.c;
import o9.d;

/* loaded from: classes12.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public VelocityTracker A;
    public int B;
    public int C;
    public boolean D;
    public Map E;
    public final k F;

    /* renamed from: d */
    public boolean f26065d;

    /* renamed from: e */
    public final float f26066e;

    /* renamed from: f */
    public int f26067f;

    /* renamed from: g */
    public boolean f26068g;

    /* renamed from: h */
    public int f26069h;

    /* renamed from: i */
    public int f26070i;

    /* renamed from: m */
    public int f26071m;

    /* renamed from: n */
    public int f26072n;

    /* renamed from: o */
    public int f26073o;

    /* renamed from: p */
    public boolean f26074p;

    /* renamed from: q */
    public boolean f26075q;

    /* renamed from: r */
    public int f26076r;

    /* renamed from: s */
    public l f26077s;

    /* renamed from: t */
    public boolean f26078t;

    /* renamed from: u */
    public int f26079u;

    /* renamed from: v */
    public boolean f26080v;

    /* renamed from: w */
    public int f26081w;

    /* renamed from: x */
    public WeakReference f26082x;

    /* renamed from: y */
    public WeakReference f26083y;

    /* renamed from: z */
    public c f26084z;

    public BottomSheetBehavior() {
        this.f26065d = true;
        this.f26076r = 4;
        this.F = new b(this);
    }

    public static BottomSheetBehavior y(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof androidx.coordinatorlayout.widget.c)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behavior = ((androidx.coordinatorlayout.widget.c) layoutParams).f6681a;
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(int r4) {
        /*
            r3 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r4 != r0) goto Lc
            boolean r4 = r3.f26068g
            if (r4 != 0) goto L15
            r3.f26068g = r1
            goto L24
        Lc:
            boolean r0 = r3.f26068g
            if (r0 != 0) goto L17
            int r0 = r3.f26067f
            if (r0 == r4) goto L15
            goto L17
        L15:
            r1 = r2
            goto L24
        L17:
            r3.f26068g = r2
            int r0 = java.lang.Math.max(r2, r4)
            r3.f26067f = r0
            int r0 = r3.f26081w
            int r0 = r0 - r4
            r3.f26073o = r0
        L24:
            if (r1 == 0) goto L3a
            int r4 = r3.f26076r
            r0 = 4
            if (r4 != r0) goto L3a
            java.lang.ref.WeakReference r4 = r3.f26082x
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L3a
            r4.requestLayout()
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.A(int):void");
    }

    public final void B(int i16) {
        if (i16 == this.f26076r) {
            return;
        }
        WeakReference weakReference = this.f26082x;
        if (weakReference == null) {
            if (i16 == 4 || i16 == 3 || i16 == 6 || (this.f26074p && i16 == 5)) {
                this.f26076r = i16;
                return;
            }
            return;
        }
        View view = (View) weakReference.get();
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.b(view)) {
                view.post(new o9.a(this, view, i16));
                return;
            }
        }
        E(view, i16);
    }

    public void C(int i16) {
        c cVar;
        if (this.f26076r == i16) {
            return;
        }
        this.f26076r = i16;
        if (i16 == 6 || i16 == 3) {
            F(true);
        } else if (i16 == 5 || i16 == 4) {
            F(false);
        }
        View view = (View) this.f26082x.get();
        if (view == null || (cVar = this.f26084z) == null) {
            return;
        }
        cVar.b(view, i16);
    }

    public boolean D(View view, float f16) {
        if (this.f26075q) {
            return true;
        }
        return view.getTop() >= this.f26073o && Math.abs((((float) view.getTop()) + (f16 * 0.1f)) - ((float) this.f26073o)) / ((float) this.f26067f) > 0.5f;
    }

    public void E(View view, int i16) {
        int iZ;
        int i17;
        if (i16 == 4) {
            iZ = this.f26073o;
        } else if (i16 == 6) {
            iZ = this.f26072n;
            if (this.f26065d && iZ <= (i17 = this.f26071m)) {
                i16 = 3;
                iZ = i17;
            }
        } else if (i16 == 3) {
            iZ = z();
        } else {
            if (!this.f26074p || i16 != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i16);
            }
            iZ = this.f26081w;
        }
        if (!this.f26077s.u(view, view.getLeft(), iZ)) {
            C(i16);
            return;
        }
        C(2);
        d dVar = new d(this, view, i16);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.m(view, dVar);
    }

    public final void F(boolean z16) {
        WeakReference weakReference = this.f26082x;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z16) {
                if (this.E != null) {
                    return;
                } else {
                    this.E = new HashMap(childCount);
                }
            }
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = coordinatorLayout.getChildAt(i16);
                if (childAt != this.f26082x.get()) {
                    if (z16) {
                        this.E.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap weakHashMap = o1.f235921a;
                        x0.s(childAt, 4);
                    } else {
                        Map map = this.E;
                        if (map != null && map.containsKey(childAt)) {
                            int iIntValue = ((Integer) this.E.get(childAt)).intValue();
                            WeakHashMap weakHashMap2 = o1.f235921a;
                            x0.s(childAt, iIntValue);
                        }
                    }
                }
            }
            if (z16) {
                return;
            }
            this.E = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean e(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        l lVar;
        if (!view.isShown()) {
            this.f26078t = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = -1;
            VelocityTracker velocityTracker = this.A;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.A = null;
            }
        }
        if (this.A == null) {
            this.A = VelocityTracker.obtain();
        }
        this.A.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x16 = (int) motionEvent.getX();
            this.C = (int) motionEvent.getY();
            WeakReference weakReference = this.f26083y;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && coordinatorLayout.q(view2, x16, this.C)) {
                this.B = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.D = true;
            }
            this.f26078t = this.B == -1 && !coordinatorLayout.q(view, x16, this.C);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.D = false;
            this.B = -1;
            if (this.f26078t) {
                this.f26078t = false;
                return false;
            }
        }
        if (!this.f26078t && (lVar = this.f26077s) != null && lVar.t(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.f26083y;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.f26078t || this.f26076r == 1 || coordinatorLayout.q(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f26077s == null || Math.abs(((float) this.C) - motionEvent.getY()) <= ((float) this.f26077s.f6796b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean f(CoordinatorLayout coordinatorLayout, View view, int i16) {
        WeakHashMap weakHashMap = o1.f235921a;
        if (x0.b(coordinatorLayout) && !x0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int top = view.getTop();
        coordinatorLayout.t(view, i16);
        this.f26081w = coordinatorLayout.getHeight();
        if (this.f26068g) {
            if (this.f26069h == 0) {
                this.f26069h = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.ta);
            }
            this.f26070i = Math.max(this.f26069h, this.f26081w - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            this.f26070i = this.f26067f;
        }
        int iMax = Math.max(0, this.f26081w - view.getHeight());
        this.f26071m = iMax;
        int i17 = this.f26081w;
        this.f26072n = i17 / 2;
        if (this.f26065d) {
            this.f26073o = Math.max(i17 - this.f26070i, iMax);
        } else {
            this.f26073o = i17 - this.f26070i;
        }
        int i18 = this.f26076r;
        if (i18 == 3) {
            view.offsetTopAndBottom(z());
        } else if (i18 == 6) {
            view.offsetTopAndBottom(this.f26072n);
        } else if (this.f26074p && i18 == 5) {
            view.offsetTopAndBottom(this.f26081w);
        } else if (i18 == 4) {
            view.offsetTopAndBottom(this.f26073o);
        } else if (i18 == 1 || i18 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        if (this.f26077s == null) {
            this.f26077s = new l(coordinatorLayout.getContext(), coordinatorLayout, this.F);
        }
        this.f26082x = new WeakReference(view);
        this.f26083y = new WeakReference(x(view));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean i(CoordinatorLayout coordinatorLayout, View view, View view2, float f16, float f17) {
        return view2 == this.f26083y.get() && this.f26076r != 3;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i16, int i17, int[] iArr, int i18) {
        if (i18 != 1 && view2 == ((View) this.f26083y.get())) {
            int top = view.getTop();
            int i19 = top - i17;
            if (i17 > 0) {
                if (i19 < z()) {
                    int iZ = top - z();
                    iArr[1] = iZ;
                    int i26 = -iZ;
                    WeakHashMap weakHashMap = o1.f235921a;
                    view.offsetTopAndBottom(i26);
                    C(3);
                } else {
                    iArr[1] = i17;
                    WeakHashMap weakHashMap2 = o1.f235921a;
                    view.offsetTopAndBottom(-i17);
                    C(1);
                }
            } else if (i17 < 0 && !view2.canScrollVertically(-1)) {
                int i27 = this.f26073o;
                if (i19 <= i27 || this.f26074p) {
                    iArr[1] = i17;
                    WeakHashMap weakHashMap3 = o1.f235921a;
                    view.offsetTopAndBottom(-i17);
                    C(1);
                } else {
                    int i28 = top - i27;
                    iArr[1] = i28;
                    int i29 = -i28;
                    WeakHashMap weakHashMap4 = o1.f235921a;
                    view.offsetTopAndBottom(i29);
                    C(4);
                }
            }
            w(view.getTop());
            this.f26079u = i17;
            this.f26080v = true;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void p(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        Parcelable parcelable2 = savedState.f6787d;
        int i16 = savedState.f26085f;
        if (i16 == 1 || i16 == 2) {
            this.f26076r = 4;
        } else {
            this.f26076r = i16;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable q(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(View.BaseSavedState.EMPTY_STATE, this.f26076r);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean s(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i16, int i17) {
        this.f26079u = 0;
        this.f26080v = false;
        return (i16 & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x004b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u(androidx.coordinatorlayout.widget.CoordinatorLayout r4, android.view.View r5, android.view.View r6, int r7) {
        /*
            r3 = this;
            int r4 = r5.getTop()
            int r7 = r3.z()
            r0 = 3
            if (r4 != r7) goto Lf
            r3.C(r0)
            return
        Lf:
            java.lang.ref.WeakReference r4 = r3.f26083y
            java.lang.Object r4 = r4.get()
            if (r6 != r4) goto Lbc
            boolean r4 = r3.f26080v
            if (r4 != 0) goto L1d
            goto Lbc
        L1d:
            int r4 = r3.f26079u
            r6 = 0
            if (r4 <= 0) goto L28
            int r4 = r3.z()
            goto L9c
        L28:
            boolean r4 = r3.f26074p
            if (r4 == 0) goto L4b
            android.view.VelocityTracker r4 = r3.A
            if (r4 != 0) goto L32
            r4 = 0
            goto L41
        L32:
            r7 = 1000(0x3e8, float:1.401E-42)
            float r1 = r3.f26066e
            r4.computeCurrentVelocity(r7, r1)
            android.view.VelocityTracker r4 = r3.A
            int r7 = r3.B
            float r4 = r4.getYVelocity(r7)
        L41:
            boolean r4 = r3.D(r5, r4)
            if (r4 == 0) goto L4b
            int r4 = r3.f26081w
            r0 = 5
            goto L9c
        L4b:
            int r4 = r3.f26079u
            r7 = 4
            if (r4 != 0) goto L99
            int r4 = r5.getTop()
            boolean r1 = r3.f26065d
            if (r1 == 0) goto L6f
            int r1 = r3.f26071m
            int r1 = r4 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.f26073o
            int r4 = r4 - r2
            int r4 = java.lang.Math.abs(r4)
            if (r1 >= r4) goto L6c
            int r4 = r3.f26071m
            goto L9c
        L6c:
            int r4 = r3.f26073o
            goto L9b
        L6f:
            int r1 = r3.f26072n
            r2 = 6
            if (r4 >= r1) goto L83
            int r7 = r3.f26073o
            int r7 = r4 - r7
            int r7 = java.lang.Math.abs(r7)
            if (r4 >= r7) goto L80
            r4 = r6
            goto L9c
        L80:
            int r4 = r3.f26072n
            goto L94
        L83:
            int r0 = r4 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r3.f26073o
            int r4 = r4 - r1
            int r4 = java.lang.Math.abs(r4)
            if (r0 >= r4) goto L96
            int r4 = r3.f26072n
        L94:
            r0 = r2
            goto L9c
        L96:
            int r4 = r3.f26073o
            goto L9b
        L99:
            int r4 = r3.f26073o
        L9b:
            r0 = r7
        L9c:
            androidx.customview.widget.l r7 = r3.f26077s
            int r1 = r5.getLeft()
            boolean r4 = r7.u(r5, r1, r4)
            if (r4 == 0) goto Lb7
            r4 = 2
            r3.C(r4)
            o9.d r4 = new o9.d
            r4.<init>(r3, r5, r0)
            java.util.WeakHashMap r7 = g4.o1.f235921a
            g4.x0.m(r5, r4)
            goto Lba
        Lb7:
            r3.C(r0)
        Lba:
            r3.f26080v = r6
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.u(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f26076r == 1 && actionMasked == 0) {
            return true;
        }
        l lVar = this.f26077s;
        if (lVar != null) {
            lVar.m(motionEvent);
        }
        if (actionMasked == 0) {
            this.B = -1;
            VelocityTracker velocityTracker = this.A;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.A = null;
            }
        }
        if (this.A == null) {
            this.A = VelocityTracker.obtain();
        }
        this.A.addMovement(motionEvent);
        if (actionMasked == 2 && !this.f26078t) {
            float fAbs = Math.abs(this.C - motionEvent.getY());
            l lVar2 = this.f26077s;
            if (fAbs > lVar2.f6796b) {
                lVar2.c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f26078t;
    }

    public void w(int i16) {
        c cVar;
        View view = (View) this.f26082x.get();
        if (view == null || (cVar = this.f26084z) == null) {
            return;
        }
        if (i16 > this.f26073o) {
            cVar.a(view, (r2 - i16) / (this.f26081w - r2));
        } else {
            cVar.a(view, (r2 - i16) / (r2 - z()));
        }
    }

    public View x(View view) {
        WeakHashMap weakHashMap = o1.f235921a;
        if (d1.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View viewX = x(viewGroup.getChildAt(i16));
            if (viewX != null) {
                return viewX;
            }
        }
        return null;
    }

    public final int z() {
        if (this.f26065d) {
            return this.f26071m;
        }
        return 0;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f */
        public final int f26085f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f26085f = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeInt(this.f26085f);
        }

        public SavedState(Parcelable parcelable, int i16) {
            super(parcelable);
            this.f26085f = i16;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i16;
        super(context, attributeSet);
        this.f26065d = true;
        this.f26076r = 4;
        this.F = new b(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296755e);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(2);
        if (typedValuePeekValue != null && (i16 = typedValuePeekValue.data) == -1) {
            A(i16);
        } else {
            A(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.f26074p = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        if (this.f26065d != z16) {
            this.f26065d = z16;
            if (this.f26082x != null) {
                if (z16) {
                    this.f26073o = Math.max(this.f26081w - this.f26070i, this.f26071m);
                } else {
                    this.f26073o = this.f26081w - this.f26070i;
                }
            }
            C((this.f26065d && this.f26076r == 6) ? 3 : this.f26076r);
        }
        this.f26075q = typedArrayObtainStyledAttributes.getBoolean(3, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f26066e = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
