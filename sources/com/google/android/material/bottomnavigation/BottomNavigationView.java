package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.widget.q2;
import androidx.customview.view.AbsSavedState;
import com.tencent.mm.R;
import g4.d1;
import g4.o1;
import java.util.WeakHashMap;
import k0.j;
import l0.r;
import v9.d0;

/* loaded from: classes12.dex */
public class BottomNavigationView extends FrameLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f26054h = 0;

    /* renamed from: d, reason: collision with root package name */
    public final r f26055d;

    /* renamed from: e, reason: collision with root package name */
    public final BottomNavigationMenuView f26056e;

    /* renamed from: f, reason: collision with root package name */
    public final d f26057f;

    /* renamed from: g, reason: collision with root package name */
    public MenuInflater f26058g;

    /* loaded from: classes11.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new h();

        /* renamed from: f, reason: collision with root package name */
        public Bundle f26059f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f26059f = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeBundle(this.f26059f);
        }
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f34959b4);
    }

    private MenuInflater getMenuInflater() {
        if (this.f26058g == null) {
            this.f26058g = new j(getContext());
        }
        return this.f26058g;
    }

    public Drawable getItemBackground() {
        return this.f26056e.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f26056e.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f26056e.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f26056e.getIconTintList();
    }

    public int getItemTextAppearanceActive() {
        return this.f26056e.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f26056e.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f26056e.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f26056e.getLabelVisibilityMode();
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return this.f26055d;
    }

    public int getSelectedItemId() {
        return this.f26056e.getSelectedItemId();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        this.f26055d.t(savedState.f26059f);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f26059f = bundle;
        this.f26055d.v(bundle);
        return savedState;
    }

    public void setItemBackground(Drawable drawable) {
        this.f26056e.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i16) {
        this.f26056e.setItemBackgroundRes(i16);
    }

    public void setItemHorizontalTranslationEnabled(boolean z16) {
        BottomNavigationMenuView bottomNavigationMenuView = this.f26056e;
        if (bottomNavigationMenuView.f26041o != z16) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z16);
            this.f26057f.e(false);
        }
    }

    public void setItemIconSize(int i16) {
        this.f26056e.setItemIconSize(i16);
    }

    public void setItemIconSizeRes(int i16) {
        setItemIconSize(getResources().getDimensionPixelSize(i16));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f26056e.setIconTintList(colorStateList);
    }

    public void setItemTextAppearanceActive(int i16) {
        this.f26056e.setItemTextAppearanceActive(i16);
    }

    public void setItemTextAppearanceInactive(int i16) {
        this.f26056e.setItemTextAppearanceInactive(i16);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f26056e.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i16) {
        BottomNavigationMenuView bottomNavigationMenuView = this.f26056e;
        if (bottomNavigationMenuView.getLabelVisibilityMode() != i16) {
            bottomNavigationMenuView.setLabelVisibilityMode(i16);
            this.f26057f.e(false);
        }
    }

    public void setOnNavigationItemReselectedListener(f fVar) {
    }

    public void setOnNavigationItemSelectedListener(g gVar) {
    }

    public void setSelectedItemId(int i16) {
        r rVar = this.f26055d;
        MenuItem menuItemFindItem = rVar.findItem(i16);
        if (menuItemFindItem == null || rVar.q(menuItemFindItem, this.f26057f, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        d dVar = new d();
        this.f26057f = dVar;
        a aVar = new a(context);
        this.f26055d = aVar;
        BottomNavigationMenuView bottomNavigationMenuView = new BottomNavigationMenuView(context, null);
        this.f26056e = bottomNavigationMenuView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        bottomNavigationMenuView.setLayoutParams(layoutParams);
        dVar.f26061d = bottomNavigationMenuView;
        dVar.f26063f = 1;
        bottomNavigationMenuView.setPresenter(dVar);
        aVar.b(dVar, aVar.f294945d);
        getContext();
        dVar.f26061d.D = aVar;
        int[] iArr = l9.a.f296754d;
        d0.a(context, attributeSet, i16, R.style.f50268v2);
        d0.b(context, attributeSet, iArr, i16, R.style.f50268v2, 6, 5);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i16, R.style.f50268v2);
        q2 q2Var = new q2(context, typedArrayObtainStyledAttributes);
        if (q2Var.k(4)) {
            bottomNavigationMenuView.setIconTintList(q2Var.b(4));
        } else {
            bottomNavigationMenuView.setIconTintList(bottomNavigationMenuView.b(android.R.attr.textColorSecondary));
        }
        setItemIconSize(q2Var.d(3, getResources().getDimensionPixelSize(R.dimen.f37089t5)));
        if (q2Var.k(6)) {
            setItemTextAppearanceInactive(q2Var.i(6, 0));
        }
        if (q2Var.k(5)) {
            setItemTextAppearanceActive(q2Var.i(5, 0));
        }
        if (q2Var.k(7)) {
            setItemTextColor(q2Var.b(7));
        }
        if (q2Var.k(0)) {
            float fD = q2Var.d(0, 0);
            WeakHashMap weakHashMap = o1.f235921a;
            d1.s(this, fD);
        }
        setLabelVisibilityMode(typedArrayObtainStyledAttributes.getInteger(8, -1));
        setItemHorizontalTranslationEnabled(q2Var.a(2, true));
        bottomNavigationMenuView.setItemBackgroundRes(q2Var.i(1, 0));
        if (q2Var.k(9)) {
            int i17 = q2Var.i(9, 0);
            dVar.f26062e = true;
            getMenuInflater().inflate(i17, aVar);
            dVar.f26062e = false;
            dVar.e(true);
        }
        q2Var.m();
        addView(bottomNavigationMenuView, layoutParams);
        aVar.f294949h = new e(this);
    }
}
