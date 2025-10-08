package android.support.design.widget;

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
import java.util.WeakHashMap;
import z.b;
import z.c;
import z.d;
import z.e;

/* loaded from: classes12.dex */
public class MMBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public final k F;
    public d G;

    /* renamed from: d */
    public final float f4738d;

    /* renamed from: e */
    public int f4739e;

    /* renamed from: f */
    public boolean f4740f;

    /* renamed from: g */
    public int f4741g;

    /* renamed from: h */
    public int f4742h;

    /* renamed from: i */
    public int f4743i;

    /* renamed from: m */
    public boolean f4744m;

    /* renamed from: n */
    public boolean f4745n;

    /* renamed from: o */
    public int f4746o;

    /* renamed from: p */
    public l f4747p;

    /* renamed from: q */
    public boolean f4748q;

    /* renamed from: r */
    public int f4749r;

    /* renamed from: s */
    public boolean f4750s;

    /* renamed from: t */
    public int f4751t;

    /* renamed from: u */
    public WeakReference f4752u;

    /* renamed from: v */
    public WeakReference f4753v;

    /* renamed from: w */
    public c f4754w;

    /* renamed from: x */
    public VelocityTracker f4755x;

    /* renamed from: y */
    public int f4756y;

    /* renamed from: z */
    public boolean f4757z;

    public MMBottomSheetBehavior() {
        this.f4746o = 4;
        this.E = false;
        this.F = new b(this);
    }

    public static MMBottomSheetBehavior y(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof androidx.coordinatorlayout.widget.c)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behavior = ((androidx.coordinatorlayout.widget.c) layoutParams).f6681a;
        if (behavior instanceof MMBottomSheetBehavior) {
            return (MMBottomSheetBehavior) behavior;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public final void A(int i16) {
        if (i16 == this.f4746o) {
            return;
        }
        WeakReference weakReference = this.f4752u;
        if (weakReference == null) {
            if (i16 == 4 || i16 == 3 || (this.f4744m && i16 == 5)) {
                this.f4746o = i16;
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
                view.post(new z.a(this, view, i16));
                return;
            }
        }
        D(view, i16);
    }

    public void B(int i16) {
        c cVar;
        if (this.f4746o == i16) {
            return;
        }
        this.f4746o = i16;
        View view = (View) this.f4752u.get();
        if (view == null || (cVar = this.f4754w) == null) {
            return;
        }
        cVar.b(view, i16);
    }

    public boolean C(View view, float f16) {
        if (this.f4745n) {
            return true;
        }
        return view.getTop() >= this.f4743i && Math.abs((((float) view.getTop()) + (f16 * 0.1f)) - ((float) this.f4743i)) / ((float) this.f4739e) > 0.5f;
    }

    public void D(View view, int i16) {
        int i17;
        if (i16 == 4) {
            i17 = this.f4743i;
        } else if (i16 == 3) {
            i17 = this.f4742h;
        } else {
            if (!this.f4744m || i16 != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i16);
            }
            i17 = this.f4751t;
        }
        if (!this.f4747p.u(view, view.getLeft(), i17)) {
            B(i16);
            return;
        }
        B(2);
        e eVar = new e(this, view, i16);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.m(view, eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x011b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(androidx.coordinatorlayout.widget.CoordinatorLayout r12, android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.MMBottomSheetBehavior.e(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean f(CoordinatorLayout coordinatorLayout, View view, int i16) {
        int iMax;
        WeakHashMap weakHashMap = o1.f235921a;
        if (x0.b(coordinatorLayout) && !x0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int top = view.getTop();
        coordinatorLayout.t(view, i16);
        this.f4751t = coordinatorLayout.getHeight();
        if (this.f4740f) {
            if (this.f4741g == 0) {
                this.f4741g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.ta);
            }
            iMax = Math.max(this.f4741g, this.f4751t - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            iMax = this.f4739e;
        }
        int iMax2 = Math.max(0, this.f4751t - view.getHeight());
        this.f4742h = iMax2;
        int iMax3 = Math.max(this.f4751t - iMax, iMax2);
        this.f4743i = iMax3;
        int i17 = this.f4746o;
        if (i17 == 3) {
            view.offsetTopAndBottom(this.f4742h);
        } else if (this.f4744m && i17 == 5) {
            view.offsetTopAndBottom(this.f4751t);
        } else if (i17 == 4) {
            view.offsetTopAndBottom(iMax3);
        } else if (i17 == 1 || i17 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        if (this.f4747p == null) {
            this.f4747p = new l(coordinatorLayout.getContext(), coordinatorLayout, this.F);
        }
        this.f4752u = new WeakReference(view);
        this.f4753v = new WeakReference(x(view));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean i(CoordinatorLayout coordinatorLayout, View view, View view2, float f16, float f17) {
        return view2 == this.f4753v.get() && this.f4746o != 3;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i16, int i17, int[] iArr) {
        if (view2 != ((View) this.f4753v.get())) {
            return;
        }
        int top = view.getTop();
        int i18 = top - i17;
        if (i17 > 0) {
            int i19 = this.f4742h;
            if (i18 < i19) {
                int i26 = top - i19;
                iArr[1] = i26;
                WeakHashMap weakHashMap = o1.f235921a;
                view.offsetTopAndBottom(-i26);
                B(3);
            } else {
                iArr[1] = i17;
                WeakHashMap weakHashMap2 = o1.f235921a;
                view.offsetTopAndBottom(-i17);
                B(1);
            }
        } else if (i17 < 0 && !view2.canScrollVertically(-1)) {
            int i27 = this.f4743i;
            if (i18 <= i27 || this.f4744m) {
                iArr[1] = i17;
                WeakHashMap weakHashMap3 = o1.f235921a;
                view.offsetTopAndBottom(-i17);
                B(1);
            } else {
                int i28 = top - i27;
                iArr[1] = i28;
                WeakHashMap weakHashMap4 = o1.f235921a;
                view.offsetTopAndBottom(-i28);
                B(4);
            }
        }
        w(view.getTop());
        this.f4749r = i17;
        this.f4750s = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void p(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        Parcelable parcelable2 = savedState.f6787d;
        int i16 = savedState.f4758f;
        if (i16 == 1 || i16 == 2) {
            this.f4746o = 4;
        } else {
            this.f4746o = i16;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable q(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(View.BaseSavedState.EMPTY_STATE, this.f4746o);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean r(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i16) {
        this.f4749r = 0;
        this.f4750s = false;
        return (i16 & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0042  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t(androidx.coordinatorlayout.widget.CoordinatorLayout r4, android.view.View r5, android.view.View r6) {
        /*
            r3 = this;
            int r4 = r5.getTop()
            int r0 = r3.f4742h
            r1 = 3
            if (r4 != r0) goto Ld
            r3.B(r1)
            return
        Ld:
            java.lang.ref.WeakReference r4 = r3.f4753v
            if (r4 == 0) goto L86
            java.lang.Object r4 = r4.get()
            if (r6 != r4) goto L86
            boolean r4 = r3.f4750s
            if (r4 != 0) goto L1c
            goto L86
        L1c:
            int r4 = r3.f4749r
            if (r4 <= 0) goto L23
            int r4 = r3.f4742h
            goto L65
        L23:
            boolean r4 = r3.f4744m
            if (r4 == 0) goto L42
            android.view.VelocityTracker r4 = r3.f4755x
            r6 = 1000(0x3e8, float:1.401E-42)
            float r0 = r3.f4738d
            r4.computeCurrentVelocity(r6, r0)
            android.view.VelocityTracker r4 = r3.f4755x
            int r6 = r3.f4756y
            float r4 = r4.getYVelocity(r6)
            boolean r4 = r3.C(r5, r4)
            if (r4 == 0) goto L42
            int r4 = r3.f4751t
            r1 = 5
            goto L65
        L42:
            int r4 = r3.f4749r
            r6 = 4
            if (r4 != 0) goto L62
            int r4 = r5.getTop()
            int r0 = r3.f4742h
            int r0 = r4 - r0
            int r0 = java.lang.Math.abs(r0)
            int r2 = r3.f4743i
            int r4 = r4 - r2
            int r4 = java.lang.Math.abs(r4)
            if (r0 >= r4) goto L5f
            int r4 = r3.f4742h
            goto L65
        L5f:
            int r4 = r3.f4743i
            goto L64
        L62:
            int r4 = r3.f4743i
        L64:
            r1 = r6
        L65:
            androidx.customview.widget.l r6 = r3.f4747p
            int r0 = r5.getLeft()
            boolean r4 = r6.u(r5, r0, r4)
            if (r4 == 0) goto L80
            r4 = 2
            r3.B(r4)
            z.e r4 = new z.e
            r4.<init>(r3, r5, r1)
            java.util.WeakHashMap r6 = g4.o1.f235921a
            g4.x0.m(r5, r4)
            goto L83
        L80:
            r3.B(r1)
        L83:
            r4 = 0
            r3.f4750s = r4
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.MMBottomSheetBehavior.t(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        motionEvent.getRawX();
        motionEvent.getRawY();
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4746o == 1 && actionMasked == 0) {
            return true;
        }
        l lVar = this.f4747p;
        if (lVar != null) {
            lVar.m(motionEvent);
        }
        if (actionMasked == 0) {
            this.f4756y = -1;
            VelocityTracker velocityTracker = this.f4755x;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f4755x = null;
            }
        }
        if (this.f4755x == null) {
            this.f4755x = VelocityTracker.obtain();
        }
        this.f4755x.addMovement(motionEvent);
        if (actionMasked == 2 && !this.f4748q) {
            float fAbs = Math.abs(this.C - motionEvent.getY());
            l lVar2 = this.f4747p;
            if (fAbs > lVar2.f6796b) {
                lVar2.c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f4748q;
    }

    public void w(int i16) {
        c cVar;
        View view = (View) this.f4752u.get();
        if (view == null || (cVar = this.f4754w) == null) {
            return;
        }
        if (i16 > this.f4743i) {
            cVar.a(view, (r2 - i16) / (this.f4751t - r2));
        } else {
            cVar.a(view, (r2 - i16) / (r2 - this.f4742h));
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

    /* JADX WARN: Removed duplicated region for block: B:39:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(int r4) {
        /*
            r3 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r4 != r0) goto Lc
            boolean r4 = r3.f4740f
            if (r4 != 0) goto L15
            r3.f4740f = r1
            goto L24
        Lc:
            boolean r0 = r3.f4740f
            if (r0 != 0) goto L17
            int r0 = r3.f4739e
            if (r0 == r4) goto L15
            goto L17
        L15:
            r1 = r2
            goto L24
        L17:
            r3.f4740f = r2
            int r0 = java.lang.Math.max(r2, r4)
            r3.f4739e = r0
            int r0 = r3.f4751t
            int r0 = r0 - r4
            r3.f4743i = r0
        L24:
            if (r1 == 0) goto L3a
            int r4 = r3.f4746o
            r0 = 4
            if (r4 != r0) goto L3a
            java.lang.ref.WeakReference r4 = r3.f4752u
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r4.get()
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L3a
            r4.requestLayout()
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.MMBottomSheetBehavior.z(int):void");
    }

    /* loaded from: classes10.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f */
        public final int f4758f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4758f = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeInt(this.f4758f);
        }

        public SavedState(Parcelable parcelable, int i16) {
            super(parcelable);
            this.f4758f = i16;
        }
    }

    public MMBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i16;
        super(context, attributeSet);
        this.f4746o = 4;
        this.E = false;
        this.F = new b(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296755e);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(2);
        if (typedValuePeekValue != null && (i16 = typedValuePeekValue.data) == -1) {
            z(i16);
        } else {
            z(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.f4744m = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.f4745n = typedArrayObtainStyledAttributes.getBoolean(3, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f4738d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
