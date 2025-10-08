package com.tencent.mm.plugin.finder.view.manager;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import di5.p;
import io2.q;
import io2.r;
import io2.s;
import io2.x;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import s65.m2;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/manager/FinderLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Ls65/m2;", "Lio2/x;", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class FinderLinearLayoutManager extends LinearLayoutManager implements m2, x {
    public final g A;
    public int B;
    public boolean C;
    public p D;

    /* renamed from: v, reason: collision with root package name */
    public Context f124612v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f124613w;

    /* renamed from: x, reason: collision with root package name */
    public float f124614x;

    /* renamed from: y, reason: collision with root package name */
    public float f124615y;

    /* renamed from: z, reason: collision with root package name */
    public int f124616z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLinearLayoutManager(Context context) {
        super(context);
        o.g(context, "context");
        h.a(new s(this));
        setItemPrefetchEnabled(false);
        this.f124614x = 5.0f;
        this.f124616z = 100;
        this.A = h.a(new r(this));
        this.C = true;
        this.f124612v = context;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int G(e3 e3Var) {
        int i16 = this.f124616z;
        return i16 == -1 ? super.G(e3Var) : i16;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void P(int i16, int i17) {
        super.P(i16, i17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLayoutManager", "[scrollToPositionWithOffset] position=" + i16 + " offset=" + i17, null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return super.canScrollHorizontally();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        return this.C && super.getF116385r();
    }

    @Override // io2.x
    public void h(p pVar) {
        this.D = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View child, int i16, int i17) {
        o.g(child, "child");
        if (!this.f124613w) {
            super.measureChildWithMargins(child, i16, i17);
            return;
        }
        try {
            super.measureChildWithMargins(child, i16, i17);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLayoutManager", "measureChildWithMargins error", e16);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i16) {
        super.onScrollStateChanged(i16);
        this.B = i16;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i16, w2Var, e3Var);
        if (iScrollHorizontallyBy == 0 && i16 != 0 && this.B == 2) {
            View childAt = getChildAt(0);
            ViewParent parent = childAt != null ? childAt.getParent() : null;
            RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLayoutManager", "horizontal fling to end, " + i16 + ' ' + iScrollHorizontallyBy + ", " + recyclerView, null);
            if (recyclerView != null) {
                recyclerView.e1();
            }
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        super.scrollToPosition(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLayoutManager", "[scrollToPosition] position=" + i16, null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        long jCurrentTimeMillis = this.D == null ? 0L : System.currentTimeMillis();
        try {
            int iScrollVerticallyBy = super.scrollVerticallyBy(i16, w2Var, e3Var);
            if (iScrollVerticallyBy == 0 && i16 != 0 && this.B == 2) {
                View childAt = getChildAt(0);
                ViewParent parent = childAt != null ? childAt.getParent() : null;
                RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLayoutManager", "vertical fling to end, " + i16 + ' ' + iScrollVerticallyBy + ", " + recyclerView, null);
                if (recyclerView != null) {
                    recyclerView.e1();
                }
            }
            return iScrollVerticallyBy;
        } finally {
            p pVar = this.D;
            if (pVar != null && jCurrentTimeMillis > 0) {
                pVar.invoke(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), e3Var);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLayoutManager", "[smoothScrollToPosition] position=" + i16, null);
        g gVar = this.A;
        ((q) ((n) gVar).getValue()).f7684a = i16;
        startSmoothScroll((q) ((n) gVar).getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLinearLayoutManager(Context context, int i16, boolean z16) {
        super(context, i16, z16);
        o.g(context, "context");
        h.a(new s(this));
        setItemPrefetchEnabled(false);
        this.f124614x = 5.0f;
        this.f124616z = 100;
        this.A = h.a(new r(this));
        this.C = true;
        this.f124612v = context;
    }
}
