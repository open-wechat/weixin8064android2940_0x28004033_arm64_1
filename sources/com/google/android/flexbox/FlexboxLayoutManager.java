package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.c3;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.l1;
import androidx.recyclerview.widget.q2;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.w2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements a, c3 {
    public static final Rect F = new Rect();
    public final Context B;
    public View C;

    /* renamed from: d, reason: collision with root package name */
    public int f25828d;

    /* renamed from: e, reason: collision with root package name */
    public int f25829e;

    /* renamed from: f, reason: collision with root package name */
    public int f25830f;

    /* renamed from: g, reason: collision with root package name */
    public int f25831g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f25833i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f25834m;

    /* renamed from: p, reason: collision with root package name */
    public w2 f25837p;

    /* renamed from: q, reason: collision with root package name */
    public e3 f25838q;

    /* renamed from: r, reason: collision with root package name */
    public k f25839r;

    /* renamed from: t, reason: collision with root package name */
    public t1 f25841t;

    /* renamed from: u, reason: collision with root package name */
    public t1 f25842u;

    /* renamed from: v, reason: collision with root package name */
    public SavedState f25843v;

    /* renamed from: h, reason: collision with root package name */
    public final int f25832h = -1;

    /* renamed from: n, reason: collision with root package name */
    public List f25835n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final f f25836o = new f(this);

    /* renamed from: s, reason: collision with root package name */
    public final i f25840s = new i(this, null);

    /* renamed from: w, reason: collision with root package name */
    public int f25844w = -1;

    /* renamed from: x, reason: collision with root package name */
    public int f25845x = Integer.MIN_VALUE;

    /* renamed from: y, reason: collision with root package name */
    public int f25846y = Integer.MIN_VALUE;

    /* renamed from: z, reason: collision with root package name */
    public int f25847z = Integer.MIN_VALUE;
    public final SparseArray A = new SparseArray();
    public int D = -1;
    public final d E = new d();

    public FlexboxLayoutManager(Context context, int i16, int i17) {
        E(i16);
        F(i17);
        D(4);
        this.B = context;
    }

    public static boolean isMeasurementUpToDate(int i16, int i17, int i18) {
        int mode = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i17);
        if (i18 > 0 && i16 != i18) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i16;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i16;
        }
        return true;
    }

    private boolean shouldMeasureChild(View view, int i16, int i17, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i16, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i17, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    public final int A(int i16) {
        int i17;
        if (getChildCount() == 0 || i16 == 0) {
            return 0;
        }
        p();
        boolean zL = l();
        View view = this.C;
        int width = zL ? view.getWidth() : view.getHeight();
        int width2 = zL ? getWidth() : getHeight();
        boolean z16 = getLayoutDirection() == 1;
        i iVar = this.f25840s;
        if (z16) {
            int iAbs = Math.abs(i16);
            if (i16 < 0) {
                return -Math.min((width2 + iVar.f25889d) - width, iAbs);
            }
            i17 = iVar.f25889d;
            if (i17 + i16 <= 0) {
                return i16;
            }
        } else {
            if (i16 > 0) {
                return Math.min((width2 - iVar.f25889d) - width, i16);
            }
            i17 = iVar.f25889d;
            if (i17 + i16 >= 0) {
                return i16;
            }
        }
        return -i17;
    }

    public final void B(w2 w2Var, k kVar) {
        int childCount;
        View childAt;
        int i16;
        int childCount2;
        int i17;
        View childAt2;
        int i18;
        if (kVar.f25903j) {
            int i19 = kVar.f25902i;
            int i26 = -1;
            f fVar = this.f25836o;
            if (i19 == -1) {
                if (kVar.f25899f < 0 || (childCount2 = getChildCount()) == 0 || (childAt2 = getChildAt(childCount2 - 1)) == null || (i18 = fVar.f25883c[getPosition(childAt2)]) == -1) {
                    return;
                }
                b bVar = (b) this.f25835n.get(i18);
                int i27 = i17;
                while (true) {
                    if (i27 < 0) {
                        break;
                    }
                    View childAt3 = getChildAt(i27);
                    if (childAt3 != null) {
                        int i28 = kVar.f25899f;
                        if (!(l() || !this.f25833i ? this.f25841t.e(childAt3) >= this.f25841t.f() - i28 : this.f25841t.b(childAt3) <= i28)) {
                            break;
                        }
                        if (bVar.f25873o != getPosition(childAt3)) {
                            continue;
                        } else if (i18 <= 0) {
                            childCount2 = i27;
                            break;
                        } else {
                            i18 += kVar.f25902i;
                            bVar = (b) this.f25835n.get(i18);
                            childCount2 = i27;
                        }
                    }
                    i27--;
                }
                while (i17 >= childCount2) {
                    removeAndRecycleViewAt(i17, w2Var);
                    i17--;
                }
                return;
            }
            if (kVar.f25899f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null || (i16 = fVar.f25883c[getPosition(childAt)]) == -1) {
                return;
            }
            b bVar2 = (b) this.f25835n.get(i16);
            int i29 = 0;
            while (true) {
                if (i29 >= childCount) {
                    break;
                }
                View childAt4 = getChildAt(i29);
                if (childAt4 != null) {
                    int i36 = kVar.f25899f;
                    if (!(l() || !this.f25833i ? this.f25841t.b(childAt4) <= i36 : this.f25841t.f() - this.f25841t.e(childAt4) <= i36)) {
                        break;
                    }
                    if (bVar2.f25874p != getPosition(childAt4)) {
                        continue;
                    } else if (i16 >= this.f25835n.size() - 1) {
                        i26 = i29;
                        break;
                    } else {
                        i16 += kVar.f25902i;
                        bVar2 = (b) this.f25835n.get(i16);
                        i26 = i29;
                    }
                }
                i29++;
            }
            while (i26 >= 0) {
                removeAndRecycleViewAt(i26, w2Var);
                i26--;
            }
        }
    }

    public final void C() {
        int heightMode = l() ? getHeightMode() : getWidthMode();
        this.f25839r.f25895b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    public void D(int i16) {
        int i17 = this.f25831g;
        if (i17 != i16) {
            if (i17 == 4 || i16 == 4) {
                removeAllViews();
                this.f25835n.clear();
                i iVar = this.f25840s;
                i.b(iVar);
                iVar.f25889d = 0;
            }
            this.f25831g = i16;
            requestLayout();
        }
    }

    public void E(int i16) {
        if (this.f25828d != i16) {
            removeAllViews();
            this.f25828d = i16;
            this.f25841t = null;
            this.f25842u = null;
            this.f25835n.clear();
            i iVar = this.f25840s;
            i.b(iVar);
            iVar.f25889d = 0;
            requestLayout();
        }
    }

    public void F(int i16) {
        if (i16 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i17 = this.f25829e;
        if (i17 != i16) {
            if (i17 == 0 || i16 == 0) {
                removeAllViews();
                this.f25835n.clear();
                i iVar = this.f25840s;
                i.b(iVar);
                iVar.f25889d = 0;
            }
            this.f25829e = i16;
            this.f25841t = null;
            this.f25842u = null;
            requestLayout();
        }
    }

    public final void G(int i16) {
        View viewV = v(getChildCount() - 1, -1, false);
        if (i16 >= (viewV != null ? getPosition(viewV) : -1)) {
            return;
        }
        int childCount = getChildCount();
        f fVar = this.f25836o;
        fVar.j(childCount);
        fVar.k(childCount);
        fVar.i(childCount);
        if (i16 >= fVar.f25883c.length) {
            return;
        }
        this.D = i16;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        this.f25844w = getPosition(childAt);
        if (l() || !this.f25833i) {
            this.f25845x = this.f25841t.e(childAt) - this.f25841t.k();
        } else {
            this.f25845x = this.f25841t.b(childAt) + this.f25841t.h();
        }
    }

    public final void H(i iVar, boolean z16, boolean z17) {
        int i16;
        if (z17) {
            C();
        } else {
            this.f25839r.f25895b = false;
        }
        if (l() || !this.f25833i) {
            this.f25839r.f25894a = this.f25841t.g() - iVar.f25888c;
        } else {
            this.f25839r.f25894a = iVar.f25888c - getPaddingRight();
        }
        k kVar = this.f25839r;
        kVar.f25897d = iVar.f25886a;
        kVar.f25901h = 1;
        kVar.f25902i = 1;
        kVar.f25898e = iVar.f25888c;
        kVar.f25899f = Integer.MIN_VALUE;
        kVar.f25896c = iVar.f25887b;
        if (!z16 || this.f25835n.size() <= 1 || (i16 = iVar.f25887b) < 0 || i16 >= this.f25835n.size() - 1) {
            return;
        }
        b bVar = (b) this.f25835n.get(iVar.f25887b);
        k kVar2 = this.f25839r;
        kVar2.f25896c++;
        kVar2.f25897d += bVar.f25866h;
    }

    public final void I(i iVar, boolean z16, boolean z17) {
        if (z17) {
            C();
        } else {
            this.f25839r.f25895b = false;
        }
        if (l() || !this.f25833i) {
            this.f25839r.f25894a = iVar.f25888c - this.f25841t.k();
        } else {
            this.f25839r.f25894a = (this.C.getWidth() - iVar.f25888c) - this.f25841t.k();
        }
        k kVar = this.f25839r;
        kVar.f25897d = iVar.f25886a;
        kVar.f25901h = 1;
        kVar.f25902i = -1;
        kVar.f25898e = iVar.f25888c;
        kVar.f25899f = Integer.MIN_VALUE;
        int i16 = iVar.f25887b;
        kVar.f25896c = i16;
        if (!z16 || i16 <= 0) {
            return;
        }
        int size = this.f25835n.size();
        int i17 = iVar.f25887b;
        if (size > i17) {
            b bVar = (b) this.f25835n.get(i17);
            r4.f25896c--;
            this.f25839r.f25897d -= bVar.f25866h;
        }
    }

    @Override // androidx.recyclerview.widget.c3
    public PointF a(int i16) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i17 = i16 < getPosition(childAt) ? -1 : 1;
        return l() ? new PointF(0.0f, i17) : new PointF(i17, 0.0f);
    }

    @Override // com.google.android.flexbox.a
    public void b(View view, int i16, int i17, b bVar) {
        calculateItemDecorationsForChild(view, F);
        if (l()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            bVar.f25863e += leftDecorationWidth;
            bVar.f25864f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            bVar.f25863e += topDecorationHeight;
            bVar.f25864f += topDecorationHeight;
        }
    }

    @Override // com.google.android.flexbox.a
    public View c(int i16) {
        View view = (View) this.A.get(i16);
        return view != null ? view : this.f25837p.f(i16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.f25829e == 0) {
            return l();
        }
        if (l()) {
            int width = getWidth();
            View view = this.C;
            if (width <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        if (this.f25829e == 0) {
            return !l();
        }
        if (l()) {
            return true;
        }
        int height = getHeight();
        View view = this.C;
        return height > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(e3 e3Var) {
        return m(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(e3 e3Var) {
        return n(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(e3 e3Var) {
        return o(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(e3 e3Var) {
        return m(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(e3 e3Var) {
        return n(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(e3 e3Var) {
        return o(e3Var);
    }

    @Override // com.google.android.flexbox.a
    public int d(int i16, int i17, int i18) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i17, i18, getF116385r());
    }

    @Override // com.google.android.flexbox.a
    public int e(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (l()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.a
    public View f(int i16) {
        return c(i16);
    }

    @Override // com.google.android.flexbox.a
    public int g(View view, int i16, int i17) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (l()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f25831g;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f25828d;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return this.f25838q.b();
    }

    @Override // com.google.android.flexbox.a
    public List getFlexLinesInternal() {
        return this.f25835n;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.f25829e;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        if (this.f25835n.size() == 0) {
            return 0;
        }
        int size = this.f25835n.size();
        int iMax = Integer.MIN_VALUE;
        for (int i16 = 0; i16 < size; i16++) {
            iMax = Math.max(iMax, ((b) this.f25835n.get(i16)).f25863e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f25832h;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.f25835n.size();
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            i16 += ((b) this.f25835n.get(i17)).f25865g;
        }
        return i16;
    }

    @Override // com.google.android.flexbox.a
    public int i(int i16, int i17, int i18) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i17, i18, canScrollHorizontally());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // com.google.android.flexbox.a
    public void j(b bVar) {
    }

    @Override // com.google.android.flexbox.a
    public void k(int i16, View view) {
        this.A.put(i16, view);
    }

    @Override // com.google.android.flexbox.a
    public boolean l() {
        int i16 = this.f25828d;
        return i16 == 0 || i16 == 1;
    }

    public final int m(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = e3Var.b();
        p();
        View viewR = r(iB);
        View viewT = t(iB);
        if (e3Var.b() == 0 || viewR == null || viewT == null) {
            return 0;
        }
        return Math.min(this.f25841t.l(), this.f25841t.b(viewT) - this.f25841t.e(viewR));
    }

    public final int n(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = e3Var.b();
        View viewR = r(iB);
        View viewT = t(iB);
        if (e3Var.b() != 0 && viewR != null && viewT != null) {
            int position = getPosition(viewR);
            int position2 = getPosition(viewT);
            int iAbs = Math.abs(this.f25841t.b(viewT) - this.f25841t.e(viewR));
            int i16 = this.f25836o.f25883c[position];
            if (i16 != 0 && i16 != -1) {
                return Math.round((i16 * (iAbs / ((r4[position2] - i16) + 1))) + (this.f25841t.k() - this.f25841t.e(viewR)));
            }
        }
        return 0;
    }

    public final int o(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = e3Var.b();
        View viewR = r(iB);
        View viewT = t(iB);
        if (e3Var.b() == 0 || viewR == null || viewT == null) {
            return 0;
        }
        View viewV = v(0, getChildCount(), false);
        int position = viewV == null ? -1 : getPosition(viewV);
        return (int) ((Math.abs(this.f25841t.b(viewT) - this.f25841t.e(viewR)) / (((v(getChildCount() - 1, -1, false) != null ? getPosition(r1) : -1) - position) + 1)) * e3Var.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(c2 c2Var, c2 c2Var2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.C = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
        super.onDetachedFromWindow(recyclerView, w2Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i16, int i17) {
        super.onItemsAdded(recyclerView, i16, i17);
        G(i16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i16, int i17, int i18) {
        super.onItemsMoved(recyclerView, i16, i17, i18);
        G(Math.min(i16, i17));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i16, int i17) {
        super.onItemsRemoved(recyclerView, i16, i17);
        G(i16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17, Object obj) {
        super.onItemsUpdated(recyclerView, i16, i17, obj);
        G(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayoutChildren(androidx.recyclerview.widget.w2 r22, androidx.recyclerview.widget.e3 r23) {
        /*
            Method dump skipped, instructions count: 1085
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.onLayoutChildren(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
        this.f25843v = null;
        this.f25844w = -1;
        this.f25845x = Integer.MIN_VALUE;
        this.D = -1;
        i.b(this.f25840s);
        this.A.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f25843v = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.f25843v;
        if (savedState != null) {
            return new SavedState(savedState, (h) null);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            savedState2.f25857d = getPosition(childAt);
            savedState2.f25858e = this.f25841t.e(childAt) - this.f25841t.k();
        } else {
            savedState2.f25857d = -1;
        }
        return savedState2;
    }

    public final void p() {
        if (this.f25841t != null) {
            return;
        }
        if (l()) {
            if (this.f25829e == 0) {
                this.f25841t = new r1(this);
                this.f25842u = new s1(this);
                return;
            } else {
                this.f25841t = new s1(this);
                this.f25842u = new r1(this);
                return;
            }
        }
        if (this.f25829e == 0) {
            this.f25841t = new s1(this);
            this.f25842u = new r1(this);
        } else {
            this.f25841t = new r1(this);
            this.f25842u = new s1(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x042d, code lost:
    
        r26 = r3;
        r1 = r34.f25894a - r8;
        r34.f25894a = r1;
        r3 = r34.f25899f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0438, code lost:
    
        if (r3 == Integer.MIN_VALUE) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x043a, code lost:
    
        r3 = r3 + r8;
        r34.f25899f = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x043d, code lost:
    
        if (r1 >= 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x043f, code lost:
    
        r34.f25899f = r3 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0442, code lost:
    
        B(r32, r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x044b, code lost:
    
        return r26 - r34.f25894a;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int q(androidx.recyclerview.widget.w2 r32, androidx.recyclerview.widget.e3 r33, com.google.android.flexbox.k r34) {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.q(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3, com.google.android.flexbox.k):int");
    }

    public final View r(int i16) {
        View viewW = w(0, getChildCount(), i16);
        if (viewW == null) {
            return null;
        }
        int i17 = this.f25836o.f25883c[getPosition(viewW)];
        if (i17 == -1) {
            return null;
        }
        return s(viewW, (b) this.f25835n.get(i17));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View s(android.view.View r6, com.google.android.flexbox.b r7) {
        /*
            r5 = this;
            boolean r0 = r5.l()
            int r7 = r7.f25866h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.getChildAt(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.f25833i
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.t1 r3 = r5.f25841t
            int r3 = r3.b(r6)
            androidx.recyclerview.widget.t1 r4 = r5.f25841t
            int r4 = r4.b(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.t1 r3 = r5.f25841t
            int r3 = r3.e(r6)
            androidx.recyclerview.widget.t1 r4 = r5.f25841t
            int r4 = r4.e(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.s(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        if (!l() || this.f25829e == 0) {
            int iZ = z(i16, w2Var, e3Var);
            this.A.clear();
            return iZ;
        }
        int iA = A(i16);
        this.f25840s.f25889d += iA;
        this.f25842u.p(-iA);
        return iA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        this.f25844w = i16;
        this.f25845x = Integer.MIN_VALUE;
        SavedState savedState = this.f25843v;
        if (savedState != null) {
            savedState.f25857d = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        if (l() || (this.f25829e == 0 && !l())) {
            int iZ = z(i16, w2Var, e3Var);
            this.A.clear();
            return iZ;
        }
        int iA = A(i16);
        this.f25840s.f25889d += iA;
        this.f25842u.p(-iA);
        return iA;
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List list) {
        this.f25835n = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        l1 l1Var = new l1(recyclerView.getContext());
        l1Var.f7684a = i16;
        startSmoothScroll(l1Var);
    }

    public final View t(int i16) {
        View viewW = w(getChildCount() - 1, -1, i16);
        if (viewW == null) {
            return null;
        }
        return u(viewW, (b) this.f25835n.get(this.f25836o.f25883c[getPosition(viewW)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View u(android.view.View r6, com.google.android.flexbox.b r7) {
        /*
            r5 = this;
            boolean r0 = r5.l()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-2)
            int r2 = r5.getChildCount()
            int r7 = r7.f25866h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.getChildAt(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.f25833i
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.t1 r3 = r5.f25841t
            int r3 = r3.e(r6)
            androidx.recyclerview.widget.t1 r4 = r5.f25841t
            int r4 = r4.e(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.t1 r3 = r5.f25841t
            int r3 = r3.b(r6)
            androidx.recyclerview.widget.t1 r4 = r5.f25841t
            int r4 = r4.b(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.u(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    public final View v(int i16, int i17, boolean z16) {
        int i18 = i16;
        int i19 = i17 > i18 ? 1 : -1;
        while (i18 != i17) {
            View childAt = getChildAt(i18);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int decoratedLeft = getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).leftMargin;
            int decoratedTop = getDecoratedTop(childAt) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).topMargin;
            int decoratedRight = getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
            int decoratedBottom = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
            boolean z17 = false;
            boolean z18 = paddingLeft <= decoratedLeft && width >= decoratedRight;
            boolean z19 = decoratedLeft >= width || decoratedRight >= paddingLeft;
            boolean z26 = paddingTop <= decoratedTop && height >= decoratedBottom;
            boolean z27 = decoratedTop >= height || decoratedBottom >= paddingTop;
            if (!z16 ? !(!z19 || !z27) : !(!z18 || !z26)) {
                z17 = true;
            }
            if (z17) {
                return childAt;
            }
            i18 += i19;
        }
        return null;
    }

    public final View w(int i16, int i17, int i18) {
        int position;
        p();
        View view = null;
        if (this.f25839r == null) {
            this.f25839r = new k(null);
        }
        int iK = this.f25841t.k();
        int iG = this.f25841t.g();
        int i19 = i17 > i16 ? 1 : -1;
        View view2 = null;
        while (i16 != i17) {
            View childAt = getChildAt(i16);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i18) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).d()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f25841t.e(childAt) >= iK && this.f25841t.b(childAt) <= iG) {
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

    public final int x(int i16, w2 w2Var, e3 e3Var, boolean z16) {
        int iZ;
        int iG;
        if (!l() && this.f25833i) {
            int iK = i16 - this.f25841t.k();
            if (iK <= 0) {
                return 0;
            }
            iZ = z(iK, w2Var, e3Var);
        } else {
            int iG2 = this.f25841t.g() - i16;
            if (iG2 <= 0) {
                return 0;
            }
            iZ = -z(-iG2, w2Var, e3Var);
        }
        int i17 = i16 + iZ;
        if (!z16 || (iG = this.f25841t.g() - i17) <= 0) {
            return iZ;
        }
        this.f25841t.p(iG);
        return iG + iZ;
    }

    public final int y(int i16, w2 w2Var, e3 e3Var, boolean z16) {
        int iZ;
        int iK;
        if (l() || !this.f25833i) {
            int iK2 = i16 - this.f25841t.k();
            if (iK2 <= 0) {
                return 0;
            }
            iZ = -z(iK2, w2Var, e3Var);
        } else {
            int iG = this.f25841t.g() - i16;
            if (iG <= 0) {
                return 0;
            }
            iZ = z(-iG, w2Var, e3Var);
        }
        int i17 = i16 + iZ;
        if (!z16 || (iK = i17 - this.f25841t.k()) <= 0) {
            return iZ;
        }
        this.f25841t.p(-iK);
        return iZ - iK;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int z(int r19, androidx.recyclerview.widget.w2 r20, androidx.recyclerview.widget.e3 r21) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.z(int, androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3):int");
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new l();

        /* renamed from: d, reason: collision with root package name */
        public int f25857d;

        /* renamed from: e, reason: collision with root package name */
        public int f25858e;

        public SavedState(Parcel parcel, h hVar) {
            this.f25857d = parcel.readInt();
            this.f25858e = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f25857d + ", mAnchorOffset=" + this.f25858e + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f25857d);
            parcel.writeInt(this.f25858e);
        }

        public SavedState(SavedState savedState, h hVar) {
            this.f25857d = savedState.f25857d;
            this.f25858e = savedState.f25858e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17) {
        super.onItemsUpdated(recyclerView, i16, i17);
        G(i16);
    }

    /* loaded from: classes12.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new j();

        /* renamed from: h, reason: collision with root package name */
        public final float f25848h;

        /* renamed from: i, reason: collision with root package name */
        public final float f25849i;

        /* renamed from: m, reason: collision with root package name */
        public final int f25850m;

        /* renamed from: n, reason: collision with root package name */
        public final float f25851n;

        /* renamed from: o, reason: collision with root package name */
        public int f25852o;

        /* renamed from: p, reason: collision with root package name */
        public int f25853p;

        /* renamed from: q, reason: collision with root package name */
        public final int f25854q;

        /* renamed from: r, reason: collision with root package name */
        public final int f25855r;

        /* renamed from: s, reason: collision with root package name */
        public final boolean f25856s;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25848h = 0.0f;
            this.f25849i = 1.0f;
            this.f25850m = -1;
            this.f25851n = -1.0f;
            this.f25854q = 16777215;
            this.f25855r = 16777215;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void B1(int i16) {
            this.f25852o = i16;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void M0(int i16) {
            this.f25853p = i16;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float U0() {
            return this.f25851n;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean b1() {
            return this.f25856s;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.f25850m;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.f25848h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.f25849i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.f25855r;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.f25854q;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.f25853p;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.f25852o;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeFloat(this.f25848h);
            parcel.writeFloat(this.f25849i);
            parcel.writeInt(this.f25850m);
            parcel.writeFloat(this.f25851n);
            parcel.writeInt(this.f25852o);
            parcel.writeInt(this.f25853p);
            parcel.writeInt(this.f25854q);
            parcel.writeInt(this.f25855r);
            parcel.writeByte(this.f25856s ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i16, int i17) {
            super(i16, i17);
            this.f25848h = 0.0f;
            this.f25849i = 1.0f;
            this.f25850m = -1;
            this.f25851n = -1.0f;
            this.f25854q = 16777215;
            this.f25855r = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f25848h = 0.0f;
            this.f25849i = 1.0f;
            this.f25850m = -1;
            this.f25851n = -1.0f;
            this.f25854q = 16777215;
            this.f25855r = 16777215;
            this.f25848h = parcel.readFloat();
            this.f25849i = parcel.readFloat();
            this.f25850m = parcel.readInt();
            this.f25851n = parcel.readFloat();
            this.f25852o = parcel.readInt();
            this.f25853p = parcel.readInt();
            this.f25854q = parcel.readInt();
            this.f25855r = parcel.readInt();
            this.f25856s = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        q2 properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i16, i17);
        int i18 = properties.f7881a;
        if (i18 != 0) {
            if (i18 == 1) {
                if (properties.f7883c) {
                    E(3);
                } else {
                    E(2);
                }
            }
        } else if (properties.f7883c) {
            E(1);
        } else {
            E(0);
        }
        F(1);
        D(4);
        this.B = context;
    }
}
