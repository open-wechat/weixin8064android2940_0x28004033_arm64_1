package androidx.slidingpanelayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.l;
import g4.o1;
import g4.x0;
import g4.y0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import u3.j;

/* loaded from: classes12.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public int f8005d;

    /* renamed from: e, reason: collision with root package name */
    public int f8006e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f8007f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f8008g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8009h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f8010i;

    /* renamed from: m, reason: collision with root package name */
    public View f8011m;

    /* renamed from: n, reason: collision with root package name */
    public float f8012n;

    /* renamed from: o, reason: collision with root package name */
    public float f8013o;

    /* renamed from: p, reason: collision with root package name */
    public int f8014p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f8015q;

    /* renamed from: r, reason: collision with root package name */
    public int f8016r;

    /* renamed from: s, reason: collision with root package name */
    public float f8017s;

    /* renamed from: t, reason: collision with root package name */
    public float f8018t;

    /* renamed from: u, reason: collision with root package name */
    public final l f8019u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f8020v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f8021w;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f8022x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f8023y;

    /* loaded from: classes10.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new e();

        /* renamed from: f, reason: collision with root package name */
        public boolean f8029f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8029f = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeInt(this.f8029f ? 1 : 0);
        }
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(View view, float f16, int i16) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f16 <= 0.0f || i16 == 0) {
            if (view.getLayerType() != 0) {
                Paint paint = layoutParams.f8028d;
                if (paint != null) {
                    paint.setColorFilter(null);
                }
                b bVar = new b(this, view);
                this.f8023y.add(bVar);
                WeakHashMap weakHashMap = o1.f235921a;
                x0.m(this, bVar);
                return;
            }
            return;
        }
        int i17 = (((int) ((((-16777216) & i16) >>> 24) * f16)) << 24) | (i16 & 16777215);
        if (layoutParams.f8028d == null) {
            layoutParams.f8028d = new Paint();
        }
        layoutParams.f8028d.setColorFilter(new PorterDuffColorFilter(i17, PorterDuff.Mode.SRC_OVER));
        if (view.getLayerType() != 2) {
            view.setLayerType(2, layoutParams.f8028d);
        }
        Paint paint2 = ((LayoutParams) view.getLayoutParams()).f8028d;
        WeakHashMap weakHashMap2 = o1.f235921a;
        y0.i(view, paint2);
    }

    public boolean b(View view) {
        if (view == null) {
            return false;
        }
        return this.f8010i && ((LayoutParams) view.getLayoutParams()).f8027c && this.f8012n > 0.0f;
    }

    public boolean c() {
        WeakHashMap weakHashMap = o1.f235921a;
        return y0.d(this) == 1;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        l lVar = this.f8019u;
        if (lVar.h(true)) {
            if (!this.f8010i) {
                lVar.a();
            } else {
                WeakHashMap weakHashMap = o1.f235921a;
                x0.k(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(float r10) {
        /*
            r9 = this;
            boolean r0 = r9.c()
            android.view.View r1 = r9.f8011m
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams r1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout.LayoutParams) r1
            boolean r2 = r1.f8027c
            r3 = 0
            if (r2 == 0) goto L1c
            if (r0 == 0) goto L16
            int r1 = r1.rightMargin
            goto L18
        L16:
            int r1 = r1.leftMargin
        L18:
            if (r1 > 0) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = r3
        L1d:
            int r2 = r9.getChildCount()
        L21:
            if (r3 >= r2) goto L57
            android.view.View r4 = r9.getChildAt(r3)
            android.view.View r5 = r9.f8011m
            if (r4 != r5) goto L2c
            goto L54
        L2c:
            float r5 = r9.f8013o
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r6 - r5
            int r7 = r9.f8016r
            float r8 = (float) r7
            float r5 = r5 * r8
            int r5 = (int) r5
            r9.f8013o = r10
            float r8 = r6 - r10
            float r7 = (float) r7
            float r8 = r8 * r7
            int r7 = (int) r8
            int r5 = r5 - r7
            if (r0 == 0) goto L42
            int r5 = -r5
        L42:
            r4.offsetLeftAndRight(r5)
            if (r1 == 0) goto L54
            float r5 = r9.f8013o
            if (r0 == 0) goto L4d
            float r5 = r5 - r6
            goto L4f
        L4d:
            float r5 = r6 - r5
        L4f:
            int r6 = r9.f8006e
            r9.a(r4, r5, r6)
        L54:
            int r3 = r3 + 1
            goto L21
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.d(float):void");
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i16;
        int right;
        super.draw(canvas);
        Drawable drawable = c() ? this.f8008g : this.f8007f;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (c()) {
            right = childAt.getRight();
            i16 = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i17 = left - intrinsicWidth;
            i16 = left;
            right = i17;
        }
        drawable.setBounds(right, top, i16, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f8010i && !layoutParams.f8026b && this.f8011m != null) {
            Rect rect = this.f8022x;
            canvas.getClipBounds(rect);
            if (c()) {
                rect.left = Math.max(rect.left, this.f8011m.getRight());
            } else {
                rect.right = Math.min(rect.right, this.f8011m.getLeft());
            }
            canvas.clipRect(rect);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j16);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    public void e() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 4) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "androidx/slidingpanelayout/widget/SlidingPaneLayout", "setAllChildrenVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt, "androidx/slidingpanelayout/widget/SlidingPaneLayout", "setAllChildrenVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public boolean f(float f16, int i16) {
        int paddingLeft;
        if (!this.f8010i) {
            return false;
        }
        boolean zC = c();
        LayoutParams layoutParams = (LayoutParams) this.f8011m.getLayoutParams();
        if (zC) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + (f16 * this.f8014p)) + this.f8011m.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + (f16 * this.f8014p));
        }
        View view = this.f8011m;
        if (!this.f8019u.u(view, paddingLeft, view.getTop())) {
            return false;
        }
        e();
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(this);
        return true;
    }

    public void g(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View childAt;
        boolean z16;
        View view2 = view;
        boolean zC = c();
        int width = zC ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zC ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !view.isOpaque()) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
        }
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount && (childAt = getChildAt(i16)) != view2) {
            if (childAt.getVisibility() == 8) {
                z16 = zC;
            } else {
                z16 = zC;
                int i17 = (Math.max(zC ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zC ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "androidx/slidingpanelayout/widget/SlidingPaneLayout", "updateObscuredViewsVisibility", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt, "androidx/slidingpanelayout/widget/SlidingPaneLayout", "updateObscuredViewsVisibility", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i16++;
            view2 = view;
            zC = z16;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public int getCoveredFadeColor() {
        return this.f8006e;
    }

    public int getParallaxDistance() {
        return this.f8016r;
    }

    public int getSliderFadeColor() {
        return this.f8005d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8021w = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8021w = true;
        ArrayList arrayList = this.f8023y;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((b) arrayList.get(i16)).run();
        }
        arrayList.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z16;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        boolean z17 = this.f8010i;
        l lVar = this.f8019u;
        if (!z17 && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f8020v = !lVar.l(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f8010i || (this.f8015q && actionMasked != 0)) {
            lVar.b();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            lVar.b();
            return false;
        }
        if (actionMasked == 0) {
            this.f8015q = false;
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            this.f8017s = x16;
            this.f8018t = y16;
            if (lVar.l(this.f8011m, (int) x16, (int) y16) && b(this.f8011m)) {
                z16 = true;
            }
            return lVar.t(motionEvent) || z16;
        }
        if (actionMasked == 2) {
            float x17 = motionEvent.getX();
            float y17 = motionEvent.getY();
            float fAbs = Math.abs(x17 - this.f8017s);
            float fAbs2 = Math.abs(y17 - this.f8018t);
            if (fAbs > lVar.f6796b && fAbs2 > fAbs) {
                lVar.b();
                this.f8015q = true;
                return false;
            }
        }
        z16 = false;
        if (lVar.t(motionEvent)) {
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int i26;
        int i27;
        int i28;
        int i29;
        boolean zC = c();
        l lVar = this.f8019u;
        if (zC) {
            lVar.f6810p = 2;
        } else {
            lVar.f6810p = 1;
        }
        int i36 = i18 - i16;
        int paddingRight = zC ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zC ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f8021w) {
            this.f8012n = (this.f8010i && this.f8020v) ? 1.0f : 0.0f;
        }
        int i37 = paddingRight;
        for (int i38 = 0; i38 < childCount; i38++) {
            View childAt = getChildAt(i38);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f8026b) {
                    int i39 = i36 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i39 - this.f8009h) - i37) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.f8014p = iMin;
                    int i46 = zC ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.f8027c = ((i37 + i46) + iMin) + (measuredWidth / 2) > i39;
                    int i47 = (int) (iMin * this.f8012n);
                    i37 += i46 + i47;
                    this.f8012n = i47 / iMin;
                    i26 = 0;
                } else if (!this.f8010i || (i27 = this.f8016r) == 0) {
                    i37 = paddingRight;
                    i26 = 0;
                } else {
                    i26 = (int) ((1.0f - this.f8012n) * i27);
                    i37 = paddingRight;
                }
                if (zC) {
                    i29 = (i36 - i37) + i26;
                    i28 = i29 - measuredWidth;
                } else {
                    i28 = i37 - i26;
                    i29 = i28 + measuredWidth;
                }
                childAt.layout(i28, paddingTop, i29, childAt.getMeasuredHeight() + paddingTop);
                paddingRight += childAt.getWidth();
            }
        }
        if (this.f8021w) {
            if (this.f8010i) {
                if (this.f8016r != 0) {
                    d(this.f8012n);
                }
                if (((LayoutParams) this.f8011m.getLayoutParams()).f8027c) {
                    a(this.f8011m, this.f8012n, this.f8005d);
                }
            } else {
                for (int i48 = 0; i48 < childCount; i48++) {
                    a(getChildAt(i48), 0.0f, this.f8005d);
                }
            }
            g(this.f8011m);
        }
        this.f8021w = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3 A[PHI: r13
  0x00a3: PHI (r13v2 float) = (r13v1 float), (r13v8 float) binds: [B:33:0x009a, B:35:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0130  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r21, int r22) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        if (savedState.f8029f) {
            if (this.f8021w || f(1.0f, 0)) {
                this.f8020v = true;
            }
        } else if (this.f8021w || f(0.0f, 0)) {
            this.f8020v = false;
        }
        this.f8020v = savedState.f8029f;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        boolean z16 = this.f8010i;
        savedState.f8029f = z16 ? !z16 || this.f8012n == 1.0f : this.f8020v;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        if (i16 != i18) {
            this.f8021w = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f8010i) {
            return super.onTouchEvent(motionEvent);
        }
        l lVar = this.f8019u;
        lVar.m(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            this.f8017s = x16;
            this.f8018t = y16;
        } else if (actionMasked == 1 && b(this.f8011m)) {
            float x17 = motionEvent.getX();
            float y17 = motionEvent.getY();
            float f16 = x17 - this.f8017s;
            float f17 = y17 - this.f8018t;
            int i16 = lVar.f6796b;
            if ((f16 * f16) + (f17 * f17) < i16 * i16 && lVar.l(this.f8011m, (int) x17, (int) y17) && (this.f8021w || f(0.0f, 0))) {
                this.f8020v = false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f8010i) {
            return;
        }
        this.f8020v = view == this.f8011m;
    }

    public void setCoveredFadeColor(int i16) {
        this.f8006e = i16;
    }

    public void setPanelSlideListener(d dVar) {
    }

    public void setParallaxDistance(int i16) {
        this.f8016r = i16;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.f8007f = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.f8008g = drawable;
    }

    @Deprecated
    public void setShadowResource(int i16) {
        setShadowDrawable(getResources().getDrawable(i16));
    }

    public void setShadowResourceLeft(int i16) {
        Context context = getContext();
        Object obj = j.f369215a;
        setShadowDrawableLeft(u3.e.b(context, i16));
    }

    public void setShadowResourceRight(int i16) {
        Context context = getContext();
        Object obj = j.f369215a;
        setShadowDrawableRight(u3.e.b(context, i16));
    }

    public void setSliderFadeColor(int i16) {
        this.f8005d = i16;
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: e, reason: collision with root package name */
        public static final int[] f8024e = {R.attr.layout_weight};

        /* renamed from: a, reason: collision with root package name */
        public final float f8025a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f8026b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f8027c;

        /* renamed from: d, reason: collision with root package name */
        public Paint f8028d;

        public LayoutParams() {
            super(-1, -1);
            this.f8025a = 0.0f;
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f8025a = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8025a = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8025a = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8025a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8024e);
            this.f8025a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f8005d = -858993460;
        this.f8021w = true;
        this.f8022x = new Rect();
        this.f8023y = new ArrayList();
        float f16 = context.getResources().getDisplayMetrics().density;
        this.f8009h = (int) ((32.0f * f16) + 0.5f);
        setWillNotDraw(false);
        o1.l(this, new a(this));
        x0.s(this, 1);
        l lVarI = l.i(this, 0.5f, new c(this));
        this.f8019u = lVarI;
        lVarI.f6808n = f16 * 400.0f;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
