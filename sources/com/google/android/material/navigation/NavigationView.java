package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.q2;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import g4.d1;
import g4.o1;
import g4.v2;
import g4.x0;
import java.util.WeakHashMap;
import k0.j;
import u3.e;
import v9.d0;
import v9.h;
import v9.l;
import v9.u;
import x9.b;

/* loaded from: classes12.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f26155n = {R.attr.state_checked};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f26156o = {-16842910};

    /* renamed from: g, reason: collision with root package name */
    public final h f26157g;

    /* renamed from: h, reason: collision with root package name */
    public final u f26158h;

    /* renamed from: i, reason: collision with root package name */
    public final int f26159i;

    /* renamed from: m, reason: collision with root package name */
    public MenuInflater f26160m;

    /* loaded from: classes11.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        public Bundle f26161f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f26161f = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeBundle(this.f26161f);
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.attr.f35192hi);
    }

    private MenuInflater getMenuInflater() {
        if (this.f26160m == null) {
            this.f26160m = new j(getContext());
        }
        return this.f26160m;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    public void a(v2 v2Var) {
        u uVar = this.f26158h;
        uVar.getClass();
        int iE = v2Var.e();
        if (uVar.f380331t != iE) {
            uVar.f380331t = iE;
            if (uVar.f380319e.getChildCount() == 0) {
                NavigationMenuView navigationMenuView = uVar.f380318d;
                navigationMenuView.setPadding(0, uVar.f380331t, 0, navigationMenuView.getPaddingBottom());
            }
        }
        o1.b(uVar.f380319e, v2Var);
    }

    public final ColorStateList b(int i16) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i16, typedValue, true)) {
            return null;
        }
        Context context = getContext();
        int i17 = typedValue.resourceId;
        Object obj = h0.a.f257187a;
        ColorStateList colorStateList = context.getColorStateList(i17);
        if (!getContext().getTheme().resolveAttribute(com.tencent.mm.R.attr.f35020cq, typedValue, true)) {
            return null;
        }
        int i18 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = f26156o;
        return new ColorStateList(new int[][]{iArr, f26155n, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i18, defaultColor});
    }

    public MenuItem getCheckedItem() {
        return this.f26158h.f380322h.f380311e;
    }

    public int getHeaderCount() {
        return this.f26158h.f380319e.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.f26158h.f380328q;
    }

    public int getItemHorizontalPadding() {
        return this.f26158h.f380329r;
    }

    public int getItemIconPadding() {
        return this.f26158h.f380330s;
    }

    public ColorStateList getItemIconTintList() {
        return this.f26158h.f380327p;
    }

    public ColorStateList getItemTextColor() {
        return this.f26158h.f380326o;
    }

    public Menu getMenu() {
        return this.f26157g;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int mode = View.MeasureSpec.getMode(i16);
        int i18 = this.f26159i;
        if (mode == Integer.MIN_VALUE) {
            i16 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i16), i18), 1073741824);
        } else if (mode == 0) {
            i16 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        this.f26157g.t(savedState.f26161f);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f26161f = bundle;
        this.f26157g.v(bundle);
        return savedState;
    }

    public void setCheckedItem(int i16) {
        MenuItem menuItemFindItem = this.f26157g.findItem(i16);
        if (menuItemFindItem != null) {
            this.f26158h.f380322h.w((l0.u) menuItemFindItem);
        }
    }

    public void setItemBackground(Drawable drawable) {
        u uVar = this.f26158h;
        uVar.f380328q = drawable;
        uVar.e(false);
    }

    public void setItemBackgroundResource(int i16) {
        Context context = getContext();
        Object obj = u3.j.f369215a;
        setItemBackground(e.b(context, i16));
    }

    public void setItemHorizontalPadding(int i16) {
        u uVar = this.f26158h;
        uVar.f380329r = i16;
        uVar.e(false);
    }

    public void setItemHorizontalPaddingResource(int i16) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i16);
        u uVar = this.f26158h;
        uVar.f380329r = dimensionPixelSize;
        uVar.e(false);
    }

    public void setItemIconPadding(int i16) {
        u uVar = this.f26158h;
        uVar.f380330s = i16;
        uVar.e(false);
    }

    public void setItemIconPaddingResource(int i16) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i16);
        u uVar = this.f26158h;
        uVar.f380330s = dimensionPixelSize;
        uVar.e(false);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        u uVar = this.f26158h;
        uVar.f380327p = colorStateList;
        uVar.e(false);
    }

    public void setItemTextAppearance(int i16) {
        u uVar = this.f26158h;
        uVar.f380324m = i16;
        uVar.f380325n = true;
        uVar.e(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        u uVar = this.f26158h;
        uVar.f380326o = colorStateList;
        uVar.e(false);
    }

    public void setNavigationItemSelectedListener(b bVar) {
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i16) {
        int i17;
        boolean z16;
        super(context, attributeSet, i16);
        u uVar = new u();
        this.f26158h = uVar;
        h hVar = new h(context);
        this.f26157g = hVar;
        int[] iArr = l9.a.f296766p;
        d0.a(context, attributeSet, i16, com.tencent.mm.R.style.f50272v6);
        d0.b(context, attributeSet, iArr, i16, com.tencent.mm.R.style.f50272v6, new int[0]);
        q2 q2Var = new q2(context, context.obtainStyledAttributes(attributeSet, iArr, i16, com.tencent.mm.R.style.f50272v6));
        Drawable drawableE = q2Var.e(0);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.q(this, drawableE);
        if (q2Var.k(3)) {
            d1.s(this, q2Var.d(3, 0));
        }
        setFitsSystemWindows(q2Var.a(1, false));
        this.f26159i = q2Var.d(2, 0);
        ColorStateList colorStateListB = q2Var.k(8) ? q2Var.b(8) : b(R.attr.textColorSecondary);
        if (q2Var.k(9)) {
            i17 = q2Var.i(9, 0);
            z16 = true;
        } else {
            i17 = 0;
            z16 = false;
        }
        ColorStateList colorStateListB2 = q2Var.k(10) ? q2Var.b(10) : null;
        if (!z16 && colorStateListB2 == null) {
            colorStateListB2 = b(R.attr.textColorPrimary);
        }
        Drawable drawableE2 = q2Var.e(5);
        if (q2Var.k(6)) {
            uVar.f380329r = q2Var.d(6, 0);
            uVar.e(false);
        }
        int iD = q2Var.d(7, 0);
        hVar.f294949h = new x9.a(this);
        uVar.f380321g = 1;
        uVar.b(context, hVar);
        uVar.f380327p = colorStateListB;
        uVar.e(false);
        if (z16) {
            uVar.f380324m = i17;
            uVar.f380325n = true;
            uVar.e(false);
        }
        uVar.f380326o = colorStateListB2;
        uVar.e(false);
        uVar.f380328q = drawableE2;
        uVar.e(false);
        uVar.f380330s = iD;
        uVar.e(false);
        hVar.b(uVar, hVar.f294945d);
        if (uVar.f380318d == null) {
            uVar.f380318d = (NavigationMenuView) uVar.f380323i.inflate(com.tencent.mm.R.layout.f44806a40, (ViewGroup) this, false);
            if (uVar.f380322h == null) {
                uVar.f380322h = new l(uVar);
            }
            uVar.f380319e = (LinearLayout) uVar.f380323i.inflate(com.tencent.mm.R.layout.a3x, (ViewGroup) uVar.f380318d, false);
            uVar.f380318d.setAdapter(uVar.f380322h);
        }
        addView(uVar.f380318d);
        if (q2Var.k(11)) {
            int i18 = q2Var.i(11, 0);
            l lVar = uVar.f380322h;
            if (lVar != null) {
                lVar.f380312f = true;
            }
            getMenuInflater().inflate(i18, hVar);
            l lVar2 = uVar.f380322h;
            if (lVar2 != null) {
                lVar2.f380312f = false;
            }
            uVar.e(false);
        }
        if (q2Var.k(4)) {
            uVar.f380319e.addView(uVar.f380323i.inflate(q2Var.i(4, 0), (ViewGroup) uVar.f380319e, false));
            NavigationMenuView navigationMenuView = uVar.f380318d;
            navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
        }
        q2Var.m();
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f26157g.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f26158h.f380322h.w((l0.u) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
