package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TestPreloadPreviewNotifyEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.Iterator;
import wq4.al2;

/* loaded from: classes2.dex */
public final class az extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f100442a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gz f100443b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f100444c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ry f100445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f100446e;

    public az(gz gzVar, RecyclerView recyclerView, ry ryVar, int i16) {
        this.f100443b = gzVar;
        this.f100444c = recyclerView;
        this.f100445d = ryVar;
        this.f100446e = i16;
    }

    @Override // s65.o3
    public void a(int i16) {
        gz gzVar = this.f100443b;
        s65.o3 o3Var = gzVar.f101004s;
        if (o3Var != null) {
            o3Var.a(i16);
        }
        if (!this.f100442a || i16 <= 0) {
            return;
        }
        MMActivity activity = gzVar.f100992d;
        kotlin.jvm.internal.o.g(activity, "activity");
        h42.n nVarQ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).Q3(((yx) gzVar.f100993e).f105321p);
        if (nVarQ3 != null) {
            new h42.h(nVarQ3).onScrollStateChanged(this.f100444c, 5);
        }
        this.f100442a = false;
    }

    @Override // s65.o3
    public void b(int i16) {
        gz gzVar = this.f100443b;
        s65.o3 o3Var = gzVar.f101004s;
        if (o3Var != null) {
            o3Var.b(i16);
        }
        boolean z16 = i16 == 2;
        yx yxVar = (yx) gzVar.f100993e;
        FinderTimelineFeedLoader finderTimelineFeedLoader = yxVar.C;
        h32.c0 c0Var = finderTimelineFeedLoader.f101779f;
        boolean z17 = c0Var != null && c0Var.f258718k;
        String str = yxVar.T;
        if (z17 || (!finderTimelineFeedLoader.f101785o && finderTimelineFeedLoader.f101786p)) {
            StringBuilder sb6 = new StringBuilder("loadMoreData: wait show unread feed refresh end, unreadForEnter:");
            h32.c0 c0Var2 = finderTimelineFeedLoader.f101779f;
            sb6.append(c0Var2 != null ? Boolean.valueOf(c0Var2.f258718k) : null);
            sb6.append(", unreadForTop:");
            sb6.append(finderTimelineFeedLoader.f101786p);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            or orVar = yxVar.f105318m;
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = orVar != null ? ((gz) orVar).g() : null;
            if (refreshLoadMoreLayoutG == null) {
                return;
            }
            refreshLoadMoreLayoutG.setLoadingMore(false);
            return;
        }
        if (((Boolean) a20.f118939a.l0().p()).booleanValue()) {
            or orVar2 = yxVar.f105318m;
            if (orVar2 != null && ((gz) orVar2).g().isRefreshing) {
                or orVar3 = yxVar.f105318m;
                RefreshLoadMoreLayout refreshLoadMoreLayoutG2 = orVar3 != null ? ((gz) orVar3).g() : null;
                if (refreshLoadMoreLayoutG2 != null) {
                    refreshLoadMoreLayoutG2.setLoadingMore(false);
                }
                com.tencent.mm.sdk.platformtools.m2.s(str, "loadMoreData return for isRefreshing.", null);
                return;
            }
            if (!yxVar.L0()) {
                yxVar.U0(null, null, false, true);
                or orVar4 = yxVar.f105318m;
                RefreshLoadMoreLayout refreshLoadMoreLayoutG3 = orVar4 != null ? ((gz) orVar4).g() : null;
                if (refreshLoadMoreLayoutG3 != null) {
                    refreshLoadMoreLayoutG3.setLoadingMore(false);
                }
                com.tencent.mm.sdk.platformtools.m2.s(str, "loadMoreData return for enter pull fail.", null);
                return;
            }
        }
        fk2.t0 t0Var = fk2.t0.f230628a;
        int iF0 = yxVar.F0();
        boolean z18 = yxVar.f105331t1;
        int iH0 = yxVar.H0();
        MMActivity context = yxVar.f105314g;
        kotlin.jvm.internal.o.g(context, "context");
        if (!t0Var.a()) {
            StringBuilder sb7 = new StringBuilder("[onLoadMoreStart] tabType:");
            int i17 = yxVar.f105321p;
            sb7.append(i17);
            sb7.append(" itemCount:");
            sb7.append(iF0);
            sb7.append(" isAuto:");
            sb7.append(z18);
            sb7.append(" curPosition:");
            sb7.append(iH0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", sb7.toString(), null);
            fk2.t0.f230632e = i17;
            fk2.r0 r0VarC = t0Var.c(i17);
            r0VarC.f230577a = iF0;
            r0VarC.f230579c = true;
            r0VarC.f230578b = iH0;
            t0Var.h(i17, 7, z18);
            t0Var.g(context, i17, new oh5.l(7, 8), false);
        }
        ah0.v.J(null, new lw(yxVar, z16));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        int i16;
        or orVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        kotlin.jvm.internal.o.g(reason, "reason");
        gz gzVar = this.f100443b;
        s65.o3 o3Var = gzVar.f101004s;
        if (o3Var != null) {
            o3Var.c(reason);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineViewCallback", "[onLoadMoreEnd] isHasAnyMore=" + reason, null);
        if (!reason.f352593f) {
            RecyclerView recyclerView3 = this.f100444c;
            if (recyclerView3.getChildCount() > 0) {
                View childAt = recyclerView3.getChildAt(recyclerView3.getChildCount() - 1);
                androidx.recyclerview.widget.h3 h3VarL0 = recyclerView3.l0(childAt);
                Integer numValueOf = h3VarL0 != null ? Integer.valueOf(h3VarL0.getItemViewType()) : null;
                if (childAt.getHeight() > 0 && ((numValueOf != null && numValueOf.intValue() == 4) || (numValueOf != null && numValueOf.intValue() == 8))) {
                    int height = gzVar.getResources().getDisplayMetrics().heightPixels - childAt.getHeight();
                    gzVar.g().setExtraOverScrollFooterDx(height / 3);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineViewCallback", "extraOverScrollFooterDx=" + height, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1311L, 2L, 1L);
                }
            }
        }
        yx yxVar = (yx) gzVar.f100993e;
        yxVar.getClass();
        yxVar.y0(reason);
        or orVar2 = yxVar.f105318m;
        if (orVar2 != null && (recyclerView2 = ((gz) orVar2).getRecyclerView()) != null) {
            recyclerView2.post(new yw(yxVar));
        }
        Iterator it = yx.G1.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = yxVar.f105321p;
            if (!zHasNext) {
                break;
            } else {
                ((f73.a) it.next()).a(i16, reason.f352595h);
            }
        }
        fk2.p1.o(fk2.p1.f230543a, i16, false, null, false, 0L, false, 60, null);
        String str = "[onLoadMoreEnd] tabType:" + i16 + "  reason=" + reason + " isAutoLoadingMore=" + yxVar.f105331t1;
        String str2 = yxVar.T;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (reason.f352596i && reason.f352593f && (orVar = yxVar.f105318m) != null && (recyclerView = ((gz) orVar).getRecyclerView()) != null) {
            yxVar.W0(recyclerView);
        }
        fk2.t0 t0Var = fk2.t0.f230628a;
        int iF0 = yxVar.F0();
        boolean z16 = yxVar.f105331t1;
        int iH0 = yxVar.H0();
        MMActivity context = yxVar.f105314g;
        kotlin.jvm.internal.o.g(context, "context");
        if (!t0Var.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onLoadMoreEnd] tabType:" + i16 + " itemCount:" + iF0 + " isAuto:" + z16 + " curPosition:" + iH0, null);
            fk2.t0.f230632e = i16;
            fk2.r0 r0VarC = t0Var.c(i16);
            r0VarC.f230577a = iF0;
            r0VarC.f230579c = false;
            r0VarC.f230578b = iH0;
            t0Var.h(i16, 8, z16);
            t0Var.g(context, i16, new oh5.l(8, 7), true);
        }
        yxVar.z0(reason, false);
        yxVar.f105331t1 = false;
        TestPreloadPreviewNotifyEvent testPreloadPreviewNotifyEvent = new TestPreloadPreviewNotifyEvent();
        dl.ry ryVar = testPreloadPreviewNotifyEvent.f52228g;
        ryVar.getClass();
        ryVar.f214026a = 2;
        ryVar.f214027b = reason.f352595h;
        ryVar.f214028c = System.currentTimeMillis() - yxVar.f105333u1;
        testPreloadPreviewNotifyEvent.e();
        yxVar.f105335v1 = (!reason.f352593f || reason.f352595h <= 0) ? -1 : 1;
        if (i16 == 4 || i16 == 1 || i16 == 3 || i16 == 35) {
            if (yxVar.f105325q1) {
                yxVar.f105325q1 = false;
                boolean zA0 = ah0.v.a0(yxVar.C.getDataListJustForAdapter(), zw.f105469d);
                if (zA0) {
                    ((qu) yxVar.G).onChanged();
                    yxVar.y0(null);
                }
                com.tencent.mm.sdk.platformtools.m2.j(str2, "tabType:" + i16 + " delete placeholder hasEnableRecFeed=" + zA0, null);
            } else {
                yxVar.x0("loadMore");
            }
        }
        yxVar.v0();
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        FinderVideoLayout finderVideoLayout;
        gz gzVar = this.f100443b;
        s65.o3 o3Var = gzVar.f101004s;
        if (o3Var != null) {
            o3Var.d(i16, aVar, z16);
        }
        nr nrVar = gzVar.f100993e;
        ((yx) nrVar).U0(aVar, null, z16, false);
        if (!gzVar.j()) {
            RecyclerView recyclerView = this.f100444c;
            if (i16 != 2) {
                recyclerView.setItemAnimator(new pn2.l0());
            } else {
                recyclerView.setItemAnimator(null);
            }
        }
        sf2.j5 j5VarG0 = ((yx) nrVar).G0();
        c75.s0 s0Var = (c75.s0) c75.n0.V(this.f100445d, j5VarG0 != null ? j5VarG0.getItemId() : 0L, false, 2, null);
        int maxPlayPercent = (s0Var == null || (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) == null) ? 0 : finderVideoLayout.getMaxPlayPercent();
        MMActivity context = gzVar.f100992d;
        int i17 = this.f100446e;
        if (i16 != 1) {
            if (i16 == 2) {
                fk2.v2 v2Var = fk2.v2.f230667a;
                boolean z17 = aVar != null;
                kotlin.jvm.internal.o.g(context, "context");
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                if (z17) {
                    v2Var.a(i17, al2VarJ3, j5VarG0, maxPlayPercent);
                    return;
                }
                fk2.s2 s2VarC = v2Var.c(i17);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RefreshReporter", "tab_" + i17 + ",\u81ea\u52a8\u5237\u65b0\uff08\u5237\u65b0\u6b21\u6570\uff1a" + s2VarC.f230622c + "\uff09,\u9884\u5907\u4e0a\u62a5\u4fe1\u606f=" + fk2.v2.f230669c, null);
                fk2.r2 r2Var = fk2.v2.f230669c;
                if (r2Var != null && s2VarC.f230620a) {
                    al2 al2Var = r2Var.f230584a;
                    if (kotlin.jvm.internal.o.b(al2Var != null ? al2Var.getString(1) : null, al2VarJ3 != null ? al2VarJ3.getString(1) : null)) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.RefreshReporter", "\u81ea\u52a8\u5237\u65b0\u547d\u4e2d\u53cc\u51fb\u70b9\u51fb\u5237\u65b0\uff01", null);
                        v2Var.d(r2Var.f230584a, r2Var.f230585b, r2Var.f230586c, r2Var.f230587d, r2Var.f230588e);
                    }
                }
                s2VarC.f230620a = false;
                s2VarC.f230621b = null;
                s2VarC.a(i17);
                fk2.v2.f230669c = null;
                return;
            }
            return;
        }
        if (((Number) a20.f118939a.Z().p()).intValue() == 1) {
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            if (jzVar2 != null) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).Ba(jzVar2.J3(), 3, 0);
            }
        }
        fk2.v2 v2Var2 = fk2.v2.f230667a;
        boolean z18 = aVar != null;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar3 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        al2 al2VarJ32 = jzVar3 != null ? jzVar3.J3() : null;
        if (z18) {
            v2Var2.a(i17, al2VarJ32, j5VarG0, maxPlayPercent);
            return;
        }
        fk2.s2 s2VarC2 = v2Var2.c(i17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RefreshReporter", "tab_" + i17 + ",\u4e0b\u62c9\u5237\u65b0\uff08\u5237\u65b0\u6b21\u6570\uff1a" + s2VarC2.f230622c + "\uff09,playPercent=" + maxPlayPercent + ',' + v2Var2.b(j5VarG0), null);
        if (s2VarC2.f230622c == 0) {
            s2VarC2.a(i17);
        }
        v2Var2.d(al2VarJ32, j5VarG0, maxPlayPercent, s2VarC2.f230622c, fk2.t2.f230636e);
        s2VarC2.f230620a = false;
        s2VarC2.f230621b = null;
        s2VarC2.a(i17);
        fk2.v2.f230669c = null;
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        gz gzVar = this.f100443b;
        s65.o3 o3Var = gzVar.f101004s;
        if (o3Var != null) {
            o3Var.e(reason);
        }
        nr nrVar = gzVar.f100993e;
        ((yx) nrVar).onRefreshEnd(reason);
        if (gzVar.j()) {
            gzVar.f101003r = true;
        } else {
            RecyclerView recyclerView = this.f100444c;
            recyclerView.postDelayed(new zy(recyclerView, gzVar), 1000L);
        }
        if (((yx) nrVar).f105321p == 1) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            RecyclerView recyclerView2 = this.f100444c;
            yc2.u1 u1Var = yc2.u1.f434585e;
            yc2.m1 m1Var = yc2.m1.f434097d;
            pp2.qa.K3(qaVar, recyclerView2, u1Var, "temp_9", yc2.w.f434645g, 0, 0L, 0, 112, null);
        }
        MMActivity activity = gzVar.f100992d;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.viewmodel.component.bu buVar = (com.tencent.mm.plugin.finder.viewmodel.component.bu) d05.z.f207384a.a(activity).e(com.tencent.mm.plugin.finder.viewmodel.component.bu.class);
        if (buVar != null) {
            int i16 = this.f100446e;
            if (i16 == 1) {
                buVar.f125900q = true;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onRefreshEnd friend tab", null);
            } else if (i16 == 3) {
                buVar.f125899p = true;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onRefreshEnd follow tab", null);
            } else if (i16 == 4) {
                buVar.f125901r = true;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "onRefreshEnd machine tab", null);
            }
            com.tencent.mm.plugin.finder.viewmodel.component.hs hsVar = com.tencent.mm.plugin.finder.viewmodel.component.bu.f125889z;
            com.tencent.mm.plugin.finder.viewmodel.component.bu.B.clear();
            com.tencent.mm.plugin.finder.viewmodel.component.bu.C.clear();
            com.tencent.mm.plugin.finder.viewmodel.component.bu.D.clear();
        }
    }
}
