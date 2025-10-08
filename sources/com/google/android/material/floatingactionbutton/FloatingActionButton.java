package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.j0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.b;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.stateful.ExtendableSavedState;
import com.tencent.mm.R;
import g4.a1;
import g4.o1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import m9.h;
import t9.a;
import u9.c;
import u9.d;
import u9.e;
import u9.l;
import u9.n;
import v9.d0;
import v9.e0;
import v9.g;

@b(Behavior.class)
/* loaded from: classes12.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements a {

    /* renamed from: e */
    public ColorStateList f26122e;

    /* renamed from: f */
    public PorterDuff.Mode f26123f;

    /* renamed from: g */
    public ColorStateList f26124g;

    /* renamed from: h */
    public PorterDuff.Mode f26125h;

    /* renamed from: i */
    public ColorStateList f26126i;

    /* renamed from: m */
    public int f26127m;

    /* renamed from: n */
    public int f26128n;

    /* renamed from: o */
    public int f26129o;

    /* renamed from: p */
    public final int f26130p;

    /* renamed from: q */
    public boolean f26131q;

    /* renamed from: r */
    public final Rect f26132r;

    /* renamed from: s */
    public final Rect f26133s;

    /* renamed from: t */
    public final j0 f26134t;

    /* renamed from: u */
    public final t9.b f26135u;

    /* renamed from: v */
    public l f26136v;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.ff);
    }

    private l getImpl() {
        if (this.f26136v == null) {
            this.f26136v = new n(this, new u9.b(this));
        }
        return this.f26136v;
    }

    public static int m(int i16, int i17) {
        int mode = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i17);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i16, size);
        }
        if (mode == 0) {
            return i16;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    public void c(Animator.AnimatorListener animatorListener) {
        l impl = getImpl();
        if (impl.f371585r == null) {
            impl.f371585r = new ArrayList();
        }
        impl.f371585r.add(animatorListener);
    }

    public void d(Animator.AnimatorListener animatorListener) {
        l impl = getImpl();
        if (impl.f371584q == null) {
            impl.f371584q = new ArrayList();
        }
        impl.f371584q.add(animatorListener);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public boolean e(Rect rect) {
        WeakHashMap weakHashMap = o1.f235921a;
        if (!a1.c(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        i(rect);
        return true;
    }

    public final int f(int i16) {
        int i17 = this.f26128n;
        if (i17 != 0) {
            return i17;
        }
        Resources resources = getResources();
        return i16 != -1 ? i16 != 1 ? resources.getDimensionPixelSize(R.dimen.tf) : resources.getDimensionPixelSize(R.dimen.te) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? f(1) : f(0);
    }

    public void g(u9.a aVar, boolean z16) {
        l impl = getImpl();
        VisibilityAwareImageButton visibilityAwareImageButton = impl.f371586s;
        boolean z17 = false;
        if (visibilityAwareImageButton.getVisibility() != 0 ? impl.f371568a != 2 : impl.f371568a == 1) {
            return;
        }
        Animator animator = impl.f371569b;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = o1.f235921a;
        VisibilityAwareImageButton visibilityAwareImageButton2 = impl.f371586s;
        if (a1.c(visibilityAwareImageButton2) && !visibilityAwareImageButton2.isInEditMode()) {
            z17 = true;
        }
        if (!z17) {
            visibilityAwareImageButton.a(z16 ? 8 : 4, z16);
            return;
        }
        h hVar = impl.f371571d;
        if (hVar == null) {
            if (impl.f371573f == null) {
                impl.f371573f = h.b(visibilityAwareImageButton.getContext(), R.animator.c);
            }
            hVar = impl.f371573f;
        }
        AnimatorSet animatorSetB = impl.b(hVar, 0.0f, 0.0f, 0.0f);
        animatorSetB.addListener(new c(impl, z16, null));
        ArrayList arrayList = impl.f371585r;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetB.start();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f26122e;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f26123f;
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f371580m;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f371581n;
    }

    public Drawable getContentBackground() {
        return getImpl().f371578k;
    }

    public int getCustomSize() {
        return this.f26128n;
    }

    public int getExpandedComponentIdHint() {
        return this.f26135u.f362435c;
    }

    public h getHideMotionSpec() {
        return getImpl().f371571d;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f26126i;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f26126i;
    }

    public h getShowMotionSpec() {
        return getImpl().f371570c;
    }

    public int getSize() {
        return this.f26127m;
    }

    public int getSizeDimension() {
        return f(this.f26127m);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f26124g;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f26125h;
    }

    public boolean getUseCompatPadding() {
        return this.f26131q;
    }

    public boolean h() {
        l impl = getImpl();
        if (impl.f371586s.getVisibility() != 0) {
            if (impl.f371568a != 2) {
                return false;
            }
        } else if (impl.f371568a == 1) {
            return false;
        }
        return true;
    }

    public final void i(Rect rect) {
        int i16 = rect.left;
        Rect rect2 = this.f26132r;
        rect.left = i16 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void j() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f26124g;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f26125h;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(h0.j(colorForState, mode));
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().g();
    }

    public void k(Animator.AnimatorListener animatorListener) {
        ArrayList arrayList = getImpl().f371585r;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    public void l(Animator.AnimatorListener animatorListener) {
        ArrayList arrayList = getImpl().f371584q;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    public void n(u9.a aVar, boolean z16) {
        l impl = getImpl();
        if (impl.f371586s.getVisibility() == 0 ? impl.f371568a != 1 : impl.f371568a == 2) {
            return;
        }
        Animator animator = impl.f371569b;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = o1.f235921a;
        VisibilityAwareImageButton visibilityAwareImageButton = impl.f371586s;
        boolean z17 = a1.c(visibilityAwareImageButton) && !visibilityAwareImageButton.isInEditMode();
        Matrix matrix = impl.f371591x;
        if (!z17) {
            visibilityAwareImageButton.a(0, z16);
            visibilityAwareImageButton.setAlpha(1.0f);
            visibilityAwareImageButton.setScaleY(1.0f);
            visibilityAwareImageButton.setScaleX(1.0f);
            impl.f371583p = 1.0f;
            impl.a(1.0f, matrix);
            visibilityAwareImageButton.setImageMatrix(matrix);
            return;
        }
        if (visibilityAwareImageButton.getVisibility() != 0) {
            visibilityAwareImageButton.setAlpha(0.0f);
            visibilityAwareImageButton.setScaleY(0.0f);
            visibilityAwareImageButton.setScaleX(0.0f);
            impl.f371583p = 0.0f;
            impl.a(0.0f, matrix);
            visibilityAwareImageButton.setImageMatrix(matrix);
        }
        h hVar = impl.f371570c;
        if (hVar == null) {
            if (impl.f371572e == null) {
                impl.f371572e = h.b(visibilityAwareImageButton.getContext(), R.animator.d);
            }
            hVar = impl.f371572e;
        }
        AnimatorSet animatorSetB = impl.b(hVar, 1.0f, 1.0f, 1.0f);
        animatorSetB.addListener(new d(impl, z16, null));
        ArrayList arrayList = impl.f371584q;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        l impl = getImpl();
        impl.getClass();
        if (!(impl instanceof n)) {
            if (impl.f371592y == null) {
                impl.f371592y = new e(impl);
            }
            impl.f371586s.getViewTreeObserver().addOnPreDrawListener(impl.f371592y);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l impl = getImpl();
        if (impl.f371592y != null) {
            impl.f371586s.getViewTreeObserver().removeOnPreDrawListener(impl.f371592y);
            impl.f371592y = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        int sizeDimension = getSizeDimension();
        this.f26129o = (sizeDimension - this.f26130p) / 2;
        getImpl().o();
        int iMin = Math.min(m(sizeDimension, i16), m(sizeDimension, i17));
        Rect rect = this.f26132r;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.f6787d);
        Bundle bundle = (Bundle) extendableSavedState.f26167f.getOrDefault("expandableWidgetHelper", null);
        t9.b bVar = this.f26135u;
        bVar.getClass();
        bVar.f362434b = bundle.getBoolean("expanded", false);
        bVar.f362435c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.f362434b) {
            View view = bVar.f362433a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).i(view);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(super.onSaveInstanceState());
        t0.n nVar = extendableSavedState.f26167f;
        t9.b bVar = this.f26135u;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.f362434b);
        bundle.putInt("expandedComponentIdHint", bVar.f362435c);
        nVar.put("expandableWidgetHelper", bundle);
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Rect rect = this.f26133s;
            if (e(rect) && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f26122e != colorStateList) {
            this.f26122e = colorStateList;
            l impl = getImpl();
            Drawable drawable = impl.f371575h;
            if (drawable != null) {
                y3.b.h(drawable, colorStateList);
            }
            v9.d dVar = impl.f371577j;
            if (dVar != null) {
                if (colorStateList != null) {
                    dVar.f380274k = colorStateList.getColorForState(dVar.getState(), dVar.f380274k);
                }
                dVar.f380273j = colorStateList;
                dVar.f380275l = true;
                dVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f26123f != mode) {
            this.f26123f = mode;
            Drawable drawable = getImpl().f371575h;
            if (drawable != null) {
                y3.b.i(drawable, mode);
            }
        }
    }

    public void setCompatElevation(float f16) {
        l impl = getImpl();
        if (impl.f371579l != f16) {
            impl.f371579l = f16;
            impl.k(f16, impl.f371580m, impl.f371581n);
        }
    }

    public void setCompatElevationResource(int i16) {
        setCompatElevation(getResources().getDimension(i16));
    }

    public void setCompatHoveredFocusedTranslationZ(float f16) {
        l impl = getImpl();
        if (impl.f371580m != f16) {
            impl.f371580m = f16;
            impl.k(impl.f371579l, f16, impl.f371581n);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i16) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i16));
    }

    public void setCompatPressedTranslationZ(float f16) {
        l impl = getImpl();
        if (impl.f371581n != f16) {
            impl.f371581n = f16;
            impl.k(impl.f371579l, impl.f371580m, f16);
        }
    }

    public void setCompatPressedTranslationZResource(int i16) {
        setCompatPressedTranslationZ(getResources().getDimension(i16));
    }

    public void setCustomSize(int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        this.f26128n = i16;
    }

    public void setExpandedComponentIdHint(int i16) {
        this.f26135u.f362435c = i16;
    }

    public void setHideMotionSpec(h hVar) {
        getImpl().f371571d = hVar;
    }

    public void setHideMotionSpecResource(int i16) {
        setHideMotionSpec(h.b(getContext(), i16));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        l impl = getImpl();
        float f16 = impl.f371583p;
        impl.f371583p = f16;
        Matrix matrix = impl.f371591x;
        impl.a(f16, matrix);
        impl.f371586s.setImageMatrix(matrix);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i16) {
        this.f26134t.c(i16);
    }

    public void setRippleColor(int i16) {
        setRippleColor(ColorStateList.valueOf(i16));
    }

    public void setShowMotionSpec(h hVar) {
        getImpl().f371570c = hVar;
    }

    public void setShowMotionSpecResource(int i16) {
        setShowMotionSpec(h.b(getContext(), i16));
    }

    public void setSize(int i16) {
        this.f26128n = 0;
        if (i16 != this.f26127m) {
            this.f26127m = i16;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f26124g != colorStateList) {
            this.f26124g = colorStateList;
            j();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f26125h != mode) {
            this.f26125h = mode;
            j();
        }
    }

    public void setUseCompatPadding(boolean z16) {
        if (this.f26131q != z16) {
            this.f26131q = z16;
            getImpl().i();
        }
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* renamed from: d */
        public Rect f26137d;

        /* renamed from: e */
        public final boolean f26138e;

        public BaseBehavior() {
            this.f26138e = true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.f26132r;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void c(androidx.coordinatorlayout.widget.c cVar) {
            if (cVar.f6688h == 0) {
                cVar.f6688h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                x(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof androidx.coordinatorlayout.widget.c ? ((androidx.coordinatorlayout.widget.c) layoutParams).f6681a instanceof BottomSheetBehavior : false) {
                    y(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean f(CoordinatorLayout coordinatorLayout, View view, int i16) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayList = (ArrayList) coordinatorLayout.l(floatingActionButton);
            int size = arrayList.size();
            int i17 = 0;
            for (int i18 = 0; i18 < size; i18++) {
                View view2 = (View) arrayList.get(i18);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof androidx.coordinatorlayout.widget.c ? ((androidx.coordinatorlayout.widget.c) layoutParams).f6681a instanceof BottomSheetBehavior : false) && y(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (x(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.t(floatingActionButton, i16);
            Rect rect = floatingActionButton.f26132r;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) floatingActionButton.getLayoutParams();
            int i19 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) cVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) cVar).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) cVar).bottomMargin) {
                i17 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) cVar).topMargin) {
                i17 = -rect.top;
            }
            if (i17 != 0) {
                WeakHashMap weakHashMap = o1.f235921a;
                floatingActionButton.offsetTopAndBottom(i17);
            }
            if (i19 == 0) {
                return true;
            }
            WeakHashMap weakHashMap2 = o1.f235921a;
            floatingActionButton.offsetLeftAndRight(i19);
            return true;
        }

        public final boolean w(View view, FloatingActionButton floatingActionButton) {
            return this.f26138e && ((androidx.coordinatorlayout.widget.c) floatingActionButton.getLayoutParams()).f6686f == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        public final boolean x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!w(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f26137d == null) {
                this.f26137d = new Rect();
            }
            Rect rect = this.f26137d;
            g.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.g(null, false);
                return true;
            }
            floatingActionButton.n(null, false);
            return true;
        }

        public final boolean y(View view, FloatingActionButton floatingActionButton) {
            if (!w(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((androidx.coordinatorlayout.widget.c) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.g(null, false);
                return true;
            }
            floatingActionButton.n(null, false);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l9.a.f296761k);
            this.f26138e = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f26132r = new Rect();
        this.f26133s = new Rect();
        TypedArray typedArrayD = d0.d(context, attributeSet, l9.a.f296760j, i16, R.style.v5, new int[0]);
        this.f26122e = y9.a.a(context, typedArrayD, 0);
        this.f26123f = e0.a(typedArrayD.getInt(1, -1), null);
        this.f26126i = y9.a.a(context, typedArrayD, 10);
        this.f26127m = typedArrayD.getInt(5, -1);
        this.f26128n = typedArrayD.getDimensionPixelSize(4, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(2, 0);
        float dimension = typedArrayD.getDimension(3, 0.0f);
        float dimension2 = typedArrayD.getDimension(7, 0.0f);
        float dimension3 = typedArrayD.getDimension(9, 0.0f);
        this.f26131q = typedArrayD.getBoolean(12, false);
        int dimensionPixelSize2 = typedArrayD.getDimensionPixelSize(8, 0);
        this.f26130p = dimensionPixelSize2;
        h hVarA = h.a(context, typedArrayD, 11);
        h hVarA2 = h.a(context, typedArrayD, 6);
        typedArrayD.recycle();
        j0 j0Var = new j0(this);
        this.f26134t = j0Var;
        j0Var.b(attributeSet, i16);
        this.f26135u = new t9.b(this);
        getImpl().m(this.f26122e, this.f26123f, this.f26126i, dimensionPixelSize);
        l impl = getImpl();
        if (impl.f371579l != dimension) {
            impl.f371579l = dimension;
            impl.k(dimension, impl.f371580m, impl.f371581n);
        }
        l impl2 = getImpl();
        if (impl2.f371580m != dimension2) {
            impl2.f371580m = dimension2;
            impl2.k(impl2.f371579l, dimension2, impl2.f371581n);
        }
        l impl3 = getImpl();
        if (impl3.f371581n != dimension3) {
            impl3.f371581n = dimension3;
            impl3.k(impl3.f371579l, impl3.f371580m, dimension3);
        }
        l impl4 = getImpl();
        if (impl4.f371582o != dimensionPixelSize2) {
            impl4.f371582o = dimensionPixelSize2;
            float f16 = impl4.f371583p;
            impl4.f371583p = f16;
            Matrix matrix = impl4.f371591x;
            impl4.a(f16, matrix);
            impl4.f371586s.setImageMatrix(matrix);
        }
        getImpl().f371570c = hVarA;
        getImpl().f371571d = hVarA2;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f26126i != colorStateList) {
            this.f26126i = colorStateList;
            getImpl().n(this.f26126i);
        }
    }
}
