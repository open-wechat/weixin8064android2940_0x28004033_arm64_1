package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mapsdk.internal.km;

/* loaded from: classes14.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements e1, c3 {

    /* renamed from: d */
    public int f7543d;

    /* renamed from: e */
    public j1 f7544e;

    /* renamed from: f */
    public t1 f7545f;

    /* renamed from: g */
    public boolean f7546g;

    /* renamed from: h */
    public boolean f7547h;

    /* renamed from: i */
    public boolean f7548i;

    /* renamed from: m */
    public boolean f7549m;

    /* renamed from: n */
    public final boolean f7550n;

    /* renamed from: o */
    public int f7551o;

    /* renamed from: p */
    public int f7552p;

    /* renamed from: q */
    public boolean f7553q;

    /* renamed from: r */
    public SavedState f7554r;

    /* renamed from: s */
    public final h1 f7555s;

    /* renamed from: t */
    public final i1 f7556t;

    /* renamed from: u */
    public int f7557u;

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public View A(int i16, int i17, boolean z16, boolean z17) {
        r();
        int i18 = km.f31538e;
        int i19 = z16 ? 24579 : 320;
        if (!z17) {
            i18 = 0;
        }
        return this.f7543d == 0 ? this.mHorizontalBoundCheck.a(i16, i17, i19, i18) : this.mVerticalBoundCheck.a(i16, i17, i19, i18);
    }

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
            if (position >= 0 && position < i18) {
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

    public final int C(int i16, w2 w2Var, e3 e3Var, boolean z16) {
        int iG;
        int iG2 = this.f7545f.g() - i16;
        if (iG2 <= 0) {
            return 0;
        }
        int i17 = -O(-iG2, w2Var, e3Var);
        int i18 = i16 + i17;
        if (!z16 || (iG = this.f7545f.g() - i18) <= 0) {
            return i17;
        }
        this.f7545f.p(iG);
        return iG + i17;
    }

    public final int D(int i16, w2 w2Var, e3 e3Var, boolean z16) {
        int iK;
        int iK2 = i16 - this.f7545f.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i17 = -O(iK2, w2Var, e3Var);
        int i18 = i16 + i17;
        if (!z16 || (iK = i18 - this.f7545f.k()) <= 0) {
            return i17;
        }
        this.f7545f.p(-iK);
        return i17 - iK;
    }

    public final View E() {
        return getChildAt(this.f7548i ? 0 : getChildCount() - 1);
    }

    public final View F() {
        return getChildAt(this.f7548i ? getChildCount() - 1 : 0);
    }

    public int G(e3 e3Var) {
        if (e3Var.f7697a != -1) {
            return this.f7545f.l();
        }
        return 0;
    }

    public int H() {
        return this.f7543d;
    }

    public boolean I() {
        return getLayoutDirection() == 1;
    }

    public void J(w2 w2Var, e3 e3Var, j1 j1Var, i1 i1Var) {
        int i16;
        int i17;
        int i18;
        int paddingLeft;
        int iD;
        View viewB = j1Var.b(w2Var);
        if (viewB == null) {
            i1Var.f7776b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewB.getLayoutParams();
        if (j1Var.f7791j == null) {
            if (this.f7548i == (j1Var.f7787f == -1)) {
                addView(viewB);
            } else {
                addView(viewB, 0);
            }
        } else {
            if (this.f7548i == (j1Var.f7787f == -1)) {
                addDisappearingView(viewB);
            } else {
                addDisappearingView(viewB, 0);
            }
        }
        measureChildWithMargins(viewB, 0, 0);
        i1Var.f7775a = this.f7545f.c(viewB);
        if (this.f7543d == 1) {
            if (I()) {
                iD = getWidth() - getPaddingRight();
                paddingLeft = iD - this.f7545f.d(viewB);
            } else {
                paddingLeft = getPaddingLeft();
                iD = this.f7545f.d(viewB) + paddingLeft;
            }
            if (j1Var.f7787f == -1) {
                int i19 = j1Var.f7783b;
                i18 = i19;
                i17 = iD;
                i16 = i19 - i1Var.f7775a;
            } else {
                int i26 = j1Var.f7783b;
                i16 = i26;
                i17 = iD;
                i18 = i1Var.f7775a + i26;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iD2 = this.f7545f.d(viewB) + paddingTop;
            if (j1Var.f7787f == -1) {
                int i27 = j1Var.f7783b;
                i17 = i27;
                i16 = paddingTop;
                i18 = iD2;
                paddingLeft = i27 - i1Var.f7775a;
            } else {
                int i28 = j1Var.f7783b;
                i16 = paddingTop;
                i17 = i1Var.f7775a + i28;
                i18 = iD2;
                paddingLeft = i28;
            }
        }
        layoutDecoratedWithMargins(viewB, paddingLeft, i16, i17, i18);
        if (layoutParams.d() || layoutParams.c()) {
            i1Var.f7777c = true;
        }
        i1Var.f7778d = viewB.hasFocusable();
    }

    public void K(w2 w2Var, e3 e3Var, h1 h1Var, int i16) {
    }

    public final void L(w2 w2Var, j1 j1Var) {
        if (!j1Var.f7782a || j1Var.f7792k) {
            return;
        }
        if (j1Var.f7787f != -1) {
            int i16 = j1Var.f7788g;
            if (i16 < 0) {
                return;
            }
            int childCount = getChildCount();
            if (!this.f7548i) {
                for (int i17 = 0; i17 < childCount; i17++) {
                    View childAt = getChildAt(i17);
                    if (this.f7545f.b(childAt) > i16 || this.f7545f.n(childAt) > i16) {
                        M(w2Var, 0, i17);
                        return;
                    }
                }
                return;
            }
            int i18 = childCount - 1;
            for (int i19 = i18; i19 >= 0; i19--) {
                View childAt2 = getChildAt(i19);
                if (this.f7545f.b(childAt2) > i16 || this.f7545f.n(childAt2) > i16) {
                    M(w2Var, i18, i19);
                    return;
                }
            }
            return;
        }
        int i26 = j1Var.f7788g;
        int childCount2 = getChildCount();
        if (i26 < 0) {
            return;
        }
        int iF = this.f7545f.f() - i26;
        if (this.f7548i) {
            for (int i27 = 0; i27 < childCount2; i27++) {
                View childAt3 = getChildAt(i27);
                if (this.f7545f.e(childAt3) < iF || this.f7545f.o(childAt3) < iF) {
                    M(w2Var, 0, i27);
                    return;
                }
            }
            return;
        }
        int i28 = childCount2 - 1;
        for (int i29 = i28; i29 >= 0; i29--) {
            View childAt4 = getChildAt(i29);
            if (this.f7545f.e(childAt4) < iF || this.f7545f.o(childAt4) < iF) {
                M(w2Var, i28, i29);
                return;
            }
        }
    }

    public final void M(w2 w2Var, int i16, int i17) {
        if (i16 == i17) {
            return;
        }
        if (i17 <= i16) {
            while (i16 > i17) {
                removeAndRecycleViewAt(i16, w2Var);
                i16--;
            }
        } else {
            for (int i18 = i17 - 1; i18 >= i16; i18--) {
                removeAndRecycleViewAt(i18, w2Var);
            }
        }
    }

    public final void N() {
        if (this.f7543d == 1 || !I()) {
            this.f7548i = this.f7547h;
        } else {
            this.f7548i = !this.f7547h;
        }
    }

    public int O(int i16, w2 w2Var, e3 e3Var) {
        if (getChildCount() == 0 || i16 == 0) {
            return 0;
        }
        this.f7544e.f7782a = true;
        r();
        int i17 = i16 > 0 ? 1 : -1;
        int iAbs = Math.abs(i16);
        T(i17, iAbs, true, e3Var);
        j1 j1Var = this.f7544e;
        int iS = j1Var.f7788g + s(w2Var, j1Var, e3Var, false);
        if (iS < 0) {
            return 0;
        }
        if (iAbs > iS) {
            i16 = i17 * iS;
        }
        this.f7545f.p(-i16);
        this.f7544e.f7790i = i16;
        return i16;
    }

    public void P(int i16, int i17) {
        this.f7551o = i16;
        this.f7552p = i17;
        SavedState savedState = this.f7554r;
        if (savedState != null) {
            savedState.f7558d = -1;
        }
        requestLayout();
    }

    public void Q(int i16) {
        if (i16 != 0 && i16 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i16);
        }
        assertNotInLayoutOrScroll(null);
        if (i16 != this.f7543d || this.f7545f == null) {
            t1 t1VarA = t1.a(this, i16);
            this.f7545f = t1VarA;
            this.f7555s.f7762a = t1VarA;
            this.f7543d = i16;
            requestLayout();
        }
    }

    public void R(boolean z16) {
        assertNotInLayoutOrScroll(null);
        if (z16 == this.f7547h) {
            return;
        }
        this.f7547h = z16;
        requestLayout();
    }

    public void S(boolean z16) {
        assertNotInLayoutOrScroll(null);
        if (this.f7549m == z16) {
            return;
        }
        this.f7549m = z16;
        requestLayout();
    }

    public final void T(int i16, int i17, boolean z16, e3 e3Var) {
        int iK;
        this.f7544e.f7792k = this.f7545f.i() == 0 && this.f7545f.f() == 0;
        this.f7544e.f7789h = G(e3Var);
        j1 j1Var = this.f7544e;
        j1Var.f7787f = i16;
        if (i16 == 1) {
            j1Var.f7789h += this.f7545f.h();
            View viewE = E();
            j1 j1Var2 = this.f7544e;
            j1Var2.f7786e = this.f7548i ? -1 : 1;
            int position = getPosition(viewE);
            j1 j1Var3 = this.f7544e;
            j1Var2.f7785d = position + j1Var3.f7786e;
            j1Var3.f7783b = this.f7545f.b(viewE);
            iK = this.f7545f.b(viewE) - this.f7545f.g();
        } else {
            View viewF = F();
            this.f7544e.f7789h += this.f7545f.k();
            j1 j1Var4 = this.f7544e;
            j1Var4.f7786e = this.f7548i ? 1 : -1;
            int position2 = getPosition(viewF);
            j1 j1Var5 = this.f7544e;
            j1Var4.f7785d = position2 + j1Var5.f7786e;
            j1Var5.f7783b = this.f7545f.e(viewF);
            iK = (-this.f7545f.e(viewF)) + this.f7545f.k();
        }
        j1 j1Var6 = this.f7544e;
        j1Var6.f7784c = i17;
        if (z16) {
            j1Var6.f7784c = i17 - iK;
        }
        j1Var6.f7788g = iK;
    }

    public final void U(int i16, int i17) {
        this.f7544e.f7784c = this.f7545f.g() - i17;
        j1 j1Var = this.f7544e;
        j1Var.f7786e = this.f7548i ? -1 : 1;
        j1Var.f7785d = i16;
        j1Var.f7787f = 1;
        j1Var.f7783b = i17;
        j1Var.f7788g = Integer.MIN_VALUE;
    }

    public final void V(int i16, int i17) {
        this.f7544e.f7784c = i17 - this.f7545f.k();
        j1 j1Var = this.f7544e;
        j1Var.f7785d = i16;
        j1Var.f7786e = this.f7548i ? 1 : -1;
        j1Var.f7787f = -1;
        j1Var.f7783b = i17;
        j1Var.f7788g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.c3
    public PointF a(int i16) {
        if (getChildCount() == 0) {
            return null;
        }
        int i17 = (i16 < getPosition(getChildAt(0))) != this.f7548i ? -1 : 1;
        return this.f7543d == 0 ? new PointF(i17, 0.0f) : new PointF(0.0f, i17);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f7554r == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollHorizontally */
    public boolean getF92972n() {
        return this.f7543d == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return this.f7543d == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i16, int i17, e3 e3Var, p2 p2Var) {
        if (this.f7543d != 0) {
            i16 = i17;
        }
        if (getChildCount() == 0 || i16 == 0) {
            return;
        }
        r();
        T(i16 > 0 ? 1 : -1, Math.abs(i16), true, e3Var);
        m(e3Var, this.f7544e, p2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0013  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void collectInitialPrefetchPositions(int r7, androidx.recyclerview.widget.p2 r8) {
        /*
            r6 = this;
            androidx.recyclerview.widget.LinearLayoutManager$SavedState r0 = r6.f7554r
            r1 = 1
            r2 = -1
            r3 = 0
            if (r0 == 0) goto L13
            int r4 = r0.f7558d
            if (r4 < 0) goto Ld
            r5 = r1
            goto Le
        Ld:
            r5 = r3
        Le:
            if (r5 == 0) goto L13
            boolean r0 = r0.f7560f
            goto L22
        L13:
            r6.N()
            boolean r0 = r6.f7548i
            int r4 = r6.f7551o
            if (r4 != r2) goto L22
            if (r0 == 0) goto L21
            int r4 = r7 + (-1)
            goto L22
        L21:
            r4 = r3
        L22:
            if (r0 == 0) goto L25
            r1 = r2
        L25:
            r0 = r3
        L26:
            int r2 = r6.f7557u
            if (r0 >= r2) goto L38
            if (r4 < 0) goto L38
            if (r4 >= r7) goto L38
            r2 = r8
            androidx.recyclerview.widget.p0 r2 = (androidx.recyclerview.widget.p0) r2
            r2.a(r4, r3)
            int r4 = r4 + r1
            int r0 = r0 + 1
            goto L26
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.collectInitialPrefetchPositions(int, androidx.recyclerview.widget.p2):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(e3 e3Var) {
        return n(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(e3 e3Var) {
        return o(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(e3 e3Var) {
        return p(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(e3 e3Var) {
        return n(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(e3 e3Var) {
        return o(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(e3 e3Var) {
        return p(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i16) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i16 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i16) {
                return childAt;
            }
        }
        return super.findViewByPosition(i16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public void m(e3 e3Var, j1 j1Var, p2 p2Var) {
        int i16 = j1Var.f7785d;
        if (i16 < 0 || i16 >= e3Var.b()) {
            return;
        }
        ((p0) p2Var).a(i16, Math.max(0, j1Var.f7788g));
    }

    public final int n(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        r();
        t1 t1Var = this.f7545f;
        boolean z16 = this.f7550n;
        return k3.a(e3Var, t1Var, v(!z16, true), u(!z16, true), this, this.f7550n);
    }

    public final int o(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        r();
        t1 t1Var = this.f7545f;
        boolean z16 = this.f7550n;
        return k3.b(e3Var, t1Var, v(!z16, true), u(!z16, true), this, this.f7550n, this.f7548i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
        super.onDetachedFromWindow(recyclerView, w2Var);
        if (this.f7553q) {
            removeAndRecycleAllViews(w2Var);
            w2Var.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i16, w2 w2Var, e3 e3Var) {
        int iQ;
        N();
        if (getChildCount() == 0 || (iQ = q(i16)) == Integer.MIN_VALUE) {
            return null;
        }
        r();
        r();
        T(iQ, (int) (this.f7545f.l() * 0.33333334f), false, e3Var);
        j1 j1Var = this.f7544e;
        j1Var.f7788g = Integer.MIN_VALUE;
        j1Var.f7782a = false;
        s(w2Var, j1Var, e3Var, true);
        View viewZ = iQ == -1 ? this.f7548i ? z(getChildCount() - 1, -1) : z(0, getChildCount()) : this.f7548i ? z(0, getChildCount()) : z(getChildCount() - 1, -1);
        View viewF = iQ == -1 ? F() : E();
        if (!viewF.hasFocusable()) {
            return viewZ;
        }
        if (viewZ == null) {
            return null;
        }
        return viewF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(w());
            accessibilityEvent.setToIndex(y());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:297:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0267  */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayoutChildren(androidx.recyclerview.widget.w2 r19, androidx.recyclerview.widget.e3 r20) {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.onLayoutChildren(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
        this.f7554r = null;
        this.f7551o = -1;
        this.f7552p = Integer.MIN_VALUE;
        this.f7555s.d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f7554r = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.f7554r;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() > 0) {
            r();
            boolean z16 = this.f7546g ^ this.f7548i;
            savedState2.f7560f = z16;
            if (z16) {
                View viewE = E();
                savedState2.f7559e = this.f7545f.g() - this.f7545f.b(viewE);
                savedState2.f7558d = getPosition(viewE);
            } else {
                View viewF = F();
                savedState2.f7558d = getPosition(viewF);
                savedState2.f7559e = this.f7545f.e(viewF) - this.f7545f.k();
            }
        } else {
            savedState2.f7558d = -1;
        }
        return savedState2;
    }

    public final int p(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        r();
        t1 t1Var = this.f7545f;
        boolean z16 = this.f7550n;
        return k3.c(e3Var, t1Var, v(!z16, true), u(!z16, true), this, this.f7550n);
    }

    public int q(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 17 ? i16 != 33 ? i16 != 66 ? (i16 == 130 && this.f7543d == 1) ? 1 : Integer.MIN_VALUE : this.f7543d == 0 ? 1 : Integer.MIN_VALUE : this.f7543d == 1 ? -1 : Integer.MIN_VALUE : this.f7543d == 0 ? -1 : Integer.MIN_VALUE : (this.f7543d != 1 && I()) ? -1 : 1 : (this.f7543d != 1 && I()) ? 1 : -1;
    }

    void r() {
        if (this.f7544e == null) {
            this.f7544e = new j1();
        }
    }

    public int s(w2 w2Var, j1 j1Var, e3 e3Var, boolean z16) {
        int i16 = j1Var.f7784c;
        int i17 = j1Var.f7788g;
        if (i17 != Integer.MIN_VALUE) {
            if (i16 < 0) {
                j1Var.f7788g = i17 + i16;
            }
            L(w2Var, j1Var);
        }
        int i18 = j1Var.f7784c + j1Var.f7789h;
        while (true) {
            if (!j1Var.f7792k && i18 <= 0) {
                break;
            }
            int i19 = j1Var.f7785d;
            if (!(i19 >= 0 && i19 < e3Var.b())) {
                break;
            }
            i1 i1Var = this.f7556t;
            i1Var.f7775a = 0;
            i1Var.f7776b = false;
            i1Var.f7777c = false;
            i1Var.f7778d = false;
            J(w2Var, e3Var, j1Var, i1Var);
            if (!i1Var.f7776b) {
                int i26 = j1Var.f7783b;
                int i27 = i1Var.f7775a;
                j1Var.f7783b = i26 + (j1Var.f7787f * i27);
                if (!i1Var.f7777c || this.f7544e.f7791j != null || !e3Var.f7703g) {
                    j1Var.f7784c -= i27;
                    i18 -= i27;
                }
                int i28 = j1Var.f7788g;
                if (i28 != Integer.MIN_VALUE) {
                    int i29 = i28 + i27;
                    j1Var.f7788g = i29;
                    int i36 = j1Var.f7784c;
                    if (i36 < 0) {
                        j1Var.f7788g = i29 + i36;
                    }
                    L(w2Var, j1Var);
                }
                if (z16 && i1Var.f7778d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i16 - j1Var.f7784c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        if (this.f7543d == 1) {
            return 0;
        }
        return O(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        this.f7551o = i16;
        this.f7552p = Integer.MIN_VALUE;
        SavedState savedState = this.f7554r;
        if (savedState != null) {
            savedState.f7558d = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        if (this.f7543d == 0) {
            return 0;
        }
        return O(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        l1 l1Var = new l1(recyclerView.getContext());
        l1Var.f7684a = i16;
        startSmoothScroll(l1Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.f7554r == null && this.f7546g == this.f7549m;
    }

    public int t() {
        View viewA = A(0, getChildCount(), true, false);
        if (viewA == null) {
            return -1;
        }
        return getPosition(viewA);
    }

    public final View u(boolean z16, boolean z17) {
        return this.f7548i ? A(0, getChildCount(), z16, z17) : A(getChildCount() - 1, -1, z16, z17);
    }

    public final View v(boolean z16, boolean z17) {
        return this.f7548i ? A(getChildCount() - 1, -1, z16, z17) : A(0, getChildCount(), z16, z17);
    }

    public int w() {
        View viewA = A(0, getChildCount(), false, true);
        if (viewA == null) {
            return -1;
        }
        return getPosition(viewA);
    }

    public int x() {
        View viewA = A(getChildCount() - 1, -1, true, false);
        if (viewA == null) {
            return -1;
        }
        return getPosition(viewA);
    }

    public int y() {
        View viewA = A(getChildCount() - 1, -1, false, true);
        if (viewA == null) {
            return -1;
        }
        return getPosition(viewA);
    }

    public View z(int i16, int i17) {
        int i18;
        int i19;
        r();
        if ((i17 > i16 ? (char) 1 : i17 < i16 ? '\uffff' : (char) 0) == 0) {
            return getChildAt(i16);
        }
        if (this.f7545f.e(getChildAt(i16)) < this.f7545f.k()) {
            i18 = 16644;
            i19 = 16388;
        } else {
            i18 = 4161;
            i19 = 4097;
        }
        return this.f7543d == 0 ? this.mHorizontalBoundCheck.a(i16, i17, i18, i19) : this.mVerticalBoundCheck.a(i16, i17, i18, i19);
    }

    public LinearLayoutManager(Context context, int i16, boolean z16) {
        this.f7543d = 1;
        this.f7547h = false;
        this.f7548i = false;
        this.f7549m = false;
        this.f7550n = true;
        this.f7551o = -1;
        this.f7552p = Integer.MIN_VALUE;
        this.f7554r = null;
        this.f7555s = new h1();
        this.f7556t = new i1();
        this.f7557u = 2;
        Q(i16);
        R(z16);
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new k1();

        /* renamed from: d */
        public int f7558d;

        /* renamed from: e */
        public int f7559e;

        /* renamed from: f */
        public boolean f7560f;

        public SavedState(Parcel parcel) {
            this.f7558d = parcel.readInt();
            this.f7559e = parcel.readInt();
            this.f7560f = parcel.readInt() == 1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f7558d);
            parcel.writeInt(this.f7559e);
            parcel.writeInt(this.f7560f ? 1 : 0);
        }

        public SavedState(SavedState savedState) {
            this.f7558d = savedState.f7558d;
            this.f7559e = savedState.f7559e;
            this.f7560f = savedState.f7560f;
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        this.f7543d = 1;
        this.f7547h = false;
        this.f7548i = false;
        this.f7549m = false;
        this.f7550n = true;
        this.f7551o = -1;
        this.f7552p = Integer.MIN_VALUE;
        this.f7554r = null;
        this.f7555s = new h1();
        this.f7556t = new i1();
        this.f7557u = 2;
        q2 properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i16, i17);
        Q(properties.f7881a);
        R(properties.f7883c);
        S(properties.f7884d);
    }
}
