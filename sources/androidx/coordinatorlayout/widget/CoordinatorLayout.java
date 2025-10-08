package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.customview.view.AbsSavedState;
import com.tencent.mm.R;
import f4.e;
import f4.g;
import g4.b1;
import g4.d1;
import g4.j0;
import g4.m0;
import g4.n0;
import g4.o1;
import g4.v2;
import g4.x0;
import g4.y0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.WeakHashMap;
import q3.f;
import t0.n;
import u3.j;

/* loaded from: classes12.dex */
public class CoordinatorLayout extends ViewGroup implements j0 {
    public static final ThreadLocal A;
    public static final Comparator B;
    public static final e C;

    /* renamed from: y */
    public static final String f6660y;

    /* renamed from: z */
    public static final Class[] f6661z;

    /* renamed from: d */
    public final List f6662d;

    /* renamed from: e */
    public final q3.e f6663e;

    /* renamed from: f */
    public final List f6664f;

    /* renamed from: g */
    public final List f6665g;

    /* renamed from: h */
    public final int[] f6666h;

    /* renamed from: i */
    public boolean f6667i;

    /* renamed from: m */
    public boolean f6668m;

    /* renamed from: n */
    public final int[] f6669n;

    /* renamed from: o */
    public View f6670o;

    /* renamed from: p */
    public View f6671p;

    /* renamed from: q */
    public q3.c f6672q;

    /* renamed from: r */
    public boolean f6673r;

    /* renamed from: s */
    public v2 f6674s;

    /* renamed from: t */
    public boolean f6675t;

    /* renamed from: u */
    public Drawable f6676u;

    /* renamed from: v */
    public ViewGroup.OnHierarchyChangeListener f6677v;

    /* renamed from: w */
    public n0 f6678w;

    /* renamed from: x */
    public final m0 f6679x;

    public static abstract class Behavior<V extends View> {
        public Behavior(Context context, AttributeSet attributeSet) {
        }

        public boolean a(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public void c(c cVar) {
        }

        public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean f(CoordinatorLayout coordinatorLayout, View view, int i16) {
            return false;
        }

        public boolean g(CoordinatorLayout coordinatorLayout, View view, int i16, int i17, int i18, int i19) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2, float f16, float f17, boolean z16) {
            return false;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, View view, View view2, float f16, float f17) {
            return false;
        }

        public void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i16, int i17, int[] iArr) {
        }

