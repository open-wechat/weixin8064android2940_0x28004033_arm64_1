package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.l;
import g4.d1;
import g4.o1;
import g4.x0;
import g4.y0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import je0.c;
import m4.d;
import s.e;
import u3.j;

/* loaded from: classes12.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] G = {R.attr.colorPrimaryDark};
    public static final int[] H = {R.attr.layout_gravity};
    public Drawable A;
    public Object B;
    public boolean C;
    public final ArrayList D;
    public Rect E;
    public Matrix F;

    /* renamed from: d, reason: collision with root package name */
    public float f6817d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6818e;

    /* renamed from: f, reason: collision with root package name */
    public int f6819f;

    /* renamed from: g, reason: collision with root package name */
    public float f6820g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f6821h;

    /* renamed from: i, reason: collision with root package name */
    public final l f6822i;

    /* renamed from: m, reason: collision with root package name */
    public final l f6823m;

    /* renamed from: n, reason: collision with root package name */
    public final b f6824n;

    /* renamed from: o, reason: collision with root package name */
    public final b f6825o;

    /* renamed from: p, reason: collision with root package name */
    public int f6826p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6827q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f6828r;

    /* renamed from: s, reason: collision with root package name */
    public int f6829s;

    /* renamed from: t, reason: collision with root package name */
    public int f6830t;

    /* renamed from: u, reason: collision with root package name */
    public int f6831u;

    /* renamed from: v, reason: collision with root package name */
    public int f6832v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6833w;

    /* renamed from: x, reason: collision with root package name */
    public List f6834x;

    /* renamed from: y, reason: collision with root package name */
    public float f6835y;

    /* renamed from: z, reason: collision with root package name */
    public float f6836z;

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean a(View view, int i16) {
        return (h(view) & i16) == i16;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i16, int i17) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i18 = 0;
        boolean z16 = false;
        while (true) {
            ArrayList arrayList2 = this.D;
            if (i18 >= childCount) {
                if (!z16) {
                    int size = arrayList2.size();
                    for (int i19 = 0; i19 < size; i19++) {
                        View view = (View) arrayList2.get(i19);
                        if (view.getVisibility() == 0) {
                            view.addFocusables(arrayList, i16, i17);
                        }
                    }
                }
                arrayList2.clear();
                return;
            }
            View childAt = getChildAt(i18);
            if (!j(childAt)) {
                arrayList2.add(childAt);
            } else {
                if (!j(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if ((((LayoutParams) childAt.getLayoutParams()).f6840d & 1) == 1) {
                    childAt.addFocusables(arrayList, i16, i17);
                    z16 = true;
                }
            }
            i18++;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i16, layoutParams);
        if (e() != null || j(view)) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.s(view, 4);
        } else {
            WeakHashMap weakHashMap2 = o1.f235921a;
            x0.s(view, 1);
        }
    }

    public void b(View view) {
        if (!j(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f6828r) {
            layoutParams.f6838b = 0.0f;
            layoutParams.f6840d = 0;
        } else {
            layoutParams.f6840d |= 4;
            if (a(view, 3)) {
                this.f6822i.u(view, -view.getWidth(), view.getTop());
            } else {
                this.f6823m.u(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public void c(boolean z16) {
        int childCount = getChildCount();
        boolean zU = false;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (j(childAt) && (!z16 || layoutParams.f6839c)) {
                zU |= a(childAt, 3) ? this.f6822i.u(childAt, -childAt.getWidth(), childAt.getTop()) : this.f6823m.u(childAt, getWidth(), childAt.getTop());
                layoutParams.f6839c = false;
            }
        }
        b bVar = this.f6824n;
        bVar.f6849d.removeCallbacks(bVar.f6848c);
        b bVar2 = this.f6825o;
        bVar2.f6849d.removeCallbacks(bVar2.f6848c);
        if (zU) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i16 = 0; i16 < childCount; i16++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i16).getLayoutParams()).f6838b);
        }
        this.f6820g = fMax;
        boolean zH = this.f6822i.h(true);
        boolean zH2 = this.f6823m.h(true);
        if (zH || zH2) {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.k(this);
        }
    }

    public View d(int i16) {
        WeakHashMap weakHashMap = o1.f235921a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i16, y0.d(this)) & 7;
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if ((h(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f6820g <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x16 = motionEvent.getX();
        float y16 = motionEvent.getY();
        for (int i16 = childCount - 1; i16 >= 0; i16--) {
            View childAt = getChildAt(i16);
            if (this.E == null) {
                this.E = new Rect();
            }
            childAt.getHitRect(this.E);
            if (this.E.contains((int) x16, (int) y16) && !i(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.F == null) {
                            this.F = new Matrix();
                        }
                        matrix.invert(this.F);
                        motionEventObtain.transform(this.F);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        int height = getHeight();
        boolean zI = i(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i16 = 0;
        if (zI) {
            int childCount = getChildCount();
            int i17 = 0;
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt = getChildAt(i18);
                if (childAt != view && childAt.getVisibility() == 0) {
                    Drawable background = childAt.getBackground();
                    if ((background != null && background.getOpacity() == -1) && j(childAt) && childAt.getHeight() >= height) {
                        if (a(childAt, 3)) {
                            int right = childAt.getRight();
                            if (right > i17) {
                                i17 = right;
                            }
                        } else {
                            int left = childAt.getLeft();
                            if (left < width) {
                                width = left;
                            }
                        }
                    }
                }
            }
            canvas.clipRect(i17, 0, width, getHeight());
            i16 = i17;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j16);
        canvas.restoreToCount(iSave);
        float f16 = this.f6820g;
        if (f16 > 0.0f && zI) {
            int i19 = this.f6819f;
            Paint paint = this.f6821h;
            paint.setColor((((int) ((((-16777216) & i19) >>> 24) * f16)) << 24) | (i19 & 16777215));
            canvas.drawRect(i16, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public View e() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if ((((LayoutParams) childAt.getLayoutParams()).f6840d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View f() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (j(childAt)) {
                if (!j(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((LayoutParams) childAt.getLayoutParams()).f6838b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public int g(View view) {
        if (!j(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i16 = ((LayoutParams) view.getLayoutParams()).f6837a;
        WeakHashMap weakHashMap = o1.f235921a;
        int iD = y0.d(this);
        if (i16 == 3) {
            int i17 = this.f6829s;
            if (i17 != 3) {
                return i17;
            }
            int i18 = iD == 0 ? this.f6831u : this.f6832v;
            if (i18 != 3) {
                return i18;
            }
        } else if (i16 == 5) {
            int i19 = this.f6830t;
            if (i19 != 3) {
                return i19;
            }
            int i26 = iD == 0 ? this.f6832v : this.f6831u;
            if (i26 != 3) {
                return i26;
            }
        } else if (i16 == 8388611) {
            int i27 = this.f6831u;
            if (i27 != 3) {
                return i27;
            }
            int i28 = iD == 0 ? this.f6829s : this.f6830t;
            if (i28 != 3) {
                return i28;
            }
        } else if (i16 == 8388613) {
            int i29 = this.f6832v;
            if (i29 != 3) {
                return i29;
            }
            int i36 = iD == 0 ? this.f6830t : this.f6829s;
            if (i36 != 3) {
                return i36;
            }
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        return this.f6817d;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.A;
    }

    public int h(View view) {
        int i16 = ((LayoutParams) view.getLayoutParams()).f6837a;
        WeakHashMap weakHashMap = o1.f235921a;
        return Gravity.getAbsoluteGravity(i16, y0.d(this));
    }

    public boolean i(View view) {
        return ((LayoutParams) view.getLayoutParams()).f6837a == 0;
    }

    public boolean j(View view) {
        int i16 = ((LayoutParams) view.getLayoutParams()).f6837a;
        WeakHashMap weakHashMap = o1.f235921a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i16, y0.d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public void k(View view) {
        if (!j(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f6828r) {
            layoutParams.f6838b = 1.0f;
            layoutParams.f6840d = 1;
            n(view, true);
        } else {
            layoutParams.f6840d |= 2;
            if (a(view, 3)) {
                this.f6822i.u(view, 0, view.getTop());
            } else {
                this.f6823m.u(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public void l(int i16, int i17) {
        View viewD;
        WeakHashMap weakHashMap = o1.f235921a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i17, y0.d(this));
        if (i17 == 3) {
            this.f6829s = i16;
        } else if (i17 == 5) {
            this.f6830t = i16;
        } else if (i17 == 8388611) {
            this.f6831u = i16;
        } else if (i17 == 8388613) {
            this.f6832v = i16;
        }
        if (i16 != 0) {
            (absoluteGravity == 3 ? this.f6822i : this.f6823m).b();
        }
        if (i16 != 1) {
            if (i16 == 2 && (viewD = d(absoluteGravity)) != null) {
                k(viewD);
                return;
            }
            return;
        }
        View viewD2 = d(absoluteGravity);
        if (viewD2 != null) {
            b(viewD2);
        }
    }

    public void m(View view, float f16) {
        int size;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f16 == layoutParams.f6838b) {
            return;
        }
        layoutParams.f6838b = f16;
        if (this.f6834x == null || ((ArrayList) r2).size() - 1 < 0) {
            return;
        }
        e.a(((ArrayList) this.f6834x).get(size));
        throw null;
    }

    public final void n(View view, boolean z16) {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if ((z16 || j(childAt)) && !(z16 && childAt == view)) {
                WeakHashMap weakHashMap = o1.f235921a;
                x0.s(childAt, 4);
            } else {
                WeakHashMap weakHashMap2 = o1.f235921a;
                x0.s(childAt, 1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6828r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6828r = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.C || this.A == null) {
            return;
        }
        Object obj = this.B;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.A.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.A.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055 A[LOOP:1: B:11:0x0022->B:24:0x0055, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0053 A[SYNTHETIC] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            if (f() != null) {
                keyEvent.startTracking();
                return true;
            }
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        View viewF = f();
        if (viewF != null && g(viewF) == 0) {
            c(false);
        }
        return viewF != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        float f16;
        int i26;
        boolean z17 = true;
        this.f6827q = true;
        int i27 = i18 - i16;
        int childCount = getChildCount();
        int i28 = 0;
        while (i28 < childCount) {
            View childAt = getChildAt(i28);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (i(childAt)) {
                    int i29 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i29, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i29, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f17 = measuredWidth;
                        i26 = (-measuredWidth) + ((int) (layoutParams.f6838b * f17));
                        f16 = (measuredWidth + i26) / f17;
                    } else {
                        float f18 = measuredWidth;
                        f16 = (i27 - r10) / f18;
                        i26 = i27 - ((int) (layoutParams.f6838b * f18));
                    }
                    boolean z18 = f16 != layoutParams.f6838b ? z17 : false;
                    int i36 = layoutParams.f6837a & 112;
                    if (i36 == 16) {
                        int i37 = i19 - i17;
                        int i38 = (i37 - measuredHeight) / 2;
                        int i39 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i38 < i39) {
                            i38 = i39;
                        } else {
                            int i46 = i38 + measuredHeight;
                            int i47 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i46 > i37 - i47) {
                                i38 = (i37 - i47) - measuredHeight;
                            }
                        }
                        childAt.layout(i26, i38, measuredWidth + i26, measuredHeight + i38);
                    } else if (i36 != 80) {
                        int i48 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i26, i48, measuredWidth + i26, measuredHeight + i48);
                    } else {
                        int i49 = i19 - i17;
                        childAt.layout(i26, (i49 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i26, i49 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z18) {
                        m(childAt, f16);
                    }
                    int i56 = layoutParams.f6838b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i56) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = c.f279565a;
                        arrayList.add(Integer.valueOf(i56));
                        Collections.reverse(arrayList);
                        ie0.a.d(childAt, arrayList.toArray(), "androidx/drawerlayout/widget/DrawerLayout", "onLayout", "(ZIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(childAt, "androidx/drawerlayout/widget/DrawerLayout", "onLayout", "(ZIIII)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
            i28++;
            z17 = true;
        }
        this.f6827q = false;
        this.f6828r = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewD;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        int i16 = savedState.f6841f;
        if (i16 != 0 && (viewD = d(i16)) != null) {
            k(viewD);
        }
        int i17 = savedState.f6842g;
        if (i17 != 3) {
            l(i17, 3);
        }
        int i18 = savedState.f6843h;
        if (i18 != 3) {
            l(i18, 5);
        }
        int i19 = savedState.f6844i;
        if (i19 != 3) {
            l(i19, 8388611);
        }
        int i26 = savedState.f6845m;
        if (i26 != 3) {
            l(i26, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i16) {
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i16).getLayoutParams();
            int i17 = layoutParams.f6840d;
            boolean z16 = i17 == 1;
            boolean z17 = i17 == 2;
            if (z16 || z17) {
                savedState.f6841f = layoutParams.f6837a;
                break;
            }
        }
        savedState.f6842g = this.f6829s;
        savedState.f6843h = this.f6830t;
        savedState.f6844i = this.f6831u;
        savedState.f6845m = this.f6832v;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            androidx.customview.widget.l r0 = r6.f6822i
            r0.m(r7)
            androidx.customview.widget.l r1 = r6.f6823m
            r1.m(r7)
            int r1 = r7.getAction()
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L59
            if (r1 == r3) goto L20
            r7 = 3
            if (r1 == r7) goto L1a
            goto L67
        L1a:
            r6.c(r3)
            r6.f6833w = r2
            goto L67
        L20:
            float r1 = r7.getX()
            float r7 = r7.getY()
            int r4 = (int) r1
            int r5 = (int) r7
            android.view.View r4 = r0.j(r4, r5)
            if (r4 == 0) goto L54
            boolean r4 = r6.i(r4)
            if (r4 == 0) goto L54
            float r4 = r6.f6835y
            float r1 = r1 - r4
            float r4 = r6.f6836z
            float r7 = r7 - r4
            int r0 = r0.f6796b
            float r1 = r1 * r1
            float r7 = r7 * r7
            float r1 = r1 + r7
            int r0 = r0 * r0
            float r7 = (float) r0
            int r7 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r7 >= 0) goto L54
            android.view.View r7 = r6.e()
            if (r7 == 0) goto L54
            int r7 = r6.g(r7)
            r0 = 2
            if (r7 != r0) goto L55
        L54:
            r2 = r3
        L55:
            r6.c(r2)
            goto L67
        L59:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f6835y = r0
            r6.f6836z = r7
            r6.f6833w = r2
        L67:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z16) {
        super.requestDisallowInterceptTouchEvent(z16);
        if (z16) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f6827q) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f16) {
        this.f6817d = f16;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (j(childAt)) {
                float f17 = this.f6817d;
                WeakHashMap weakHashMap = o1.f235921a;
                d1.s(childAt, f17);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        if (dVar != null) {
            if (this.f6834x == null) {
                this.f6834x = new ArrayList();
            }
            ((ArrayList) this.f6834x).add(dVar);
        }
    }

    public void setDrawerLockMode(int i16) {
        l(i16, 3);
        l(i16, 5);
    }

    public void setScrimColor(int i16) {
        this.f6819f = i16;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.A = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i16) {
        this.A = new ColorDrawable(i16);
        invalidate();
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        new m4.c();
        this.f6819f = -1728053248;
        this.f6821h = new Paint();
        this.f6828r = true;
        this.f6829s = 3;
        this.f6830t = 3;
        this.f6831u = 3;
        this.f6832v = 3;
        setDescendantFocusability(262144);
        float f16 = getResources().getDisplayMetrics().density;
        this.f6818e = (int) ((64.0f * f16) + 0.5f);
        float f17 = 400.0f * f16;
        b bVar = new b(this, 3);
        this.f6824n = bVar;
        b bVar2 = new b(this, 5);
        this.f6825o = bVar2;
        l lVarI = l.i(this, 1.0f, bVar);
        this.f6822i = lVarI;
        lVarI.f6810p = 1;
        lVarI.f6808n = f17;
        bVar.f6847b = lVarI;
        l lVarI2 = l.i(this, 1.0f, bVar2);
        this.f6823m = lVarI2;
        lVarI2.f6810p = 2;
        lVarI2.f6808n = f17;
        bVar2.f6847b = lVarI2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.s(this, 1);
        o1.l(this, new m4.b(this));
        setMotionEventSplittingEnabled(false);
        if (x0.b(this)) {
            setOnApplyWindowInsetsListener(new m4.a(this));
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(G);
            try {
                this.A = typedArrayObtainStyledAttributes.getDrawable(0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f6817d = f16 * 10.0f;
        this.D = new ArrayList();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setStatusBarBackground(int i16) {
        Drawable drawableB;
        if (i16 != 0) {
            Context context = getContext();
            Object obj = j.f369215a;
            drawableB = u3.e.b(context, i16);
        } else {
            drawableB = null;
        }
        this.A = drawableB;
        invalidate();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public final int f6837a;

        /* renamed from: b, reason: collision with root package name */
        public float f6838b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f6839c;

        /* renamed from: d, reason: collision with root package name */
        public int f6840d;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6837a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.H);
            this.f6837a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f6837a = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f6837a = 0;
            this.f6837a = layoutParams.f6837a;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6837a = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6837a = 0;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        public int f6841f;

        /* renamed from: g, reason: collision with root package name */
        public int f6842g;

        /* renamed from: h, reason: collision with root package name */
        public int f6843h;

        /* renamed from: i, reason: collision with root package name */
        public int f6844i;

        /* renamed from: m, reason: collision with root package name */
        public int f6845m;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f6841f = 0;
            this.f6841f = parcel.readInt();
            this.f6842g = parcel.readInt();
            this.f6843h = parcel.readInt();
            this.f6844i = parcel.readInt();
            this.f6845m = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeInt(this.f6841f);
            parcel.writeInt(this.f6842g);
            parcel.writeInt(this.f6843h);
            parcel.writeInt(this.f6844i);
            parcel.writeInt(this.f6845m);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f6841f = 0;
        }
    }
}
