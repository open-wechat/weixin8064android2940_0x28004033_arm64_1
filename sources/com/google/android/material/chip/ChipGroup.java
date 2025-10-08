package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.FlowLayout;
import com.tencent.mm.R;
import l9.a;
import r9.h;
import r9.i;
import r9.j;
import v9.d0;

/* loaded from: classes12.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: g, reason: collision with root package name */
    public int f26110g;

    /* renamed from: h, reason: collision with root package name */
    public int f26111h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f26112i;

    /* renamed from: m, reason: collision with root package name */
    public final h f26113m;

    /* renamed from: n, reason: collision with root package name */
    public final j f26114n;

    /* renamed from: o, reason: collision with root package name */
    public int f26115o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f26116p;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f34994c0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i16) {
        this.f26115o = i16;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i17 = this.f26115o;
                if (i17 != -1 && this.f26112i) {
                    b(i17, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i16, layoutParams);
    }

    public final void b(int i16, boolean z16) {
        View viewFindViewById = findViewById(i16);
        if (viewFindViewById instanceof Chip) {
            this.f26116p = true;
            ((Chip) viewFindViewById).setChecked(z16);
            this.f26116p = false;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        if (this.f26112i) {
            return this.f26115o;
        }
        return -1;
    }

    public int getChipSpacingHorizontal() {
        return this.f26110g;
    }

    public int getChipSpacingVertical() {
        return this.f26111h;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i16 = this.f26115o;
        if (i16 != -1) {
            b(i16, true);
            setCheckedId(this.f26115o);
        }
    }

    public void setChipSpacing(int i16) {
        setChipSpacingHorizontal(i16);
        setChipSpacingVertical(i16);
    }

    public void setChipSpacingHorizontal(int i16) {
        if (this.f26110g != i16) {
            this.f26110g = i16;
            setItemSpacing(i16);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i16) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i16));
    }

    public void setChipSpacingResource(int i16) {
        setChipSpacing(getResources().getDimensionPixelOffset(i16));
    }

    public void setChipSpacingVertical(int i16) {
        if (this.f26111h != i16) {
            this.f26111h = i16;
            setLineSpacing(i16);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i16) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i16));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i16) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    public void setOnCheckedChangeListener(i iVar) {
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f26114n.f343443d = onHierarchyChangeListener;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i16) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i16) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(int i16) {
        setSingleLine(getResources().getBoolean(i16));
    }

    public void setSingleSelection(boolean z16) {
        if (this.f26112i != z16) {
            this.f26112i = z16;
            this.f26116p = true;
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                View childAt = getChildAt(i16);
                if (childAt instanceof Chip) {
                    ((Chip) childAt).setChecked(false);
                }
            }
            this.f26116p = false;
            setCheckedId(-1);
        }
    }

    public ChipGroup(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f26113m = new h(this, null);
        j jVar = new j(this, null);
        this.f26114n = jVar;
        this.f26115o = -1;
        this.f26116p = false;
        TypedArray typedArrayD = d0.d(context, attributeSet, a.f296757g, i16, R.style.f50279vd, new int[0]);
        int dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(typedArrayD.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayD.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(typedArrayD.getBoolean(4, false));
        setSingleSelection(typedArrayD.getBoolean(5, false));
        int resourceId = typedArrayD.getResourceId(0, -1);
        if (resourceId != -1) {
            this.f26115o = resourceId;
        }
        typedArrayD.recycle();
        super.setOnHierarchyChangeListener(jVar);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setSingleSelection(int i16) {
        setSingleSelection(getResources().getBoolean(i16));
    }
}
