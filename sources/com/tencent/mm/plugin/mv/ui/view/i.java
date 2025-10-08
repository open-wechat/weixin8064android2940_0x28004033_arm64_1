package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public class i extends androidx.recyclerview.widget.v1 {

    /* renamed from: f, reason: collision with root package name */
    public androidx.recyclerview.widget.t1 f143044f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.recyclerview.widget.t1 f143045g;

    /* renamed from: h, reason: collision with root package name */
    public RecyclerView f143046h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f143048j;

    /* renamed from: n, reason: collision with root package name */
    public a f143052n;

    /* renamed from: o, reason: collision with root package name */
    public b f143053o;

    /* renamed from: p, reason: collision with root package name */
    public c f143054p;

    /* renamed from: i, reason: collision with root package name */
    public final float f143047i = 50.0f;

    /* renamed from: k, reason: collision with root package name */
    public final h f143049k = new h(this);

    /* renamed from: l, reason: collision with root package name */
    public final g f143050l = new g(this);

    /* renamed from: m, reason: collision with root package name */
    public int f143051m = -1;

    @Override // androidx.recyclerview.widget.o3
    public void b(RecyclerView recyclerView) {
        androidx.recyclerview.widget.c2 adapter;
        androidx.recyclerview.widget.c2 adapter2;
        super.b(recyclerView);
        RecyclerView recyclerView2 = this.f143046h;
        h hVar = this.f143049k;
        if (recyclerView2 != null) {
            recyclerView2.U0(hVar);
        }
        RecyclerView recyclerView3 = this.f143046h;
        g gVar = this.f143050l;
        if (recyclerView3 != null && (adapter2 = recyclerView3.getAdapter()) != null) {
            adapter2.unregisterAdapterDataObserver(gVar);
        }
        this.f143046h = recyclerView;
        if (recyclerView != null) {
            recyclerView.f(hVar);
        }
        RecyclerView recyclerView4 = this.f143046h;
        if (recyclerView4 != null && (adapter = recyclerView4.getAdapter()) != null) {
            adapter.registerAdapterDataObserver(gVar);
        }
        n();
    }

    @Override // androidx.recyclerview.widget.o3
    public androidx.recyclerview.widget.d3 d(RecyclerView.LayoutManager layoutManager) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        if (!(layoutManager instanceof androidx.recyclerview.widget.c3)) {
            return null;
        }
        RecyclerView recyclerView = this.f143046h;
        return new d(this, layoutManager, recyclerView != null ? recyclerView.getContext() : null);
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) {
        View viewF = super.f(layoutManager);
        ViewGroup.LayoutParams layoutParams = viewF != null ? viewF.getLayoutParams() : null;
        RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
        int iA = layoutParams2 != null ? layoutParams2.a() : -1;
        if (this.f143051m != iA) {
            this.f143051m = iA;
            a aVar = this.f143052n;
            if (aVar != null) {
                aVar.onPageSelected(iA);
            }
        }
        return viewF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        androidx.recyclerview.widget.t1 t1Var;
        int i18;
        int i19;
        PointF pointFA;
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        if (layoutManager.getF116385r()) {
            androidx.recyclerview.widget.t1 t1Var2 = this.f143044f;
            if (t1Var2 == null || t1Var2.f7911a != layoutManager) {
                this.f143044f = new androidx.recyclerview.widget.s1(layoutManager);
            }
            t1Var = this.f143044f;
            kotlin.jvm.internal.o.d(t1Var);
        } else {
            androidx.recyclerview.widget.t1 t1Var3 = this.f143045g;
            if (t1Var3 == null || t1Var3.f7911a != layoutManager) {
                this.f143045g = new androidx.recyclerview.widget.r1(layoutManager);
            }
            t1Var = this.f143045g;
            kotlin.jvm.internal.o.d(t1Var);
        }
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount != 0) {
            int iK = layoutManager.getClipToPadding() ? t1Var.k() + (t1Var.l() / 2) : t1Var.f() / 2;
            int i26 = Integer.MAX_VALUE;
            for (int i27 = 0; i27 < childCount; i27++) {
                View childAt = layoutManager.getChildAt(i27);
                int iAbs = Math.abs((t1Var.e(childAt) + (t1Var.c(childAt) / 2)) - iK);
                if (iAbs < i26) {
                    view = childAt;
                    i26 = iAbs;
                }
            }
        }
        if (view == null) {
            return -1;
        }
        int position = layoutManager.getPosition(view);
        if (t1Var.e(view) < t1Var.k()) {
            i19 = position + 1;
            i18 = position;
        } else {
            i18 = position - 1;
            i19 = position;
        }
        if (position == -1) {
            return -1;
        }
        boolean z16 = !layoutManager.canScrollHorizontally() ? i17 <= 0 : i16 <= 0;
        if (!((layoutManager instanceof androidx.recyclerview.widget.c3) && (pointFA = ((androidx.recyclerview.widget.c3) layoutManager).a(itemCount + (-1))) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) ? z16 : !z16) {
            i18 = i19;
        }
        int i28 = i18 >= 0 ? i18 : 0;
        if (i28 >= itemCount) {
            i28 = itemCount - 1;
        }
        if (i28 != this.f143051m) {
            this.f143051m = i28;
            a aVar = this.f143052n;
            if (aVar != null) {
                aVar.onPageSelected(i28);
            }
        }
        return this.f143051m;
    }

    public final void n() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        View viewF;
        b bVar;
        if (this.f143053o == null || (recyclerView = this.f143046h) == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        if ((iArrC[0] == 0 || iArrC[1] == 0) && (bVar = this.f143053o) != null) {
            bVar.a(this.f143051m);
        }
    }
}
