package jm3;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.d3;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.v1;

/* loaded from: classes13.dex */
public final class a0 extends v1 {

    /* renamed from: f, reason: collision with root package name */
    public final int f281246f;

    /* renamed from: h, reason: collision with root package name */
    public v f281248h;

    /* renamed from: i, reason: collision with root package name */
    public t1 f281249i;

    /* renamed from: j, reason: collision with root package name */
    public RecyclerView f281250j;

    /* renamed from: g, reason: collision with root package name */
    public int f281247g = -1;

    /* renamed from: k, reason: collision with root package name */
    public final z f281251k = new z(this);

    /* renamed from: l, reason: collision with root package name */
    public final y f281252l = new y(this);

    public a0(int i16) {
        this.f281246f = i16;
    }

    @Override // androidx.recyclerview.widget.o3
    public void b(RecyclerView recyclerView) {
        c2 adapter;
        c2 adapter2;
        super.b(recyclerView);
        RecyclerView recyclerView2 = this.f281250j;
        z zVar = this.f281251k;
        if (recyclerView2 != null) {
            recyclerView2.U0(zVar);
        }
        RecyclerView recyclerView3 = this.f281250j;
        y yVar = this.f281252l;
        if (recyclerView3 != null && (adapter2 = recyclerView3.getAdapter()) != null) {
            adapter2.unregisterAdapterDataObserver(yVar);
        }
        this.f281250j = recyclerView;
        if (recyclerView != null) {
            recyclerView.f(zVar);
        }
        RecyclerView recyclerView4 = this.f281250j;
        if (recyclerView4 == null || (adapter = recyclerView4.getAdapter()) == null) {
            return;
        }
        adapter.registerAdapterDataObserver(yVar);
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int[] c(RecyclerView.LayoutManager layoutManager, View targetView) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        kotlin.jvm.internal.o.g(targetView, "targetView");
        int[] iArr = new int[2];
        t1 t1VarM = m(layoutManager);
        int iE = t1VarM.e(targetView);
        int iK = t1VarM.k();
        if (this.f281247g > 0) {
            iK += this.f281246f;
        }
        iArr[1] = iE - iK;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.o3
    public d3 d(RecyclerView.LayoutManager layoutManager) {
        return e(layoutManager);
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        View viewN = n(layoutManager, m(layoutManager));
        ViewGroup.LayoutParams layoutParams = viewN != null ? viewN.getLayoutParams() : null;
        RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
        int iA = layoutParams2 != null ? layoutParams2.a() : -1;
        int i16 = this.f281247g;
        if (i16 == 0 && iA == 1) {
            return null;
        }
        if (i16 != iA) {
            this.f281247g = iA;
            v vVar = this.f281248h;
            if (vVar != null) {
                vVar.onPageSelected(iA);
            }
        }
        return viewN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0050, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int g(androidx.recyclerview.widget.RecyclerView.LayoutManager r7, int r8, int r9) {
        /*
            r6 = this;
            java.lang.String r8 = "layoutManager"
            kotlin.jvm.internal.o.g(r7, r8)
            int r8 = r7.getItemCount()
            r0 = -1
            if (r8 != 0) goto Ld
            return r0
        Ld:
            androidx.recyclerview.widget.t1 r1 = r6.m(r7)
            android.view.View r1 = r6.n(r7, r1)
            if (r1 != 0) goto L18
            return r0
        L18:
            int r1 = r7.getPosition(r1)
            if (r1 != r0) goto L1f
            return r0
        L1f:
            r2 = 0
            r3 = 1
            if (r9 <= 0) goto L25
            r9 = r3
            goto L26
        L25:
            r9 = r2
        L26:
            boolean r4 = r7 instanceof androidx.recyclerview.widget.c3
            if (r4 == 0) goto L43
            androidx.recyclerview.widget.c3 r7 = (androidx.recyclerview.widget.c3) r7
            int r4 = r8 + (-1)
            android.graphics.PointF r7 = r7.a(r4)
            if (r7 == 0) goto L43
            float r4 = r7.x
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L41
            float r7 = r7.y
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 >= 0) goto L43
        L41:
            r7 = r3
            goto L44
        L43:
            r7 = r2
        L44:
            int r4 = r6.f281247g
            if (r1 == r4) goto L49
            goto L55
        L49:
            if (r7 == 0) goto L4e
            if (r9 == 0) goto L50
            goto L53
        L4e:
            if (r9 == 0) goto L53
        L50:
            int r1 = r1 + 1
            goto L55
        L53:
            int r1 = r1 + (-1)
        L55:
            if (r4 == r0) goto L63
            int r4 = r4 + r3
            int r7 = java.lang.Math.min(r1, r4)
            int r1 = r6.f281247g
            int r1 = r1 - r3
            int r1 = java.lang.Math.max(r7, r1)
        L63:
            int r7 = r6.f281246f
            if (r7 <= 0) goto L72
            if (r9 != 0) goto L72
            if (r1 != r3) goto L72
            int r7 = r6.f281247g
            if (r7 == r0) goto L71
            if (r7 != 0) goto L72
        L71:
            r1 = r2
        L72:
            if (r1 >= 0) goto L75
            goto L76
        L75:
            r2 = r1
        L76:
            if (r2 < r8) goto L7a
            int r2 = r8 + (-1)
        L7a:
            int r7 = r6.f281247g
            if (r2 == r7) goto L87
            r6.f281247g = r2
            jm3.v r7 = r6.f281248h
            if (r7 == 0) goto L87
            r7.onPageSelected(r2)
        L87:
            int r7 = r6.f281247g
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jm3.a0.g(androidx.recyclerview.widget.RecyclerView$LayoutManager, int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.recyclerview.widget.t1 m(androidx.recyclerview.widget.RecyclerView.LayoutManager r2) {
        /*
            r1 = this;
            androidx.recyclerview.widget.t1 r0 = r1.f281249i
            if (r0 == 0) goto Lb
            kotlin.jvm.internal.o.d(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.f7911a
            if (r0 == r2) goto L12
        Lb:
            androidx.recyclerview.widget.s1 r0 = new androidx.recyclerview.widget.s1
            r0.<init>(r2)
            r1.f281249i = r0
        L12:
            androidx.recyclerview.widget.t1 r2 = r1.f281249i
            kotlin.jvm.internal.o.d(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jm3.a0.m(androidx.recyclerview.widget.RecyclerView$LayoutManager):androidx.recyclerview.widget.t1");
    }

    public final View n(RecyclerView.LayoutManager layoutManager, t1 t1Var) {
        int childCount;
        int iAbs;
        View view = null;
        if (layoutManager == null || (childCount = layoutManager.getChildCount()) == 0) {
            return null;
        }
        int iK = t1Var.k();
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = layoutManager.getChildAt(i17);
            if (childAt != null && layoutManager.getPosition(childAt) != 0 && (iAbs = Math.abs(t1Var.e(childAt) - iK)) < i16) {
                view = childAt;
                i16 = iAbs;
            }
        }
        return view;
    }
}
