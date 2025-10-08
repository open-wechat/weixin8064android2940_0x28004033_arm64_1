package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes12.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public boolean f5253d;

    /* renamed from: e, reason: collision with root package name */
    public int f5254e;

    /* renamed from: f, reason: collision with root package name */
    public int f5255f;

    /* renamed from: g, reason: collision with root package name */
    public int f5256g;

    /* renamed from: h, reason: collision with root package name */
    public int f5257h;

    /* renamed from: i, reason: collision with root package name */
    public int f5258i;

    /* renamed from: m, reason: collision with root package name */
    public float f5259m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5260n;

    /* renamed from: o, reason: collision with root package name */
    public int[] f5261o;

    /* renamed from: p, reason: collision with root package name */
    public int[] f5262p;

    /* renamed from: q, reason: collision with root package name */
    public Drawable f5263q;

    /* renamed from: r, reason: collision with root package name */
    public int f5264r;

    /* renamed from: s, reason: collision with root package name */
    public int f5265s;

    /* renamed from: t, reason: collision with root package name */
    public int f5266t;

    /* renamed from: u, reason: collision with root package name */
    public int f5267u;

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void e(Canvas canvas, int i16) {
        this.f5263q.setBounds(getPaddingLeft() + this.f5267u, i16, (getWidth() - getPaddingRight()) - this.f5267u, this.f5265s + i16);
        this.f5263q.draw(canvas);
    }

    public void f(Canvas canvas, int i16) {
        this.f5263q.setBounds(i16, getPaddingTop() + this.f5267u, this.f5264r + i16, (getHeight() - getPaddingBottom()) - this.f5267u);
        this.f5263q.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        int i16 = this.f5256g;
        if (i16 == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i16 == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i16;
        if (this.f5254e < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i17 = this.f5254e;
        if (childCount <= i17) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i17);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f5254e == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f5255f;
        if (this.f5256g == 1 && (i16 = this.f5257h & 112) != 48) {
            if (i16 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f5258i) / 2;
            } else if (i16 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f5258i;
            }
        }
        return bottom + ((ViewGroup.MarginLayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f5254e;
    }

    public Drawable getDividerDrawable() {
        return this.f5263q;
    }

    public int getDividerPadding() {
        return this.f5267u;
    }

    public int getDividerWidth() {
        return this.f5264r;
    }

    public int getGravity() {
        return this.f5257h;
    }

    public int getOrientation() {
        return this.f5256g;
    }

    public int getShowDividers() {
        return this.f5266t;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f5259m;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public boolean j(int i16) {
        if (i16 == 0) {
            return (this.f5266t & 1) != 0;
        }
        if (i16 == getChildCount()) {
            return (this.f5266t & 4) != 0;
        }
        if ((this.f5266t & 2) == 0) {
            return false;
        }
        for (int i17 = i16 - 1; i17 >= 0; i17--) {
            if (getChildAt(i17).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int right;
        int left;
        int i16;
        if (this.f5263q == null) {
            return;
        }
        int i17 = 0;
        if (this.f5256g == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i17 < virtualChildCount) {
                View childAt = getChildAt(i17);
                if (childAt != null && childAt.getVisibility() != 8 && j(i17)) {
                    e(canvas, (childAt.getTop() - ((ViewGroup.MarginLayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin) - this.f5265s);
                }
                i17++;
            }
            if (j(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                e(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f5265s : childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) ((LayoutParams) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = h3.a(this);
        while (i17 < virtualChildCount2) {
            View childAt3 = getChildAt(i17);
            if (childAt3 != null && childAt3.getVisibility() != 8 && j(i17)) {
                LayoutParams layoutParams = (LayoutParams) childAt3.getLayoutParams();
                f(canvas, zA ? childAt3.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (childAt3.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f5264r);
            }
            i17++;
        }
        if (j(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                LayoutParams layoutParams2 = (LayoutParams) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    i16 = this.f5264r;
                    right = left - i16;
                } else {
                    right = childAt4.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i16 = this.f5264r;
                right = left - i16;
            }
            f(canvas, right);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(LinearLayoutCompat.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(LinearLayoutCompat.class.getName());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01aa  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:448:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 2270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.LinearLayoutCompat.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z16) {
        this.f5253d = z16;
    }

    public void setBaselineAlignedChildIndex(int i16) {
        if (i16 >= 0 && i16 < getChildCount()) {
            this.f5254e = i16;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f5263q) {
            return;
        }
        this.f5263q = drawable;
        if (drawable != null) {
            this.f5264r = drawable.getIntrinsicWidth();
            this.f5265s = drawable.getIntrinsicHeight();
        } else {
            this.f5264r = 0;
            this.f5265s = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i16) {
        this.f5267u = i16;
    }

    public void setGravity(int i16) {
        if (this.f5257h != i16) {
            if ((8388615 & i16) == 0) {
                i16 |= 8388611;
            }
            if ((i16 & 112) == 0) {
                i16 |= 48;
            }
            this.f5257h = i16;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i16) {
        int i17 = i16 & 8388615;
        int i18 = this.f5257h;
        if ((8388615 & i18) != i17) {
            this.f5257h = i17 | ((-8388616) & i18);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z16) {
        this.f5260n = z16;
    }

    public void setOrientation(int i16) {
        if (this.f5256g != i16) {
            this.f5256g = i16;
            requestLayout();
        }
    }

    public void setShowDividers(int i16) {
        if (i16 != this.f5266t) {
            requestLayout();
        }
        this.f5266t = i16;
    }

    public void setVerticalGravity(int i16) {
        int i17 = i16 & 112;
        int i18 = this.f5257h;
        if ((i18 & 112) != i17) {
            this.f5257h = i17 | (i18 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f16) {
        this.f5259m = Math.max(0.0f, f16);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i16) {
        int resourceId;
        super(context, attributeSet, i16);
        this.f5253d = true;
        this.f5254e = -1;
        this.f5255f = 0;
        this.f5257h = 8388659;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.f234468n, i16, 0);
        int i17 = typedArrayObtainStyledAttributes.getInt(1, -1);
        if (i17 >= 0) {
            setOrientation(i17);
        }
        int i18 = typedArrayObtainStyledAttributes.getInt(0, -1);
        if (i18 >= 0) {
            setGravity(i18);
        }
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        if (!z16) {
            setBaselineAligned(z16);
        }
        this.f5259m = typedArrayObtainStyledAttributes.getFloat(4, -1.0f);
        this.f5254e = typedArrayObtainStyledAttributes.getInt(3, -1);
        this.f5260n = typedArrayObtainStyledAttributes.getBoolean(7, false);
        setDividerDrawable((!typedArrayObtainStyledAttributes.hasValue(5) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(5) : h0.a.a(context, resourceId));
        this.f5266t = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.f5267u = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public float f5268a;

        /* renamed from: b, reason: collision with root package name */
        public int f5269b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5269b = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.f234469o);
            this.f5268a = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
            this.f5269b = typedArrayObtainStyledAttributes.getInt(0, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f5269b = -1;
            this.f5268a = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5269b = -1;
        }
    }
}
