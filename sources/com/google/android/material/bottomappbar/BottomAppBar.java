package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.tencent.mm.R;
import g4.a1;
import g4.o1;
import g4.x0;
import g4.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import v9.d0;

/* loaded from: classes12.dex */
public class BottomAppBar extends Toolbar implements androidx.coordinatorlayout.widget.a {

    /* renamed from: u1, reason: collision with root package name */
    public static final /* synthetic */ int f25991u1 = 0;
    public final int W;

    /* renamed from: l1, reason: collision with root package name */
    public Animator f25992l1;

    /* renamed from: p0, reason: collision with root package name */
    public final ba.c f25993p0;

    /* renamed from: p1, reason: collision with root package name */
    public Animator f25994p1;

    /* renamed from: q1, reason: collision with root package name */
    public int f25995q1;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f25996r1;

    /* renamed from: s1, reason: collision with root package name */
    public boolean f25997s1;

    /* renamed from: t1, reason: collision with root package name */
    public final AnimatorListenerAdapter f25998t1;

    /* renamed from: x0, reason: collision with root package name */
    public final i f25999x0;

    /* renamed from: y0, reason: collision with root package name */
    public Animator f26000y0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new h();

        /* renamed from: f, reason: collision with root package name */
        public int f26002f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f26003g;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f26002f = parcel.readInt();
            this.f26003g = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeInt(this.f26002f);
            parcel.writeInt(this.f26003g ? 1 : 0);
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f34958b3);
    }

    private ActionMenuView getActionMenuView() {
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    private float getFabTranslationX() {
        return t(this.f25995q1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationY() {
        return u(this.f25997s1);
    }

    public static void r(BottomAppBar bottomAppBar, boolean z16) {
        bottomAppBar.getClass();
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.c(bottomAppBar)) {
            Animator animator = bottomAppBar.f26000y0;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            boolean z17 = z16 && bottomAppBar.v();
            if (z17) {
                bottomAppBar.f25999x0.f26019e = bottomAppBar.getFabTranslationX();
            }
            float[] fArr = new float[2];
            fArr[0] = bottomAppBar.f25993p0.f13672o;
            fArr[1] = z17 ? 1.0f : 0.0f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            valueAnimatorOfFloat.addUpdateListener(new f(bottomAppBar));
            valueAnimatorOfFloat.setDuration(300L);
            arrayList.add(valueAnimatorOfFloat);
            FloatingActionButton floatingActionButtonS = bottomAppBar.s();
            if (floatingActionButtonS != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButtonS, "translationY", bottomAppBar.u(z16));
                objectAnimatorOfFloat.setDuration(300L);
                arrayList.add(objectAnimatorOfFloat);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            bottomAppBar.f26000y0 = animatorSet;
            animatorSet.addListener(new e(bottomAppBar));
            bottomAppBar.f26000y0.start();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f25993p0.f13681x;
    }

    @Override // androidx.coordinatorlayout.widget.a
    public CoordinatorLayout.Behavior<BottomAppBar> getBehavior() {
        return new Behavior();
    }

    public float getCradleVerticalOffset() {
        return this.f25999x0.f26018d;
    }

    public int getFabAlignmentMode() {
        return this.f25995q1;
    }

    public float getFabCradleMargin() {
        return this.f25999x0.f26016b;
    }

    public float getFabCradleRoundedCornerRadius() {
        return this.f25999x0.f26015a;
    }

    public boolean getHideOnScroll() {
        return this.f25996r1;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        Animator animator = this.f26000y0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f25994p1;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.f25992l1;
        if (animator3 != null) {
            animator3.cancel();
        }
        x();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        this.f25995q1 = savedState.f26002f;
        this.f25997s1 = savedState.f26003g;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f26002f = this.f25995q1;
        savedState.f26003g = this.f25997s1;
        return savedState;
    }

    public final FloatingActionButton s() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
        List list = (List) coordinatorLayout.f6663e.f332806b.getOrDefault(this, null);
        ArrayList arrayList = (ArrayList) coordinatorLayout.f6665g;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view instanceof FloatingActionButton) {
                return (FloatingActionButton) view;
            }
        }
        return null;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        y3.b.h(this.f25993p0, colorStateList);
    }

    public void setCradleVerticalOffset(float f16) {
        if (f16 != getCradleVerticalOffset()) {
            this.f25999x0.f26018d = f16;
            this.f25993p0.invalidateSelf();
        }
    }

    public void setFabAlignmentMode(int i16) {
        if (this.f25995q1 != i16) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.c(this)) {
                Animator animator = this.f25992l1;
                if (animator != null) {
                    animator.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f25997s1) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f25999x0.f26019e, t(i16));
                    valueAnimatorOfFloat.addUpdateListener(new b(this));
                    valueAnimatorOfFloat.setDuration(300L);
                    arrayList.add(valueAnimatorOfFloat);
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(s(), "translationX", t(i16));
                objectAnimatorOfFloat.setDuration(300L);
                arrayList.add(objectAnimatorOfFloat);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                this.f25992l1 = animatorSet;
                animatorSet.addListener(new a(this));
                this.f25992l1.start();
            }
        }
        w(i16, this.f25997s1);
        this.f25995q1 = i16;
    }

    public void setFabCradleMargin(float f16) {
        if (f16 != getFabCradleMargin()) {
            this.f25999x0.f26016b = f16;
            this.f25993p0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f16) {
        if (f16 != getFabCradleRoundedCornerRadius()) {
            this.f25999x0.f26015a = f16;
            this.f25993p0.invalidateSelf();
        }
    }

    public void setFabDiameter(int i16) {
        float f16 = i16;
        i iVar = this.f25999x0;
        if (f16 != iVar.f26017c) {
            iVar.f26017c = f16;
            this.f25993p0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z16) {
        this.f25996r1 = z16;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public final int t(int i16) {
        WeakHashMap weakHashMap = o1.f235921a;
        boolean z16 = y0.d(this) == 1;
        if (i16 == 1) {
            return ((getMeasuredWidth() / 2) - this.W) * (z16 ? -1 : 1);
        }
        return 0;
    }

    public final float u(boolean z16) {
        FloatingActionButton floatingActionButtonS = s();
        if (floatingActionButtonS == null) {
            return 0.0f;
        }
        Rect rect = new Rect();
        floatingActionButtonS.e(rect);
        float fHeight = rect.height();
        if (fHeight == 0.0f) {
            fHeight = floatingActionButtonS.getMeasuredHeight();
        }
        float height = floatingActionButtonS.getHeight() - rect.bottom;
        float height2 = floatingActionButtonS.getHeight() - rect.height();
        float f16 = (-getCradleVerticalOffset()) + (fHeight / 2.0f) + height;
        float paddingBottom = height2 - floatingActionButtonS.getPaddingBottom();
        float f17 = -getMeasuredHeight();
        if (!z16) {
            f16 = paddingBottom;
        }
        return f17 + f16;
    }

    public final boolean v() {
        FloatingActionButton floatingActionButtonS = s();
        return floatingActionButtonS != null && floatingActionButtonS.h();
    }

    public final void w(int i16, boolean z16) {
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.c(this)) {
            Animator animator = this.f25994p1;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (!v()) {
                i16 = 0;
                z16 = false;
            }
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
                if ((this.f25997s1 || (z16 && v())) && (this.f25995q1 == 1 || i16 == 1)) {
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                    objectAnimatorOfFloat2.addListener(new d(this, actionMenuView, i16, z16));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(150L);
                    animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                    arrayList.add(animatorSet);
                } else if (actionMenuView.getAlpha() < 1.0f) {
                    arrayList.add(objectAnimatorOfFloat);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            this.f25994p1 = animatorSet2;
            animatorSet2.addListener(new c(this));
            this.f25994p1.start();
        }
    }

    public final void x() {
        this.f25999x0.f26019e = getFabTranslationX();
        FloatingActionButton floatingActionButtonS = s();
        float f16 = (this.f25997s1 && v()) ? 1.0f : 0.0f;
        ba.c cVar = this.f25993p0;
        cVar.f13672o = f16;
        cVar.invalidateSelf();
        if (floatingActionButtonS != null) {
            floatingActionButtonS.setTranslationY(getFabTranslationY());
            floatingActionButtonS.setTranslationX(getFabTranslationX());
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            actionMenuView.setAlpha(1.0f);
            if (v()) {
                y(actionMenuView, this.f25995q1, this.f25997s1);
            } else {
                y(actionMenuView, 0, false);
            }
        }
    }

    public final void y(ActionMenuView actionMenuView, int i16, boolean z16) {
        WeakHashMap weakHashMap = o1.f235921a;
        boolean z17 = y0.d(this) == 1;
        int iMax = 0;
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            View childAt = getChildAt(i17);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).f4922a & 8388615) == 8388611) {
                iMax = Math.max(iMax, z17 ? childAt.getLeft() : childAt.getRight());
            }
        }
        actionMenuView.setTranslationX((i16 == 1 && z16) ? iMax - (z17 ? actionMenuView.getRight() : actionMenuView.getLeft()) : 0.0f);
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: g, reason: collision with root package name */
        public final Rect f26001g;

        public Behavior() {
            this.f26001g = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean f(CoordinatorLayout coordinatorLayout, View view, int i16) {
            Animator animator;
            Animator animator2;
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            int i17 = BottomAppBar.f25991u1;
            FloatingActionButton floatingActionButtonS = bottomAppBar.s();
            if (floatingActionButtonS != null) {
                ((androidx.coordinatorlayout.widget.c) floatingActionButtonS.getLayoutParams()).f6684d = 17;
                AnimatorListenerAdapter animatorListenerAdapter = bottomAppBar.f25998t1;
                floatingActionButtonS.k(animatorListenerAdapter);
                floatingActionButtonS.l(animatorListenerAdapter);
                floatingActionButtonS.c(animatorListenerAdapter);
                floatingActionButtonS.d(animatorListenerAdapter);
                int measuredWidth = floatingActionButtonS.getMeasuredWidth();
                int measuredHeight = floatingActionButtonS.getMeasuredHeight();
                Rect rect = this.f26001g;
                rect.set(0, 0, measuredWidth, measuredHeight);
                floatingActionButtonS.i(rect);
                bottomAppBar.setFabDiameter(rect.height());
            }
            Animator animator3 = bottomAppBar.f26000y0;
            if (!((animator3 != null && animator3.isRunning()) || ((animator = bottomAppBar.f25994p1) != null && animator.isRunning()) || ((animator2 = bottomAppBar.f25992l1) != null && animator2.isRunning()))) {
                bottomAppBar.x();
            }
            coordinatorLayout.t(bottomAppBar, i16);
            this.f25981d = bottomAppBar.getMeasuredHeight();
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean s(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i16, int i17) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.s(coordinatorLayout, bottomAppBar, view2, view3, i16, i17);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        public void x(View view) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            super.x(bottomAppBar);
            int i16 = BottomAppBar.f25991u1;
            FloatingActionButton floatingActionButtonS = bottomAppBar.s();
            if (floatingActionButtonS != null) {
                Rect rect = this.f26001g;
                floatingActionButtonS.e(rect);
                float measuredHeight = floatingActionButtonS.getMeasuredHeight() - rect.height();
                floatingActionButtonS.clearAnimation();
                floatingActionButtonS.animate().translationY((-floatingActionButtonS.getPaddingBottom()) + measuredHeight).setInterpolator(m9.a.f303590c).setDuration(175L);
            }
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        public void y(View view) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            super.y(bottomAppBar);
            int i16 = BottomAppBar.f25991u1;
            FloatingActionButton floatingActionButtonS = bottomAppBar.s();
            if (floatingActionButtonS != null) {
                floatingActionButtonS.clearAnimation();
                floatingActionButtonS.animate().translationY(bottomAppBar.getFabTranslationY()).setInterpolator(m9.a.f303591d).setDuration(225L);
            }
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f26001g = new Rect();
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f25997s1 = true;
        this.f25998t1 = new g(this);
        TypedArray typedArrayD = d0.d(context, attributeSet, l9.a.f296753c, i16, R.style.v_, new int[0]);
        ColorStateList colorStateListA = y9.a.a(context, typedArrayD, 0);
        float dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(2, 0);
        float dimensionPixelOffset2 = typedArrayD.getDimensionPixelOffset(3, 0);
        float dimensionPixelOffset3 = typedArrayD.getDimensionPixelOffset(4, 0);
        this.f25995q1 = typedArrayD.getInt(1, 0);
        this.f25996r1 = typedArrayD.getBoolean(5, false);
        typedArrayD.recycle();
        this.W = getResources().getDimensionPixelOffset(R.dimen.a66);
        i iVar = new i(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f25999x0 = iVar;
        ba.h hVar = new ba.h();
        hVar.f13698a = iVar;
        ba.c cVar = new ba.c(hVar);
        this.f25993p0 = cVar;
        cVar.f13671n = true;
        cVar.invalidateSelf();
        cVar.f13678u = Paint.Style.FILL;
        cVar.invalidateSelf();
        y3.b.h(cVar, colorStateListA);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.q(this, cVar);
    }
}
