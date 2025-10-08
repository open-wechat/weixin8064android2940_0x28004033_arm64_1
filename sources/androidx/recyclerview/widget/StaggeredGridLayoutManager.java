package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes14.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements c3 {
    public boolean A;
    public final boolean B;
    public int[] C;
    public final Runnable D;

    /* renamed from: d */
    public int f7602d;

    /* renamed from: e */
    public u3[] f7603e;

    /* renamed from: f */
    public t1 f7604f;

    /* renamed from: g */
    public t1 f7605g;

    /* renamed from: h */
    public int f7606h;

    /* renamed from: i */
    public int f7607i;

    /* renamed from: m */
    public final g1 f7608m;

    /* renamed from: n */
    public boolean f7609n;

    /* renamed from: o */
    public boolean f7610o;

    /* renamed from: p */
    public BitSet f7611p;

    /* renamed from: q */
    public int f7612q;

    /* renamed from: r */
    public int f7613r;

    /* renamed from: s */
    public final s3 f7614s;

    /* renamed from: t */
    public final int f7615t;

    /* renamed from: u */
    public boolean f7616u;

    /* renamed from: v */
    public boolean f7617v;

    /* renamed from: w */
    public SavedState f7618w;

    /* renamed from: x */
    public int f7619x;

    /* renamed from: y */
    public final Rect f7620y;

    /* renamed from: z */
    public final q3 f7621z;

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: h */
        public u3 f7622h;

        /* renamed from: i */
        public boolean f7623i;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int e() {
            u3 u3Var = this.f7622h;
            if (u3Var == null) {
                return -1;
            }
            return u3Var.f7930e;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        this.f7602d = -1;
        this.f7609n = false;
        this.f7610o = false;
        this.f7612q = -1;
        this.f7613r = Integer.MIN_VALUE;
        this.f7614s = new s3();
        this.f7615t = 2;
        this.f7620y = new Rect();
        this.f7621z = new q3(this);
        this.A = false;
        this.B = true;
        this.D = new p3(this);
        q2 properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i16, i17);
        int i18 = properties.f7881a;
        if (i18 != 0 && i18 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i18 != this.f7606h) {
            this.f7606h = i18;
            t1 t1Var = this.f7604f;
            this.f7604f = this.f7605g;
            this.f7605g = t1Var;
            requestLayout();
        }
        Q(properties.f7882b);
        boolean z16 = properties.f7883c;
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f7618w;
        if (savedState != null && savedState.f7635n != z16) {
            savedState.f7635n = z16;
        }
        this.f7609n = z16;
        requestLayout();
        this.f7608m = new g1();
        this.f7604f = t1.a(this, this.f7606h);
        this.f7605g = t1.a(this, 1 - this.f7606h);
    }

    public final int A(int i16) {
        int i17 = this.f7603e[0].i(i16);
        for (int i18 = 1; i18 < this.f7602d; i18++) {
            int i19 = this.f7603e[i18].i(i16);
            if (i19 > i17) {
                i17 = i19;
            }
        }
        return i17;
    }

    public final int B(int i16) {
        int iL = this.f7603e[0].l(i16);
        for (int i17 = 1; i17 < this.f7602d; i17++) {
            int iL2 = this.f7603e[i17].l(i16);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(int r8, int r9, int r10) {
        /*
            r7 = this;
            boolean r0 = r7.f7610o
            if (r0 == 0) goto L9
            int r0 = r7.z()
            goto Ld
        L9:
            int r0 = r7.y()
        Ld:
            r1 = 8
            if (r10 != r1) goto L1a
            if (r8 >= r9) goto L16
            int r2 = r9 + 1
            goto L1c
        L16:
            int r2 = r8 + 1
            r3 = r9
            goto L1d
        L1a:
            int r2 = r8 + r9
        L1c:
            r3 = r8
        L1d:
            androidx.recyclerview.widget.s3 r4 = r7.f7614s
            r4.f(r3)
            r5 = 1
            if (r10 == r5) goto L36
            r6 = 2
            if (r10 == r6) goto L32
            if (r10 == r1) goto L2b
            goto L39
        L2b:
            r4.h(r8, r5)
            r4.g(r9, r5)
            goto L39
        L32:
            r4.h(r8, r9)
            goto L39
        L36:
            r4.g(r8, r9)
        L39:
            if (r2 > r0) goto L3c
            return
        L3c:
            boolean r8 = r7.f7610o
            if (r8 == 0) goto L45
            int r8 = r7.y()
            goto L49
        L45:
            int r8 = r7.z()
        L49:
            if (r3 > r8) goto L4e
            r7.requestLayout()
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.C(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View D() {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.D():android.view.View");
    }

    public boolean E() {
        return getLayoutDirection() == 1;
    }

    public final void F(View view, int i16, int i17, boolean z16) {
        Rect rect = this.f7620y;
        calculateItemDecorationsForChild(view, rect);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iU = U(i16, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int iU2 = U(i17, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect.bottom);
        if (z16 ? shouldReMeasureChild(view, iU, iU2, layoutParams) : shouldMeasureChild(view, iU, iU2, layoutParams)) {
            view.measure(iU, iU2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:417:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0423  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(androidx.recyclerview.widget.w2 r17, androidx.recyclerview.widget.e3 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.G(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3, boolean):void");
    }

    public final boolean H(int i16) {
        if (this.f7606h == 0) {
            return (i16 == -1) != this.f7610o;
        }
        return ((i16 == -1) == this.f7610o) == E();
    }

    public void I(int i16, e3 e3Var) {
        int iY;
        int i17;
        if (i16 > 0) {
            iY = z();
            i17 = 1;
        } else {
            iY = y();
            i17 = -1;
        }
        g1 g1Var = this.f7608m;
        g1Var.f7743a = true;
        S(iY, e3Var);
        P(i17);
        g1Var.f7745c = iY + g1Var.f7746d;
        g1Var.f7744b = Math.abs(i16);
    }

    public final void J(w2 w2Var, g1 g1Var) {
        if (!g1Var.f7743a || g1Var.f7751i) {
            return;
        }
        if (g1Var.f7744b == 0) {
            if (g1Var.f7747e == -1) {
                K(w2Var, g1Var.f7749g);
                return;
            } else {
                L(w2Var, g1Var.f7748f);
                return;
            }
        }
        int i16 = 1;
        if (g1Var.f7747e == -1) {
            int i17 = g1Var.f7748f;
            int iL = this.f7603e[0].l(i17);
            while (i16 < this.f7602d) {
                int iL2 = this.f7603e[i16].l(i17);
                if (iL2 > iL) {
                    iL = iL2;
                }
                i16++;
            }
            int i18 = i17 - iL;
            K(w2Var, i18 < 0 ? g1Var.f7749g : g1Var.f7749g - Math.min(i18, g1Var.f7744b));
            return;
        }
        int i19 = g1Var.f7749g;
        int i26 = this.f7603e[0].i(i19);
        while (i16 < this.f7602d) {
            int i27 = this.f7603e[i16].i(i19);
            if (i27 < i26) {
                i26 = i27;
            }
            i16++;
        }
        int i28 = i26 - g1Var.f7749g;
        L(w2Var, i28 < 0 ? g1Var.f7748f : Math.min(i28, g1Var.f7744b) + g1Var.f7748f);
    }

    public final void K(w2 w2Var, int i16) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f7604f.e(childAt) < i16 || this.f7604f.o(childAt) < i16) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f7623i) {
                for (int i17 = 0; i17 < this.f7602d; i17++) {
                    if (this.f7603e[i17].f7926a.size() == 1) {
                        return;
                    }
                }
                for (int i18 = 0; i18 < this.f7602d; i18++) {
                    this.f7603e[i18].m();
                }
            } else if (layoutParams.f7622h.f7926a.size() == 1) {
                return;
            } else {
                layoutParams.f7622h.m();
            }
            removeAndRecycleView(childAt, w2Var);
        }
    }

    public final void L(w2 w2Var, int i16) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f7604f.b(childAt) > i16 || this.f7604f.n(childAt) > i16) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f7623i) {
                for (int i17 = 0; i17 < this.f7602d; i17++) {
                    if (this.f7603e[i17].f7926a.size() == 1) {
                        return;
                    }
                }
                for (int i18 = 0; i18 < this.f7602d; i18++) {
                    this.f7603e[i18].n();
                }
            } else if (layoutParams.f7622h.f7926a.size() == 1) {
                return;
            } else {
                layoutParams.f7622h.n();
            }
            removeAndRecycleView(childAt, w2Var);
        }
    }

    public final void M() {
        if (this.f7606h == 1 || !E()) {
            this.f7610o = this.f7609n;
        } else {
            this.f7610o = !this.f7609n;
        }
    }

    public int N(int i16, w2 w2Var, e3 e3Var) {
        if (getChildCount() == 0 || i16 == 0) {
            return 0;
        }
        I(i16, e3Var);
        g1 g1Var = this.f7608m;
        int iR = r(w2Var, g1Var, e3Var);
        if (g1Var.f7744b >= iR) {
            i16 = i16 < 0 ? -iR : iR;
        }
        this.f7604f.p(-i16);
        this.f7616u = this.f7610o;
        g1Var.f7744b = 0;
        J(w2Var, g1Var);
        return i16;
    }

    public void O(int i16, int i17) {
        SavedState savedState = this.f7618w;
        if (savedState != null) {
            savedState.f7631g = null;
            savedState.f7630f = 0;
            savedState.f7628d = -1;
            savedState.f7629e = -1;
        }
        this.f7612q = i16;
        this.f7613r = i17;
        requestLayout();
    }

    public final void P(int i16) {
        g1 g1Var = this.f7608m;
        g1Var.f7747e = i16;
        g1Var.f7746d = this.f7610o != (i16 == -1) ? -1 : 1;
    }

    public void Q(int i16) {
        assertNotInLayoutOrScroll(null);
        if (i16 != this.f7602d) {
            s3 s3Var = this.f7614s;
            int[] iArr = s3Var.f7904a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            s3Var.f7905b = null;
            requestLayout();
            this.f7602d = i16;
            this.f7611p = new BitSet(this.f7602d);
            this.f7603e = new u3[this.f7602d];
            for (int i17 = 0; i17 < this.f7602d; i17++) {
                this.f7603e[i17] = new u3(this, i17);
            }
            requestLayout();
        }
    }

    public final void R(int i16, int i17) {
        for (int i18 = 0; i18 < this.f7602d; i18++) {
            if (!this.f7603e[i18].f7926a.isEmpty()) {
                T(this.f7603e[i18], i16, i17);
            }
        }
    }

    public final void S(int i16, e3 e3Var) {
        int iL;
        int iL2;
        int i17;
        g1 g1Var = this.f7608m;
        boolean z16 = false;
        g1Var.f7744b = 0;
        g1Var.f7745c = i16;
        if (!isSmoothScrolling() || (i17 = e3Var.f7697a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.f7610o == (i17 < i16)) {
                iL = this.f7604f.l();
                iL2 = 0;
            } else {
                iL2 = this.f7604f.l();
                iL = 0;
            }
        }
        if (getClipToPadding()) {
            g1Var.f7748f = this.f7604f.k() - iL2;
            g1Var.f7749g = this.f7604f.g() + iL;
        } else {
            g1Var.f7749g = this.f7604f.f() + iL;
            g1Var.f7748f = -iL2;
        }
        g1Var.f7750h = false;
        g1Var.f7743a = true;
        if (this.f7604f.i() == 0 && this.f7604f.f() == 0) {
            z16 = true;
        }
        g1Var.f7751i = z16;
    }

    public final void T(u3 u3Var, int i16, int i17) {
        int i18 = u3Var.f7929d;
        int i19 = u3Var.f7930e;
        if (i16 == -1) {
            int i26 = u3Var.f7927b;
            if (i26 == Integer.MIN_VALUE) {
                u3Var.c();
                i26 = u3Var.f7927b;
            }
            if (i26 + i18 <= i17) {
                this.f7611p.set(i19, false);
                return;
            }
            return;
        }
        int i27 = u3Var.f7928c;
        if (i27 == Integer.MIN_VALUE) {
            u3Var.b();
            i27 = u3Var.f7928c;
        }
        if (i27 - i18 >= i17) {
            this.f7611p.set(i19, false);
        }
    }

    public final int U(int i16, int i17, int i18) {
        if (i17 == 0 && i18 == 0) {
            return i16;
        }
        int mode = View.MeasureSpec.getMode(i16);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i16) - i17) - i18), mode) : i16;
    }

    @Override // androidx.recyclerview.widget.c3
    public PointF a(int i16) {
        int iM = m(i16);
        PointF pointF = new PointF();
        if (iM == 0) {
            return null;
        }
        if (this.f7606h == 0) {
            pointF.x = iM;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iM;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f7618w == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollHorizontally */
    public boolean getF92972n() {
        return this.f7606h == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return this.f7606h == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i16, int i17, e3 e3Var, p2 p2Var) {
        g1 g1Var;
        int i18;
        int iL;
        if (this.f7606h != 0) {
            i16 = i17;
        }
        if (getChildCount() == 0 || i16 == 0) {
            return;
        }
        I(i16, e3Var);
        int[] iArr = this.C;
        if (iArr == null || iArr.length < this.f7602d) {
            this.C = new int[this.f7602d];
        }
        int i19 = 0;
        int i26 = 0;
        while (true) {
            int i27 = this.f7602d;
            g1Var = this.f7608m;
            if (i19 >= i27) {
                break;
            }
            if (g1Var.f7746d == -1) {
                i18 = g1Var.f7748f;
                iL = this.f7603e[i19].l(i18);
            } else {
                i18 = this.f7603e[i19].i(g1Var.f7749g);
                iL = g1Var.f7749g;
            }
            int i28 = i18 - iL;
            if (i28 >= 0) {
                this.C[i26] = i28;
                i26++;
            }
            i19++;
        }
        Arrays.sort(this.C, 0, i26);
        for (int i29 = 0; i29 < i26; i29++) {
            int i36 = g1Var.f7745c;
            if (!(i36 >= 0 && i36 < e3Var.b())) {
                return;
            }
            ((p0) p2Var).a(g1Var.f7745c, this.C[i29]);
            g1Var.f7745c += g1Var.f7746d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(e3 e3Var) {
        return o(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(e3 e3Var) {
        return p(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(e3 e3Var) {
        return q(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(e3 e3Var) {
        return o(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(e3 e3Var) {
        return p(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(e3 e3Var) {
        return q(e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.f7606h == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getColumnCountForAccessibility(w2 w2Var, e3 e3Var) {
        return this.f7606h == 1 ? this.f7602d : super.getColumnCountForAccessibility(w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getRowCountForAccessibility(w2 w2Var, e3 e3Var) {
        return this.f7606h == 0 ? this.f7602d : super.getRowCountForAccessibility(w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return this.f7615t != 0;
    }

    public final int m(int i16) {
        if (getChildCount() == 0) {
            return this.f7610o ? 1 : -1;
        }
        return (i16 < y()) != this.f7610o ? -1 : 1;
    }

    public boolean n() {
        int iY;
        int iZ;
        if (getChildCount() == 0 || this.f7615t == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f7610o) {
            iY = z();
            iZ = y();
        } else {
            iY = y();
            iZ = z();
        }
        s3 s3Var = this.f7614s;
        if (iY == 0 && D() != null) {
            int[] iArr = s3Var.f7904a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            s3Var.f7905b = null;
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.A) {
            return false;
        }
        int i16 = this.f7610o ? -1 : 1;
        int i17 = iZ + 1;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemD = s3Var.d(iY, i17, i16, true);
        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemD == null) {
            this.A = false;
            s3Var.c(i17);
            return false;
        }
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemD2 = s3Var.d(iY, staggeredGridLayoutManager$LazySpanLookup$FullSpanItemD.f7624d, i16 * (-1), true);
        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemD2 == null) {
            s3Var.c(staggeredGridLayoutManager$LazySpanLookup$FullSpanItemD.f7624d);
        } else {
            s3Var.c(staggeredGridLayoutManager$LazySpanLookup$FullSpanItemD2.f7624d + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    public final int o(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        t1 t1Var = this.f7604f;
        boolean z16 = this.B;
        return k3.a(e3Var, t1Var, t(!z16), s(!z16), this, this.B);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenHorizontal(int i16) {
        super.offsetChildrenHorizontal(i16);
        for (int i17 = 0; i17 < this.f7602d; i17++) {
            u3 u3Var = this.f7603e[i17];
            int i18 = u3Var.f7927b;
            if (i18 != Integer.MIN_VALUE) {
                u3Var.f7927b = i18 + i16;
            }
            int i19 = u3Var.f7928c;
            if (i19 != Integer.MIN_VALUE) {
                u3Var.f7928c = i19 + i16;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenVertical(int i16) {
        super.offsetChildrenVertical(i16);
        for (int i17 = 0; i17 < this.f7602d; i17++) {
            u3 u3Var = this.f7603e[i17];
            int i18 = u3Var.f7927b;
            if (i18 != Integer.MIN_VALUE) {
                u3Var.f7927b = i18 + i16;
            }
            int i19 = u3Var.f7928c;
            if (i19 != Integer.MIN_VALUE) {
                u3Var.f7928c = i19 + i16;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, w2 w2Var) {
        super.onDetachedFromWindow(recyclerView, w2Var);
        removeCallbacks(this.D);
        for (int i16 = 0; i16 < this.f7602d; i16++) {
            this.f7603e[i16].d();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x003d  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r10, int r11, androidx.recyclerview.widget.w2 r12, androidx.recyclerview.widget.e3 r13) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.w2, androidx.recyclerview.widget.e3):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewT = t(false);
            View viewS = s(false);
            if (viewT == null || viewS == null) {
                return;
            }
            int position = getPosition(viewT);
            int position2 = getPosition(viewS);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfoForItem(w2 w2Var, e3 e3Var, View view, h4.l lVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, lVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        if (this.f7606h == 0) {
            int iE = layoutParams2.e();
            boolean z16 = layoutParams2.f7623i;
            lVar.o(h4.k.a(iE, z16 ? this.f7602d : 1, -1, -1, z16, false));
        } else {
            int iE2 = layoutParams2.e();
            boolean z17 = layoutParams2.f7623i;
            lVar.o(h4.k.a(-1, -1, iE2, z17 ? this.f7602d : 1, z17, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i16, int i17) {
        C(i16, i17, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        s3 s3Var = this.f7614s;
        int[] iArr = s3Var.f7904a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        s3Var.f7905b = null;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i16, int i17, int i18) {
        C(i16, i17, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i16, int i17) {
        C(i16, i17, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i16, int i17, Object obj) {
        C(i16, i17, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        G(w2Var, e3Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
        this.f7612q = -1;
        this.f7613r = Integer.MIN_VALUE;
        this.f7618w = null;
        this.f7621z.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f7618w = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        int iL;
        int iK;
        int[] iArr;
        SavedState savedState = this.f7618w;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f7635n = this.f7609n;
        savedState2.f7636o = this.f7616u;
        savedState2.f7637p = this.f7617v;
        s3 s3Var = this.f7614s;
        if (s3Var == null || (iArr = s3Var.f7904a) == null) {
            savedState2.f7632h = 0;
        } else {
            savedState2.f7633i = iArr;
            savedState2.f7632h = iArr.length;
            savedState2.f7634m = s3Var.f7905b;
        }
        if (getChildCount() > 0) {
            savedState2.f7628d = this.f7616u ? z() : y();
            View viewS = this.f7610o ? s(true) : t(true);
            savedState2.f7629e = viewS != null ? getPosition(viewS) : -1;
            int i16 = this.f7602d;
            savedState2.f7630f = i16;
            savedState2.f7631g = new int[i16];
            for (int i17 = 0; i17 < this.f7602d; i17++) {
                if (this.f7616u) {
                    iL = this.f7603e[i17].i(Integer.MIN_VALUE);
                    if (iL != Integer.MIN_VALUE) {
                        iK = this.f7604f.g();
                        iL -= iK;
                    }
                } else {
                    iL = this.f7603e[i17].l(Integer.MIN_VALUE);
                    if (iL != Integer.MIN_VALUE) {
                        iK = this.f7604f.k();
                        iL -= iK;
                    }
                }
                savedState2.f7631g[i17] = iL;
            }
        } else {
            savedState2.f7628d = -1;
            savedState2.f7629e = -1;
            savedState2.f7630f = 0;
        }
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i16) {
        if (i16 == 0) {
            n();
        }
    }

    public final int p(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        t1 t1Var = this.f7604f;
        boolean z16 = this.B;
        return k3.b(e3Var, t1Var, t(!z16), s(!z16), this, this.B, this.f7610o);
    }

    public final int q(e3 e3Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        t1 t1Var = this.f7604f;
        boolean z16 = this.B;
        return k3.c(e3Var, t1Var, t(!z16), s(!z16), this, this.B);
    }

    /* JADX WARN: Removed duplicated region for block: B:362:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0386  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int r(androidx.recyclerview.widget.w2 r21, androidx.recyclerview.widget.g1 r22, androidx.recyclerview.widget.e3 r23) {
        /*
            Method dump skipped, instructions count: 971
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.r(androidx.recyclerview.widget.w2, androidx.recyclerview.widget.g1, androidx.recyclerview.widget.e3):int");
    }

    public View s(boolean z16) {
        int iK = this.f7604f.k();
        int iG = this.f7604f.g();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iE = this.f7604f.e(childAt);
            int iB = this.f7604f.b(childAt);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z16) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        return N(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        SavedState savedState = this.f7618w;
        if (savedState != null && savedState.f7628d != i16) {
            savedState.f7631g = null;
            savedState.f7630f = 0;
            savedState.f7628d = -1;
            savedState.f7629e = -1;
        }
        this.f7612q = i16;
        this.f7613r = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        return N(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i16, int i17) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f7606h == 1) {
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i17, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i16, (this.f7607i * this.f7602d) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i16, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i17, (this.f7607i * this.f7602d) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        l1 l1Var = new l1(recyclerView.getContext());
        l1Var.f7684a = i16;
        startSmoothScroll(l1Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.f7618w == null;
    }

    public View t(boolean z16) {
        int iK = this.f7604f.k();
        int iG = this.f7604f.g();
        int childCount = getChildCount();
        View view = null;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            int iE = this.f7604f.e(childAt);
            if (this.f7604f.b(childAt) > iK && iE < iG) {
                if (iE >= iK || !z16) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public int[] u(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f7602d];
        } else if (iArr.length < this.f7602d) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f7602d + ", array size:" + iArr.length);
        }
        for (int i16 = 0; i16 < this.f7602d; i16++) {
            u3 u3Var = this.f7603e[i16];
            iArr[i16] = u3Var.f7931f.f7609n ? u3Var.h(r4.size() - 1, -1, false) : u3Var.h(0, u3Var.f7926a.size(), false);
        }
        return iArr;
    }

    public int[] v(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f7602d];
        } else if (iArr.length < this.f7602d) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f7602d + ", array size:" + iArr.length);
        }
        for (int i16 = 0; i16 < this.f7602d; i16++) {
            u3 u3Var = this.f7603e[i16];
            iArr[i16] = u3Var.f7931f.f7609n ? u3Var.h(0, u3Var.f7926a.size(), false) : u3Var.h(r4.size() - 1, -1, false);
        }
        return iArr;
    }

    public final void w(w2 w2Var, e3 e3Var, boolean z16) {
        int iG;
        int iA = A(Integer.MIN_VALUE);
        if (iA != Integer.MIN_VALUE && (iG = this.f7604f.g() - iA) > 0) {
            int i16 = iG - (-N(-iG, w2Var, e3Var));
            if (!z16 || i16 <= 0) {
                return;
            }
            this.f7604f.p(i16);
        }
    }

    public final void x(w2 w2Var, e3 e3Var, boolean z16) {
        int iK;
        int iB = B(Integer.MAX_VALUE);
        if (iB != Integer.MAX_VALUE && (iK = iB - this.f7604f.k()) > 0) {
            int iN = iK - N(iK, w2Var, e3Var);
            if (!z16 || iN <= 0) {
                return;
            }
            this.f7604f.p(-iN);
        }
    }

    public int y() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public int z() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new t3();

        /* renamed from: d */
        public int f7628d;

        /* renamed from: e */
        public int f7629e;

        /* renamed from: f */
        public int f7630f;

        /* renamed from: g */
        public int[] f7631g;

        /* renamed from: h */
        public int f7632h;

        /* renamed from: i */
        public int[] f7633i;

        /* renamed from: m */
        public List f7634m;

        /* renamed from: n */
        public boolean f7635n;

        /* renamed from: o */
        public boolean f7636o;

        /* renamed from: p */
        public boolean f7637p;

        public SavedState(Parcel parcel) {
            this.f7628d = parcel.readInt();
            this.f7629e = parcel.readInt();
            int i16 = parcel.readInt();
            this.f7630f = i16;
            if (i16 > 0) {
                int[] iArr = new int[i16];
                this.f7631g = iArr;
                parcel.readIntArray(iArr);
            }
            int i17 = parcel.readInt();
            this.f7632h = i17;
            if (i17 > 0) {
                int[] iArr2 = new int[i17];
                this.f7633i = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f7635n = parcel.readInt() == 1;
            this.f7636o = parcel.readInt() == 1;
            this.f7637p = parcel.readInt() == 1;
            this.f7634m = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f7628d);
            parcel.writeInt(this.f7629e);
            parcel.writeInt(this.f7630f);
            if (this.f7630f > 0) {
                parcel.writeIntArray(this.f7631g);
            }
            parcel.writeInt(this.f7632h);
            if (this.f7632h > 0) {
                parcel.writeIntArray(this.f7633i);
            }
            parcel.writeInt(this.f7635n ? 1 : 0);
            parcel.writeInt(this.f7636o ? 1 : 0);
            parcel.writeInt(this.f7637p ? 1 : 0);
            parcel.writeList(this.f7634m);
        }

        public SavedState(SavedState savedState) {
            this.f7630f = savedState.f7630f;
            this.f7628d = savedState.f7628d;
            this.f7629e = savedState.f7629e;
            this.f7631g = savedState.f7631g;
            this.f7632h = savedState.f7632h;
            this.f7633i = savedState.f7633i;
            this.f7635n = savedState.f7635n;
            this.f7636o = savedState.f7636o;
            this.f7637p = savedState.f7637p;
            this.f7634m = savedState.f7634m;
        }
    }

    public StaggeredGridLayoutManager(int i16, int i17) {
        this.f7602d = -1;
        this.f7609n = false;
        this.f7610o = false;
        this.f7612q = -1;
        this.f7613r = Integer.MIN_VALUE;
        this.f7614s = new s3();
        this.f7615t = 2;
        this.f7620y = new Rect();
        this.f7621z = new q3(this);
        this.A = false;
        this.B = true;
        this.D = new p3(this);
        this.f7606h = i17;
        Q(i16);
        this.f7608m = new g1();
        this.f7604f = t1.a(this, this.f7606h);
        this.f7605g = t1.a(this, 1 - this.f7606h);
    }
}
