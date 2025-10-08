package com.google.android.material.bottomnavigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionSet;
import g4.o1;
import g4.y0;
import java.util.WeakHashMap;
import l0.i0;
import l0.r;
import l0.u;
import v9.c0;

/* loaded from: classes12.dex */
public class BottomNavigationMenuView extends ViewGroup implements i0 {
    public static final int[] E = {R.attr.state_checked};
    public static final int[] F = {-16842910};
    public int A;
    public final int[] B;
    public d C;
    public r D;

    /* renamed from: d */
    public final TransitionSet f26033d;

    /* renamed from: e */
    public final int f26034e;

    /* renamed from: f */
    public final int f26035f;

    /* renamed from: g */
    public final int f26036g;

    /* renamed from: h */
    public final int f26037h;

    /* renamed from: i */
    public final int f26038i;

    /* renamed from: m */
    public final View.OnClickListener f26039m;

    /* renamed from: n */
    public final f4.e f26040n;

    /* renamed from: o */
    public boolean f26041o;

    /* renamed from: p */
    public int f26042p;

    /* renamed from: q */
    public BottomNavigationItemView[] f26043q;

    /* renamed from: r */
    public int f26044r;

    /* renamed from: s */
    public int f26045s;

    /* renamed from: t */
    public ColorStateList f26046t;

    /* renamed from: u */
    public int f26047u;

    /* renamed from: v */
    public ColorStateList f26048v;

    /* renamed from: w */
    public final ColorStateList f26049w;

    /* renamed from: x */
    public int f26050x;

    /* renamed from: y */
    public int f26051y;

