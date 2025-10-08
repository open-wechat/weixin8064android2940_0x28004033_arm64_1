package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.autogen.mmdata.rpt.FinderLbsCardActionReportStruct;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.v30;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class lt implements qr {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f101451d;

    /* renamed from: e, reason: collision with root package name */
    public rr f101452e;

    /* renamed from: f, reason: collision with root package name */
    public final to2.l0 f101453f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f101454g;

    /* renamed from: h, reason: collision with root package name */
    public int f101455h;

    /* renamed from: i, reason: collision with root package name */
    public final FinderTimelineFeedLoader f101456i;

    /* renamed from: m, reason: collision with root package name */
    public final s65.q1 f101457m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f101458n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f101459o;

    /* renamed from: p, reason: collision with root package name */
    public final sf2.q f101460p;

    /* renamed from: q, reason: collision with root package name */
    public final sf2.r f101461q;

    public lt(MMActivity activity, FinderHomeTabFragment finderHomeTabFragment) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f101451d = activity;
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.l0 l0Var = (to2.l0) c1VarA;
        this.f101453f = l0Var;
        boolean zF3 = l0Var.F3(2);
        this.f101454g = zF3;
        FinderTimelineFeedLoader finderTimelineFeedLoader = new FinderTimelineFeedLoader(com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e.a(2), !zF3 ? 1 : 0, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) uVar.c(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3(), null, null, 24, null);
        finderTimelineFeedLoader.setInitDone(new ws(finderTimelineFeedLoader, this));
        this.f101456i = finderTimelineFeedLoader;
        this.f101457m = new kt(this);
        this.f101460p = new sf2.q(null, 0, 0, null, 15, null);
        this.f101461q = new sf2.r();
    }

    public void c(long j16, boolean z16) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = f().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.postDelayed(new rs(refreshLoadMoreLayoutC, z16), j16);
        }
    }

    public final int e(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArr = new int[2];
            ((StaggeredGridLayoutManager) layoutManager).u(iArr);
            return iArr[1];
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).w();
        }
        return 0;
    }

    public final rr f() {
        rr rrVar = this.f101452e;
        if (rrVar != null) {
            return rrVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.qr
    public void h0(FinderLbsCardActionReportStruct struct, v30 lbsItem, int i16) {
        kotlin.jvm.internal.o.g(struct, "struct");
        kotlin.jvm.internal.o.g(lbsItem, "lbsItem");
    }

    public void i(boolean z16) {
        RecyclerView recyclerView = f().getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        int iE = e(recyclerView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineLbsPresenter", "[onActionbarClick] position=" + iE + " isDouble=" + z16, null);
        if (iE <= 12) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsPresenter", "onActionbarClick", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsPresenter", "onActionbarClick", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsPresenter", "onActionbarClick", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsPresenter", "onActionbarClick", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
        }
        MMActivity context = this.f101451d;
        if (!z16) {
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            if (jzVar != null) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).Ba(jzVar.J3(), 1, 0);
                return;
            }
            return;
        }
        if (iE <= 12) {
            c(20L, false);
        } else {
            c(600L, false);
        }
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 != null) {
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((fk2.f3) mVarC2).Ba(jzVar2.J3(), 5, 0);
        }
    }

    @Override // gj2.a
    public void onDetach() {
        this.f101456i.unregister(this.f101457m);
        ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).G3(2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.qr
    public void onLoadMore() {
        BaseFeedLoader.requestLoadMore$default(this.f101456i, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.qr
    public void onRefresh() {
        zs zsVar = new zs(this);
        dt dtVar = new dt(this);
        et etVar = new et(this);
        to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
        if (!c0Var.A3()) {
            zsVar.invoke();
        } else if (nt0.kc.a() - c0Var.D3() < 300000) {
            etVar.invoke();
        } else {
            dtVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.qr
    public void onRefreshEnd(s65.q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (reason.f352595h <= 0 && (refreshLoadMoreLayoutC = f().c()) != null) {
            refreshLoadMoreLayoutC.W(a20.f118939a.v0(), ft.f100903d);
        }
        ah0.v.V(new ss(reason, this));
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("finder_tl_nearby_tab");
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().o0("finder_tl_nearby_tab", "onRefreshEnd");
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.u1 u1Var = yc2.u1.f434585e;
        yc2.m1 m1Var = yc2.m1.f434097d;
        pp2.qa.K3(qaVar, null, u1Var, "temp_10", yc2.w.f434645g, 0, 0L, 0, 112, null);
    }
}
