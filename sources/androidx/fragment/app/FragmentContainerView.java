package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class FragmentContainerView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f6882d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f6883e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6884f;

    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(View view) {
        ArrayList arrayList = this.f6883e;
        if (arrayList == null || !arrayList.contains(view)) {
            return;
        }
        if (this.f6882d == null) {
            this.f6882d = new ArrayList();
        }
        this.f6882d.add(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (FragmentManager.getViewFragment(view) != null) {
            super.addView(view, i16, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i16, ViewGroup.LayoutParams layoutParams, boolean z16) {
        if (FragmentManager.getViewFragment(view) != null) {
            return super.addViewInLayout(view, i16, layoutParams, z16);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f6884f && this.f6882d != null) {
            for (int i16 = 0; i16 < this.f6882d.size(); i16++) {
                super.drawChild(canvas, (View) this.f6882d.get(i16), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j16) {
        ArrayList arrayList;
        if (!this.f6884f || (arrayList = this.f6882d) == null || arrayList.size() <= 0 || !this.f6882d.contains(view)) {
            return super.drawChild(canvas, view, j16);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        ArrayList arrayList = this.f6883e;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList arrayList2 = this.f6882d;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.f6884f = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            getChildAt(i16).dispatchApplyWindowInsets(new WindowInsets(windowInsets));
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            a(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z16) {
        if (z16) {
            a(view);
        }
        super.removeDetachedView(view, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i16) {
        a(getChildAt(i16));
        super.removeViewAt(i16);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i16, int i17) {
        for (int i18 = i16; i18 < i16 + i17; i18++) {
            a(getChildAt(i18));
        }
        super.removeViews(i16, i17);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i16, int i17) {
        for (int i18 = i16; i18 < i16 + i17; i18++) {
            a(getChildAt(i18));
        }
        super.removeViewsInLayout(i16, i17);
    }

    public void setDrawDisappearingViewsLast(boolean z16) {
        this.f6884f = z16;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.f6883e == null) {
                this.f6883e = new ArrayList();
            }
            this.f6883e.add(view);
        }
        super.startViewTransition(view);
    }

    public FragmentContainerView(Context context, AttributeSet attributeSet, int i16) {
        String str;
        super(context, attributeSet, i16);
        this.f6884f = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o4.a.f316450b);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + "\"");
        }
    }

    public FragmentContainerView(Context context, AttributeSet attributeSet, FragmentManager fragmentManager) {
        super(context, attributeSet);
        this.f6884f = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o4.a.f316450b);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id6 = getId();
        Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(id6);
        if (classAttribute != null && fragmentFindFragmentById == null) {
            if (id6 <= 0) {
                throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + (string != null ? " with tag ".concat(string) : ""));
            }
            Fragment fragmentA = fragmentManager.getFragmentFactory().a(context.getClassLoader(), classAttribute);
            fragmentA.onInflate(context, attributeSet, (Bundle) null);
            i2 i2VarBeginTransaction = fragmentManager.beginTransaction();
            i2VarBeginTransaction.f7035p = true;
            fragmentA.mContainer = this;
            i2VarBeginTransaction.h(getId(), fragmentA, string, 1);
            i2VarBeginTransaction.g();
        }
        fragmentManager.onContainerAvailable(this);
    }
}
