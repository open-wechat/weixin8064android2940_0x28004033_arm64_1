package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public final SparseIntArray A;
    public t0 B;
    public final Rect C;

    /* renamed from: v */
    public boolean f7536v;

    /* renamed from: w */
    public int f7537w;

    /* renamed from: x */
    public int[] f7538x;

    /* renamed from: y */
    public View[] f7539y;

    /* renamed from: z */
    public final SparseIntArray f7540z;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f7536v = false;
        this.f7537w = -1;
        this.f7540z = new SparseIntArray();
        this.A = new SparseIntArray();
        this.B = new s0();
        this.C = new Rect();
        c0(RecyclerView.LayoutManager.getProperties(context, attributeSet, i16, i17).f7882b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View B(w2 w2Var, e3 e3Var, int i16, int i17, int i18) {
        r();
        int iK = this.f7545f.k();
        int iG = this.f7545f.g();
        int i19 = i17 > i16 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i16 != i17) {
            View childAt = getChildAt(i16);
            int position = getPosition(childAt);
            if (position >= 0 && position < i18 && Z(w2Var, e3Var, position) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).d()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f7545f.e(childAt) < iG && this.f7545f.b(childAt) >= iK) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i16 += i19;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:253:0x025b  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J(androidx.recyclerview.widget.w2 r19, androidx.recyclerview.widget.e3 r20, androidx.recyclerview.widget.j1 r21, androidx.recyclerview.widget.i1 r22) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.J(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3, androidx.recyclerview.widget.j1, androidx.recyclerview.widget.i1):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void K(w2 w2Var, e3 e3Var, h1 h1Var, int i16) {
        d0();
        if (e3Var.b() > 0 && !e3Var.f7703g) {
            boolean z16 = i16 == 1;
            int iZ = Z(w2Var, e3Var, h1Var.f7763b);
            if (z16) {
                while (iZ > 0) {
                    int i17 = h1Var.f7763b;
                    if (i17 <= 0) {
                        break;
                    }
                    int i18 = i17 - 1;
                    h1Var.f7763b = i18;
                    iZ = Z(w2Var, e3Var, i18);
                }
            } else {
                int iB = e3Var.b() - 1;
                int i19 = h1Var.f7763b;
                while (i19 < iB) {
                    int i26 = i19 + 1;
                    int iZ2 = Z(w2Var, e3Var, i26);
                    if (iZ2 <= iZ) {
                        break;
                    }
                    i19 = i26;
                    iZ = iZ2;
                }
                h1Var.f7763b = i19;
            }
        }
        View[] viewArr = this.f7539y;
        if (viewArr == null || viewArr.length != this.f7537w) {
            this.f7539y = new View[this.f7537w];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void S(boolean z16) {
        if (z16) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.S(false);
    }

    public final void W(int i16) {
        int i17;
        int[] iArr = this.f7538x;
        int i18 = this.f7537w;
        if (iArr == null || iArr.length != i18 + 1 || iArr[iArr.length - 1] != i16) {
            iArr = new int[i18 + 1];
        }
        int i19 = 0;
        iArr[0] = 0;
        int i26 = i16 / i18;
        int i27 = i16 % i18;
        int i28 = 0;
        for (int i29 = 1; i29 <= i18; i29++) {
            i19 += i27;
            if (i19 <= 0 || i18 - i19 >= i27) {
                i17 = i26;
            } else {
                i17 = i26 + 1;
                i19 -= i18;
            }
            i28 += i17;
            iArr[i29] = i28;
        }
        this.f7538x = iArr;
    }

    public int X(int i16, int i17) {
        if (this.f7543d != 1 || !I()) {
            int[] iArr = this.f7538x;
            return iArr[i17 + i16] - iArr[i16];
        }
        int[] iArr2 = this.f7538x;
        int i18 = this.f7537w;
        return iArr2[i18 - i16] - iArr2[(i18 - i16) - i17];
    }

    public final int Y(w2 w2Var, e3 e3Var, int i16) {
        if (!e3Var.f7703g) {
            return this.B.a(i16, this.f7537w);
        }
        int iD = w2Var.d(i16);
        if (iD == -1) {
            return 0;
        }
        return this.B.a(iD, this.f7537w);
    }

    public final int Z(w2 w2Var, e3 e3Var, int i16) {
        if (!e3Var.f7703g) {
            return this.B.b(i16, this.f7537w);
        }
        int i17 = this.A.get(i16, -1);
        if (i17 != -1) {
            return i17;
        }
        int iD = w2Var.d(i16);
        if (iD == -1) {
            return 0;
        }
        return this.B.b(iD, this.f7537w);
    }

    public final int a0(w2 w2Var, e3 e3Var, int i16) {
        if (!e3Var.f7703g) {
            return this.B.c(i16);
        }
        int i17 = this.f7540z.get(i16, -1);
        if (i17 != -1) {
            return i17;
        }
        int iD = w2Var.d(i16);
        if (iD == -1) {
            return 1;
        }
        return this.B.c(iD);
    }

    public final void b0(View view, int i16, boolean z16) {
        int childMeasureSpec;
        int childMeasureSpec2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f7598e;
        int i17 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i18 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int iX = X(layoutParams.f7541h, layoutParams.f7542i);
        if (this.f7543d == 1) {
            childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(iX, i16, i18, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(this.f7545f.l(), getHeightMode(), i17, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.LayoutManager.getChildMeasureSpec(iX, i16, i17, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int childMeasureSpec4 = RecyclerView.LayoutManager.getChildMeasureSpec(this.f7545f.l(), getWidthMode(), i18, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z16 ? shouldReMeasureChild(view, childMeasureSpec2, childMeasureSpec, layoutParams2) : shouldMeasureChild(view, childMeasureSpec2, childMeasureSpec, layoutParams2)) {
            view.measure(childMeasureSpec2, childMeasureSpec);
        }
    }

    public void c0(int i16) {
        if (i16 == this.f7537w) {
            return;
        }
        this.f7536v = true;
        if (i16 < 1) {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i16);
        }
        this.f7537w = i16;
        this.B.d();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void d0() {
        int height;
        int paddingTop;
        if (this.f7543d == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        W(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.f7543d == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getColumnCountForAccessibility(w2 w2Var, e3 e3Var) {
        if (this.f7543d == 1) {
            return this.f7537w;
        }
        if (e3Var.b() < 1) {
            return 0;
        }
        return Y(w2Var, e3Var, e3Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getRowCountForAccessibility(w2 w2Var, e3 e3Var) {
        if (this.f7543d == 0) {
            return this.f7537w;
        }
        if (e3Var.b() < 1) {
            return 0;
        }
        return Y(w2Var, e3Var, e3Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void m(e3 e3Var, j1 j1Var, p2 p2Var) {
        int iC = this.f7537w;
        for (int i16 = 0; i16 < this.f7537w; i16++) {
            int i17 = j1Var.f7785d;
            if (!(i17 >= 0 && i17 < e3Var.b()) || iC <= 0) {
                return;
            }
            int i18 = j1Var.f7785d;
            ((p0) p2Var).a(i18, Math.max(0, j1Var.f7788g));
            iC -= this.B.c(i18);
            j1Var.f7785d += j1Var.f7786e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x00d6, code lost:
    
        if (r13 == (r2 > r15)) goto L147;
     */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.w2 r26, androidx.recyclerview.widget.e3 r27) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfoForItem(w2 w2Var, e3 e3Var, View view, h4.l lVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, lVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int iY = Y(w2Var, e3Var, layoutParams2.b());
        if (this.f7543d == 0) {
            int i16 = layoutParams2.f7541h;
            int i17 = layoutParams2.f7542i;
            int i18 = this.f7537w;
            lVar.o(h4.k.a(i16, i17, iY, 1, i18 > 1 && i17 == i18, false));
            return;
        }
        int i19 = layoutParams2.f7541h;
        int i26 = layoutParams2.f7542i;
        int i27 = this.f7537w;
        lVar.o(h4.k.a(iY, 1, i19, i26, i27 > 1 && i26 == i27, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i16, int i17) {
        this.B.d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.B.d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i16, int i17, int i18) {
        this.B.d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i16, int i17) {
        this.B.d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17, Object obj) {
        this.B.d();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        boolean z16 = e3Var.f7703g;
        SparseIntArray sparseIntArray = this.A;
        SparseIntArray sparseIntArray2 = this.f7540z;
        if (z16) {
            int childCount = getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i16).getLayoutParams();
                int iB = layoutParams.b();
                sparseIntArray2.put(iB, layoutParams.f7542i);
                sparseIntArray.put(iB, layoutParams.f7541h);
            }
        }
        super.onLayoutChildren(w2Var, e3Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
        this.f7536v = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        d0();
        View[] viewArr = this.f7539y;
        if (viewArr == null || viewArr.length != this.f7537w) {
            this.f7539y = new View[this.f7537w];
        }
        return super.scrollHorizontallyBy(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        d0();
        View[] viewArr = this.f7539y;
        if (viewArr == null || viewArr.length != this.f7537w) {
            this.f7539y = new View[this.f7537w];
        }
        return super.scrollVerticallyBy(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i16, int i17) {
        int iChooseSize;
        int iChooseSize2;
        if (this.f7538x == null) {
            super.setMeasuredDimension(rect, i16, i17);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f7543d == 1) {
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i17, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f7538x;
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i16, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i16, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f7538x;
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i17, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.f7554r == null && !this.f7536v;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: h */
        public int f7541h;

        /* renamed from: i */
        public int f7542i;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7541h = -1;
            this.f7542i = 0;
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f7541h = -1;
            this.f7542i = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7541h = -1;
            this.f7542i = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7541h = -1;
            this.f7542i = 0;
        }
    }

    public GridLayoutManager(Context context, int i16) {
        super(context);
        this.f7536v = false;
        this.f7537w = -1;
        this.f7540z = new SparseIntArray();
        this.A = new SparseIntArray();
        this.B = new s0();
        this.C = new Rect();
        c0(i16);
    }

    public GridLayoutManager(Context context, int i16, int i17, boolean z16) {
        super(context, i17, z16);
        this.f7536v = false;
        this.f7537w = -1;
        this.f7540z = new SparseIntArray();
        this.A = new SparseIntArray();
        this.B = new s0();
        this.C = new Rect();
        c0(i16);
    }
}