    /* renamed from: z */
    public Drawable f26052z;

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26040n = new f4.g(5);
        this.f26044r = 0;
        this.f26045s = 0;
        Resources resources = getResources();
        this.f26034e = resources.getDimensionPixelSize(com.tencent.mm.R.dimen.t6);
        this.f26035f = resources.getDimensionPixelSize(com.tencent.mm.R.dimen.t7);
        this.f26036g = resources.getDimensionPixelSize(com.tencent.mm.R.dimen.t0);
        this.f26037h = resources.getDimensionPixelSize(com.tencent.mm.R.dimen.t1);
        this.f26038i = resources.getDimensionPixelSize(com.tencent.mm.R.dimen.t4);
        this.f26049w = b(R.attr.textColorSecondary);
        AutoTransition autoTransition = new AutoTransition();
        this.f26033d = autoTransition;
        autoTransition.b0(0);
        autoTransition.Z(115L);
        autoTransition.a0(new r4.b());
        autoTransition.Y(new c0());
        this.f26039m = new b(this);
        this.B = new int[5];
    }

    private BottomNavigationItemView getNewItem() {
        BottomNavigationItemView bottomNavigationItemView = (BottomNavigationItemView) ((f4.g) this.f26040n).a();
        return bottomNavigationItemView == null ? new BottomNavigationItemView(getContext(), null) : bottomNavigationItemView;
    }

    public void a() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                if (bottomNavigationItemView != null) {
                    ((f4.g) this.f26040n).b(bottomNavigationItemView);
                }
            }
        }
        if (this.D.size() == 0) {
            this.f26044r = 0;
            this.f26045s = 0;
            this.f26043q = null;
            return;
        }
        this.f26043q = new BottomNavigationItemView[this.D.size()];
        int i16 = this.f26042p;
        boolean z16 = i16 != -1 ? i16 == 0 : this.D.l().size() > 3;
        for (int i17 = 0; i17 < this.D.size(); i17++) {
            this.C.f26062e = true;
            this.D.getItem(i17).setCheckable(true);
            this.C.f26062e = false;
            BottomNavigationItemView newItem = getNewItem();
            this.f26043q[i17] = newItem;
            newItem.setIconTintList(this.f26046t);
            newItem.setIconSize(this.f26047u);
            newItem.setTextColor(this.f26049w);
            newItem.setTextAppearanceInactive(this.f26050x);
            newItem.setTextAppearanceActive(this.f26051y);
            newItem.setTextColor(this.f26048v);
            Drawable drawable = this.f26052z;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.A);
            }
            newItem.setShifting(z16);
            newItem.setLabelVisibilityMode(this.f26042p);
            newItem.b((u) this.D.getItem(i17), 0);
            newItem.setItemPosition(i17);
            newItem.setOnClickListener(this.f26039m);
            addView(newItem);
        }
        int iMin = Math.min(this.D.size() - 1, this.f26045s);
        this.f26045s = iMin;
        this.D.getItem(iMin).setChecked(true);
    }

    public ColorStateList b(int i16) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i16, typedValue, true)) {
            return null;
        }
        Context context = getContext();
        int i17 = typedValue.resourceId;
        Object obj = h0.a.f257187a;
        ColorStateList colorStateList = context.getColorStateList(i17);
        if (!getContext().getTheme().resolveAttribute(com.tencent.mm.R.attr.cq, typedValue, true)) {
            return null;
        }
        int i18 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = F;
        return new ColorStateList(new int[][]{iArr, E, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i18, defaultColor});
    }

    public ColorStateList getIconTintList() {
        return this.f26046t;
    }

    public Drawable getItemBackground() {
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        return (bottomNavigationItemViewArr == null || bottomNavigationItemViewArr.length <= 0) ? this.f26052z : bottomNavigationItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.A;
    }

    public int getItemIconSize() {
        return this.f26047u;
    }

    public int getItemTextAppearanceActive() {
        return this.f26051y;
    }

    public int getItemTextAppearanceInactive() {
        return this.f26050x;
    }

    public ColorStateList getItemTextColor() {
        return this.f26048v;
    }

    public int getLabelVisibilityMode() {
        return this.f26042p;
    }

    public int getSelectedItemId() {
        return this.f26044r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int childCount = getChildCount();
        int i26 = i18 - i16;
        int i27 = i19 - i17;
        int measuredWidth = 0;
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt = getChildAt(i28);
            if (childAt.getVisibility() != 8) {
                WeakHashMap weakHashMap = o1.f235921a;
                if (y0.d(this) == 1) {
                    int i29 = i26 - measuredWidth;
                    childAt.layout(i29 - childAt.getMeasuredWidth(), 0, i29, i27);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i27);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int size = View.MeasureSpec.getSize(i16);
        int size2 = this.D.l().size();
        int childCount = getChildCount();
        int i18 = this.f26038i;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
        int i19 = this.f26042p;
        boolean z16 = i19 != -1 ? i19 == 0 : size2 > 3;
        int i26 = this.f26036g;
        int[] iArr = this.B;
        if (z16 && this.f26041o) {
            View childAt = getChildAt(this.f26045s);
            int visibility = childAt.getVisibility();
            int iMax = this.f26037h;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i26, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i27 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.f26035f * i27), Math.min(iMax, i26));
            int i28 = size - iMin;
            int iMin2 = Math.min(i28 / (i27 != 0 ? i27 : 1), this.f26034e);
            int i29 = i28 - (i27 * iMin2);
            int i36 = 0;
            while (i36 < childCount) {
                if (getChildAt(i36).getVisibility() != 8) {
                    int i37 = i36 == this.f26045s ? iMin : iMin2;
                    iArr[i36] = i37;
                    if (i29 > 0) {
                        iArr[i36] = i37 + 1;
                        i29--;
                    }
                } else {
                    iArr[i36] = 0;
                }
                i36++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), i26);
            int i38 = size - (size2 * iMin3);
            for (int i39 = 0; i39 < childCount; i39++) {
                if (getChildAt(i39).getVisibility() != 8) {
                    iArr[i39] = iMin3;
                    if (i38 > 0) {
                        iArr[i39] = iMin3 + 1;
                        i38--;
                    }
                } else {
                    iArr[i39] = 0;
                }
            }
        }
        int measuredWidth = 0;
        for (int i46 = 0; i46 < childCount; i46++) {
            View childAt2 = getChildAt(i46);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(iArr[i46], 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), 0), View.resolveSizeAndState(i18, iMakeMeasureSpec, 0));
    }

    @Override // l0.i0
    public void r(r rVar) {
        this.D = rVar;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f26046t = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f26052z = drawable;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i16) {
        this.A = i16;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setItemBackground(i16);
            }
        }
    }

    public void setItemHorizontalTranslationEnabled(boolean z16) {
        this.f26041o = z16;
    }

    public void setItemIconSize(int i16) {
        this.f26047u = i16;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setIconSize(i16);
            }
        }
    }

    public void setItemTextAppearanceActive(int i16) {
        this.f26051y = i16;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceActive(i16);
                ColorStateList colorStateList = this.f26048v;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i16) {
        this.f26050x = i16;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextAppearanceInactive(i16);
                ColorStateList colorStateList = this.f26048v;
                if (colorStateList != null) {
                    bottomNavigationItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f26048v = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.f26043q;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                bottomNavigationItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i16) {
        this.f26042p = i16;
    }

    public void setPresenter(d dVar) {
        this.C = dVar;
    }
}
