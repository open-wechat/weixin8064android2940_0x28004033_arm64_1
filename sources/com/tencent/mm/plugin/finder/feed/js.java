package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderLbsCardActionReportStruct;
import com.tencent.mm.plugin.finder.feed.model.FinderLbsLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.v30;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class js implements qr {

    /* renamed from: d */
    public final MMActivity f101258d;

    /* renamed from: e */
    public FinderLbsLoader f101259e;

    /* renamed from: f */
    public rr f101260f;

    /* renamed from: g */
    public final to2.l0 f101261g;

    /* renamed from: h */
    public final boolean f101262h;

    /* renamed from: i */
    public int f101263i;

    /* renamed from: m */
    public long f101264m;

    /* renamed from: n */
    public boolean f101265n;

    /* renamed from: o */
    public boolean f101266o;

    /* renamed from: p */
    public final sf2.q f101267p;

    /* renamed from: q */
    public final s65.q1 f101268q;

    public js(MMActivity activity, FinderHomeTabFragment finderHomeTabFragment) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f101258d = activity;
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.l0 l0Var = (to2.l0) c1VarA;
        this.f101261g = l0Var;
        this.f101262h = l0Var.F3(1000);
        this.f101264m = -1L;
        this.f101267p = new sf2.q(null, 0, 0, null, 15, null);
        this.f101268q = new is(this);
    }

    public void c(long j16, boolean z16) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC = i().c();
        if (refreshLoadMoreLayoutC != null) {
            refreshLoadMoreLayoutC.postDelayed(new sr(refreshLoadMoreLayoutC, z16), j16);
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

    public final FinderLbsLoader f() {
        FinderLbsLoader finderLbsLoader = this.f101259e;
        if (finderLbsLoader != null) {
            return finderLbsLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.qr
    public void h0(FinderLbsCardActionReportStruct struct, v30 lbsItem, int i16) {
        kotlin.jvm.internal.o.g(struct, "struct");
        kotlin.jvm.internal.o.g(lbsItem, "lbsItem");
        MMActivity context = this.f101258d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        fk2.o0 o0VarN3 = jzVar != null ? jzVar.N3(-1) : null;
        if (o0VarN3 instanceof fk2.d5) {
            struct.f54169g = this.f101264m;
            fk2.d5 d5Var = (fk2.d5) o0VarN3;
            d5Var.getClass();
            d5Var.C0(struct);
            d5Var.B0(struct, lbsItem);
            if (i16 >= 0) {
                LinkedList linkedList = lbsItem.f120538b;
                if (i16 < linkedList.size()) {
                    struct.f54176n = i16;
                    Object obj = linkedList.get(i16);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    d5Var.D0(struct, (BaseFinderFeed) obj);
                }
            }
            struct.k();
        }
    }

    public final rr i() {
        rr rrVar = this.f101260f;
        if (rrVar != null) {
            return rrVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    public void k(boolean z16) {
        RecyclerView recyclerView = i().getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        int iE = e(recyclerView);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTimelineLbsMixPresenter", "[onActionbarClick] position=" + iE + " isDouble=" + z16, null);
        if (iE <= 12) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter", "onActionbarClick", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter", "onActionbarClick", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter", "onActionbarClick", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter", "onActionbarClick", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
        }
        MMActivity context = this.f101258d;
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
        f().unregister(this.f101268q);
        ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).G3(1000);
    }

    @Override // com.tencent.mm.plugin.finder.feed.qr
    public void onLoadMore() {
        BaseFeedLoader.requestLoadMore$default(f(), false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.qr
    public void onRefresh() {
        bs bsVar = new bs(this);
        fs fsVar = new fs(this);
        gs gsVar = new gs(this);
        to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
        if (!c0Var.A3()) {
            bsVar.invoke();
        } else if (nt0.kc.a() - c0Var.D3() < 300000) {
            gsVar.invoke();
        } else {
            fsVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.qr
    public void onRefreshEnd(s65.q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC;
        RefreshLoadMoreLayout refreshLoadMoreLayoutC2;
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f101264m = nt0.kc.c();
        if (reason.f352595h <= 0 && (refreshLoadMoreLayoutC2 = i().c()) != null) {
            refreshLoadMoreLayoutC2.W(a20.f118939a.v0(), hs.f101082d);
        }
        if (reason.f352593f) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutC3 = i().c();
            boolean z16 = false;
            if (((refreshLoadMoreLayoutC3 == null || refreshLoadMoreLayoutC3.isHasBottomMore) ? false : true) && (refreshLoadMoreLayoutC = i().c()) != null) {
                refreshLoadMoreLayoutC.setHasBottomMore(true);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutC4 = i().c();
            if (refreshLoadMoreLayoutC4 != null && !refreshLoadMoreLayoutC4.getEnableLoadMore()) {
                z16 = true;
            }
            if (z16) {
                RefreshLoadMoreLayout refreshLoadMoreLayoutC5 = i().c();
                if (refreshLoadMoreLayoutC5 != null) {
                    refreshLoadMoreLayoutC5.setEnableLoadMore(true);
                }
                RefreshLoadMoreLayout refreshLoadMoreLayoutC6 = i().c();
                if (refreshLoadMoreLayoutC6 != null) {
                    View viewInflate = com.tencent.mm.ui.ad.b(this.f101258d).inflate(R.layout.bs5, (ViewGroup) null);
                    kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                    refreshLoadMoreLayoutC6.setLoadMoreFooter(viewInflate);
                }
            }
        }
        ah0.v.V(new tr(reason, this));
    }
}
