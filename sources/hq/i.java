package hq;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.c3;
import androidx.recyclerview.widget.d3;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.v1;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public class i extends v1 {

    /* renamed from: f, reason: collision with root package name */
    public t1 f264321f;

    /* renamed from: g, reason: collision with root package name */
    public t1 f264322g;

    /* renamed from: h, reason: collision with root package name */
    public RecyclerView f264323h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f264325j;

    /* renamed from: n, reason: collision with root package name */
    public a f264329n;

    /* renamed from: o, reason: collision with root package name */
    public b f264330o;

    /* renamed from: p, reason: collision with root package name */
    public c f264331p;

    /* renamed from: i, reason: collision with root package name */
    public float f264324i = 50.0f;

    /* renamed from: k, reason: collision with root package name */
    public final h f264326k = new h(this);

    /* renamed from: l, reason: collision with root package name */
    public final g f264327l = new g(this);

    /* renamed from: m, reason: collision with root package name */
    public int f264328m = -1;

    @Override // androidx.recyclerview.widget.o3
    public void b(RecyclerView recyclerView) {
        c2 adapter;
        c2 adapter2;
        super.b(recyclerView);
        RecyclerView recyclerView2 = this.f264323h;
        h hVar = this.f264326k;
        if (recyclerView2 != null) {
            recyclerView2.U0(hVar);
        }
        RecyclerView recyclerView3 = this.f264323h;
        g gVar = this.f264327l;
        if (recyclerView3 != null && (adapter2 = recyclerView3.getAdapter()) != null) {
            adapter2.unregisterAdapterDataObserver(gVar);
        }
        this.f264323h = recyclerView;
        if (recyclerView != null) {
            recyclerView.f(hVar);
        }
        RecyclerView recyclerView4 = this.f264323h;
        if (recyclerView4 != null && (adapter = recyclerView4.getAdapter()) != null) {
            adapter.registerAdapterDataObserver(gVar);
        }
        n();
    }

    @Override // androidx.recyclerview.widget.o3
    public d3 d(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof c3)) {
            return null;
        }
        RecyclerView recyclerView = this.f264323h;
        return new d(this, layoutManager, recyclerView != null ? recyclerView.getContext() : null);
    }

    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public View f(RecyclerView.LayoutManager layoutManager) {
        View viewO = o(layoutManager);
        ViewGroup.LayoutParams layoutParams = viewO != null ? viewO.getLayoutParams() : null;
        RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
        int iA = layoutParams2 != null ? layoutParams2.a() : -1;
        if (this.f264328m != iA) {
            this.f264328m = iA;
            a aVar = this.f264329n;
            if (aVar != null) {
                aVar.onPageSelected(iA);
            }
        }
        return viewO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.v1, androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        int i18;
        int i19;
        PointF pointFA;
        o.g(layoutManager, "layoutManager");
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        t1 t1VarM = layoutManager.getF116385r() ? m(layoutManager) : l(layoutManager);
        View viewJ = j(layoutManager, t1VarM);
        if (viewJ == null) {
            return -1;
        }
        int position = layoutManager.getPosition(viewJ);
        if (t1VarM.e(viewJ) < t1VarM.k()) {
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
        if (!((layoutManager instanceof c3) && (pointFA = ((c3) layoutManager).a(itemCount + (-1))) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) ? z16 : !z16) {
            i18 = i19;
        }
        int i26 = i18 >= 0 ? i18 : 0;
        if (i26 >= itemCount) {
            i26 = itemCount - 1;
        }
        if (i26 != this.f264328m) {
            this.f264328m = i26;
            a aVar = this.f264329n;
            if (aVar != null) {
                aVar.onPageSelected(i26);
            }
        }
        return this.f264328m;
    }

    public final View j(RecyclerView.LayoutManager layoutManager, t1 helper) {
        o.g(layoutManager, "layoutManager");
        o.g(helper, "helper");
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iK = layoutManager.getClipToPadding() ? helper.k() + (helper.l() / 2) : helper.f() / 2;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = layoutManager.getChildAt(i17);
            int iAbs = Math.abs((helper.e(childAt) + (helper.c(childAt) / 2)) - iK);
            if (p(childAt, layoutManager, helper)) {
                return childAt;
            }
            if (iAbs < i16) {
                view = childAt;
                i16 = iAbs;
            }
        }
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.recyclerview.widget.t1 l(androidx.recyclerview.widget.RecyclerView.LayoutManager r2) {
        /*
            r1 = this;
            java.lang.String r0 = "layoutManager"
            kotlin.jvm.internal.o.g(r2, r0)
            androidx.recyclerview.widget.t1 r0 = r1.f264322g
            if (r0 == 0) goto L10
            kotlin.jvm.internal.o.d(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.f7911a
            if (r0 == r2) goto L17
        L10:
            androidx.recyclerview.widget.r1 r0 = new androidx.recyclerview.widget.r1
            r0.<init>(r2)
            r1.f264322g = r0
        L17:
            androidx.recyclerview.widget.t1 r2 = r1.f264322g
            kotlin.jvm.internal.o.d(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: hq.i.l(androidx.recyclerview.widget.RecyclerView$LayoutManager):androidx.recyclerview.widget.t1");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.recyclerview.widget.t1 m(androidx.recyclerview.widget.RecyclerView.LayoutManager r2) {
        /*
            r1 = this;
            java.lang.String r0 = "layoutManager"
            kotlin.jvm.internal.o.g(r2, r0)
            androidx.recyclerview.widget.t1 r0 = r1.f264321f
            if (r0 == 0) goto L10
            kotlin.jvm.internal.o.d(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.f7911a
            if (r0 == r2) goto L17
        L10:
            androidx.recyclerview.widget.s1 r0 = new androidx.recyclerview.widget.s1
            r0.<init>(r2)
            r1.f264321f = r0
        L17:
            androidx.recyclerview.widget.t1 r2 = r1.f264321f
            kotlin.jvm.internal.o.d(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: hq.i.m(androidx.recyclerview.widget.RecyclerView$LayoutManager):androidx.recyclerview.widget.t1");
    }

    public final void n() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        View viewF;
        b bVar;
        if (this.f264330o == null || (recyclerView = this.f264323h) == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        if ((iArrC[0] == 0 || iArrC[1] == 0) && (bVar = this.f264330o) != null) {
            bVar.a(this.f264328m);
        }
    }

    public View o(RecyclerView.LayoutManager layoutManager) {
        return super.f(layoutManager);
    }

    public boolean p(View view, RecyclerView.LayoutManager layoutManager, t1 helper) {
        o.g(layoutManager, "layoutManager");
        o.g(helper, "helper");
        return false;
    }
}