        public void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i16, int i17, int[] iArr, int i18) {
            if (i18 == 0) {
                j(coordinatorLayout, view, view2, i16, i17, iArr);
            }
        }

        public void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i16, int i17, int i18, int i19) {
        }

        public void m(CoordinatorLayout coordinatorLayout, View view, View view2, int i16, int i17, int i18, int i19, int i26) {
            if (i26 == 0) {
                l(coordinatorLayout, view, view2, i16, i17, i18, i19);
            }
        }

        public void n(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i16, int i17) {
        }

        public boolean o(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z16) {
            return false;
        }

        public void p(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        public Parcelable q(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean r(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i16) {
            return false;
        }

        public boolean s(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i16, int i17) {
            if (i17 == 0) {
                return r(coordinatorLayout, view, view2, view3, i16);
            }
            return false;
        }

        public void t(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i16) {
            if (i16 == 0) {
                t(coordinatorLayout, view, view2);
            }
        }

        public boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* loaded from: classes10.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new d();

        /* renamed from: f */
        public SparseArray f6680f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i16 = parcel.readInt();
            int[] iArr = new int[i16];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f6680f = new SparseArray(i16);
            for (int i17 = 0; i17 < i16; i17++) {
                this.f6680f.append(iArr[i17], parcelableArray[i17]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            SparseArray sparseArray = this.f6680f;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i17 = 0; i17 < size; i17++) {
                iArr[i17] = this.f6680f.keyAt(i17);
                parcelableArr[i17] = (Parcelable) this.f6680f.valueAt(i17);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i16);
        }
    }

    static {
        Package r06 = CoordinatorLayout.class.getPackage();
        f6660y = r06 != null ? r06.getName() : null;
        B = new q3.d();
        f6661z = new Class[]{Context.class, AttributeSet.class};
        A = new ThreadLocal();
        C = new g(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.dr);
    }

    public static Rect f() {
        Rect rect = (Rect) ((g) C).a();
        return rect == null ? new Rect() : rect;
    }

    public static void x(Rect rect) {
        rect.setEmpty();
        ((g) C).b(rect);
    }

    public final void B(View view, int i16) {
        c cVar = (c) view.getLayoutParams();
        int i17 = cVar.f6690j;
        if (i17 != i16) {
            WeakHashMap weakHashMap = o1.f235921a;
            view.offsetTopAndBottom(i16 - i17);
            cVar.f6690j = i16;
        }
    }

    @Override // g4.j0
    public boolean C(View view, View view2, int i16, int i17) {
        int childCount = getChildCount();
        boolean z16 = false;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                Behavior behavior = cVar.f6681a;
                if (behavior != null) {
                    boolean zS = behavior.s(this, childAt, view, view2, i16, i17);
                    z16 |= zS;
                    if (i17 == 0) {
                        cVar.f6694n = zS;
                    } else if (i17 == 1) {
                        cVar.f6695o = zS;
                    }
                } else if (i17 == 0) {
                    cVar.f6694n = false;
                } else if (i17 == 1) {
                    cVar.f6695o = false;
                }
            }
        }
        return z16;
    }

    public final void D() {
        WeakHashMap weakHashMap = o1.f235921a;
        if (!x0.b(this)) {
            d1.u(this, null);
            return;
        }
        if (this.f6678w == null) {
            this.f6678w = new q3.a(this);
        }
        d1.u(this, this.f6678w);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        Behavior behavior = ((c) view.getLayoutParams()).f6681a;
        if (behavior != null) {
            behavior.getClass();
        }
        return super.drawChild(canvas, view, j16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f6676u;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // g4.j0
    public void e(View view, View view2, int i16, int i17) {
        Behavior behavior;
        this.f6679x.a(view, view2, i16, i17);
        this.f6671p = view2;
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.a(i17) && (behavior = cVar.f6681a) != null) {
                behavior.n(this, childAt, view, view2, i16, i17);
            }
        }
    }

    @Override // g4.j0
    public void g(View view, int i16) {
        this.f6679x.b(view, i16);
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.a(i16)) {
                Behavior behavior = cVar.f6681a;
                if (behavior != null) {
                    behavior.u(this, childAt, view, i16);
                }
                if (i16 == 0) {
                    cVar.f6694n = false;
                } else if (i16 == 1) {
                    cVar.f6695o = false;
                }
                cVar.f6696p = false;
            }
        }
        this.f6671p = null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        w();
        return Collections.unmodifiableList(this.f6662d);
    }

    public final v2 getLastWindowInsets() {
        return this.f6674s;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        m0 m0Var = this.f6679x;
        return m0Var.f235916b | m0Var.f235915a;
    }

    public Drawable getStatusBarBackground() {
        return this.f6676u;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    public final void h(c cVar, Rect rect, int i16, int i17) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) cVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i16) - ((ViewGroup.MarginLayoutParams) cVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) cVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i17) - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin));
        rect.set(iMax, iMax2, i16 + iMax, i17 + iMax2);
    }

    public void i(View view) {
        List list = (List) this.f6663e.f332806b.getOrDefault(view, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            View view2 = (View) list.get(i16);
            Behavior behavior = ((c) view2.getLayoutParams()).f6681a;
            if (behavior != null) {
                behavior.d(this, view2, view);
            }
        }
    }

    @Override // g4.j0
    public void j(View view, int i16, int i17, int i18, int i19, int i26) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean z16 = false;
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt = getChildAt(i27);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.a(i26) && (behavior = cVar.f6681a) != null) {
                    behavior.m(this, childAt, view, i16, i17, i18, i19, i26);
                    z16 = true;
                }
            }
        }
        if (z16) {
            r(1);
        }
    }

    public void k(View view, boolean z16, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z16) {
            m(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List l(View view) {
        n nVar = this.f6663e.f332806b;
        int i16 = nVar.f360074f;
        ArrayList arrayList = null;
        for (int i17 = 0; i17 < i16; i17++) {
            ArrayList arrayList2 = (ArrayList) nVar.j(i17);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(nVar.h(i17));
            }
        }
        List list = this.f6665g;
        ((ArrayList) list).clear();
        if (arrayList != null) {
            ((ArrayList) list).addAll(arrayList);
        }
        return list;
    }

    public void m(View view, Rect rect) {
        ThreadLocal threadLocal = f.f332809a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = f.f332809a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        f.a(this, view, matrix);
        ThreadLocal threadLocal3 = f.f332810b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final void n(View view, int i16, Rect rect, Rect rect2, c cVar, int i17, int i18) {
        int i19 = cVar.f6683c;
        if (i19 == 0) {
            i19 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i19, i16);
        int i26 = cVar.f6684d;
        if ((i26 & 7) == 0) {
            i26 |= 8388611;
        }
        if ((i26 & 112) == 0) {
            i26 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i26, i16);
        int i27 = absoluteGravity & 7;
        int i28 = absoluteGravity & 112;
        int i29 = absoluteGravity2 & 7;
        int i36 = absoluteGravity2 & 112;
        int iWidth = i29 != 1 ? i29 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i36 != 16 ? i36 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i27 == 1) {
            iWidth -= i17 / 2;
        } else if (i27 != 5) {
            iWidth -= i17;
        }
        if (i28 == 16) {
            iHeight -= i18 / 2;
        } else if (i28 != 80) {
            iHeight -= i18;
        }
        rect2.set(iWidth, iHeight, i17 + iWidth, i18 + iHeight);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        y(false);
        if (this.f6673r) {
            if (this.f6672q == null) {
                this.f6672q = new q3.c(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f6672q);
        }
        if (this.f6674s == null) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (x0.b(this)) {
                b1.c(this);
            }
        }
        this.f6668m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y(false);
        if (this.f6673r && this.f6672q != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f6672q);
        }
        View view = this.f6671p;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f6668m = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f6675t || this.f6676u == null) {
            return;
        }
        v2 v2Var = this.f6674s;
        int iE = v2Var != null ? v2Var.e() : 0;
        if (iE > 0) {
            this.f6676u.setBounds(0, 0, getWidth(), iE);
            this.f6676u.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            y(true);
        }
        boolean zV = v(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            y(true);
        }
        return zV;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        Behavior behavior;
        WeakHashMap weakHashMap = o1.f235921a;
        int iD = y0.d(this);
        List list = this.f6662d;
        int size = ((ArrayList) list).size();
        for (int i26 = 0; i26 < size; i26++) {
            View view = (View) ((ArrayList) list).get(i26);
            if (view.getVisibility() != 8 && ((behavior = ((c) view.getLayoutParams()).f6681a) == null || !behavior.f(this, view, iD))) {
                t(view, iD);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r33, int r34) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f16, float f17, boolean z16) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean zH = false;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.a(0) && (behavior = cVar.f6681a) != null) {
                    zH |= behavior.h(this, childAt, view, f16, f17, z16);
                }
            }
        }
        if (zH) {
            r(1);
        }
        return zH;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f16, float f17) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean zI = false;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.a(0) && (behavior = cVar.f6681a) != null) {
                    zI |= behavior.i(this, childAt, view, f16, f17);
                }
            }
        }
        return zI;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i16, int i17, int[] iArr) {
        s(view, i16, i17, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i16, int i17, int i18, int i19) {
        j(view, i16, i17, i18, i19, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i16) {
        e(view, view2, i16, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        SparseArray sparseArray = savedState.f6680f;
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            int id6 = childAt.getId();
            Behavior behavior = p(childAt).f6681a;
            if (id6 != -1 && behavior != null && (parcelable2 = (Parcelable) sparseArray.get(id6)) != null) {
                behavior.p(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableQ;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            int id6 = childAt.getId();
            Behavior behavior = ((c) childAt.getLayoutParams()).f6681a;
            if (id6 != -1 && behavior != null && (parcelableQ = behavior.q(this, childAt)) != null) {
                sparseArray.append(id6, parcelableQ);
            }
        }
        savedState.f6680f = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i16) {
        return C(view, view2, i16, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        g(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0029 A[PHI: r3
  0x0029: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:33:0x0020, B:29:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.f6670o
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L15
            boolean r3 = r0.v(r1, r4)
            if (r3 == 0) goto L29
            goto L16
        L15:
            r3 = r5
        L16:
            android.view.View r6 = r0.f6670o
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.c r6 = (androidx.coordinatorlayout.widget.c) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r6 = r6.f6681a
            if (r6 == 0) goto L29
            android.view.View r7 = r0.f6670o
            boolean r6 = r6.v(r0, r7, r1)
            goto L2a
        L29:
            r6 = r5
        L2a:
            android.view.View r7 = r0.f6670o
            r8 = 0
            if (r7 != 0) goto L35
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L48
        L35:
            if (r3 == 0) goto L48
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L48:
            if (r8 == 0) goto L4d
            r8.recycle()
        L4d:
            if (r2 == r4) goto L52
            r1 = 3
            if (r2 != r1) goto L55
        L52:
            r0.y(r5)
        L55:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c p(View view) {
        c cVar = (c) view.getLayoutParams();
        if (!cVar.f6682b) {
            if (view instanceof a) {
                cVar.b(((a) view).getF141770c2());
                cVar.f6682b = true;
            } else {
                b bVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    bVar = (b) superclass.getAnnotation(b.class);
                    if (bVar != null) {
                        break;
                    }
                }
                if (bVar != null) {
                    try {
                        cVar.b((Behavior) bVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception unused) {
                        bVar.value().getName();
                    }
                }
                cVar.f6682b = true;
            }
        }
        return cVar;
    }

    public boolean q(View view, int i16, int i17) {
        Rect rectF = f();
        m(view, rectF);
        try {
            return rectF.contains(i16, i17);
        } finally {
            x(rectF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(int r26) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.r(int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z16) {
        Behavior behavior = ((c) view.getLayoutParams()).f6681a;
        if (behavior == null || !behavior.o(this, view, rect, z16)) {
            return super.requestChildRectangleOnScreen(view, rect, z16);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        super.requestDisallowInterceptTouchEvent(z16);
        if (!z16 || this.f6667i) {
            return;
        }
        y(false);
        this.f6667i = true;
    }

    @Override // g4.j0
    public void s(View view, int i16, int i17, int[] iArr, int i18) {
        Behavior behavior;
        int childCount = getChildCount();
        boolean z16 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.a(i18) && (behavior = cVar.f6681a) != null) {
                    int[] iArr2 = this.f6666h;
                    iArr2[1] = 0;
                    iArr2[0] = 0;
                    behavior.k(this, childAt, view, i16, i17, iArr2, i18);
                    int[] iArr3 = this.f6666h;
                    iMax = i16 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i17 > 0 ? Math.max(iMax2, iArr3[1]) : Math.min(iMax2, iArr3[1]);
                    z16 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z16) {
            r(1);
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z16) {
        super.setFitsSystemWindows(z16);
        D();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f6677v = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f6676u;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f6676u = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f6676u.setState(getDrawableState());
                }
                Drawable drawable3 = this.f6676u;
                WeakHashMap weakHashMap = o1.f235921a;
                y3.c.b(drawable3, y0.d(this));
                this.f6676u.setVisible(getVisibility() == 0, false);
                this.f6676u.setCallback(this);
            }
            WeakHashMap weakHashMap2 = o1.f235921a;
            x0.k(this);
        }
    }

    public void setStatusBarBackgroundColor(int i16) {
        setStatusBarBackground(new ColorDrawable(i16));
    }

    public void setStatusBarBackgroundResource(int i16) {
        Drawable drawableB;
        if (i16 != 0) {
            Context context = getContext();
            Object obj = j.f369215a;
            drawableB = u3.e.b(context, i16);
        } else {
            drawableB = null;
        }
        setStatusBarBackground(drawableB);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        boolean z16 = i16 == 0;
        Drawable drawable = this.f6676u;
        if (drawable == null || drawable.isVisible() == z16) {
            return;
        }
        this.f6676u.setVisible(z16, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t(android.view.View r14, int r15) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.t(android.view.View, int):void");
    }

    public void u(View view, int i16, int i17, int i18, int i19) {
        measureChildWithMargins(view, i16, i17, i18, i19);
    }

    public final boolean v(MotionEvent motionEvent, int i16) {
        boolean z16;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = (ArrayList) this.f6664f;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i17 = childCount - 1; i17 >= 0; i17--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i17) : i17));
        }
        Comparator comparator = B;
        if (comparator != null) {
            Collections.sort(arrayList, comparator);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zE = false;
        boolean z17 = false;
        for (int i18 = 0; i18 < size; i18++) {
            View view = (View) arrayList.get(i18);
            c cVar = (c) view.getLayoutParams();
            Behavior behavior = cVar.f6681a;
            if (!(zE || z17) || actionMasked == 0) {
                if (!zE && behavior != null) {
                    if (i16 == 0) {
                        zE = behavior.e(this, view, motionEvent);
                    } else if (i16 == 1) {
                        zE = behavior.v(this, view, motionEvent);
                    }
                    if (zE) {
                        this.f6670o = view;
                    }
                }
                if (cVar.f6681a == null) {
                    cVar.f6693m = false;
                }
                boolean z18 = cVar.f6693m;
                if (z18) {
                    z16 = true;
                } else {
                    z16 = z18 | false;
                    cVar.f6693m = z16;
                }
                z17 = z16 && !z18;
                if (z16 && !z17) {
                    break;
                }
            } else if (behavior != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i16 == 0) {
                    behavior.e(this, view, motionEventObtain);
                } else if (i16 == 1) {
                    behavior.v(this, view, motionEventObtain);
                }
            }
        }
        arrayList.clear();
        return zE;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f6676u;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w() {
        /*
            Method dump skipped, instructions count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.w():void");
    }

    public final void y(boolean z16) {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            Behavior behavior = ((c) childAt.getLayoutParams()).f6681a;
            if (behavior != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z16) {
                    behavior.e(this, childAt, motionEventObtain);
                } else {
                    behavior.v(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i17 = 0; i17 < childCount; i17++) {
            ((c) getChildAt(i17).getLayoutParams()).f6693m = false;
        }
        this.f6670o = null;
        this.f6667i = false;
    }

    public final void z(View view, int i16) {
        c cVar = (c) view.getLayoutParams();
        int i17 = cVar.f6689i;
        if (i17 != i16) {
            WeakHashMap weakHashMap = o1.f235921a;
            view.offsetLeftAndRight(i16 - i17);
            cVar.f6689i = i16;
        }
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f6662d = new ArrayList();
        this.f6663e = new q3.e();
        this.f6664f = new ArrayList();
        this.f6665g = new ArrayList();
        this.f6666h = new int[2];
        this.f6679x = new m0(this);
        int[] iArr = p3.a.f323975a;
        TypedArray typedArrayObtainStyledAttributes = i16 == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.vf) : context.obtainStyledAttributes(attributeSet, iArr, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f6669n = intArray;
            float f16 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i17 = 0; i17 < length; i17++) {
                this.f6669n[i17] = (int) (r0[i17] * f16);
            }
        }
        this.f6676u = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        D();
        super.setOnHierarchyChangeListener(new q3.b(this));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c ? new c((c) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }
}
