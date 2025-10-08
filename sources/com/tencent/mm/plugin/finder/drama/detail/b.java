package com.tencent.mm.plugin.finder.drama.detail;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineFeedLoader;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineUI;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.r0;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import d05.z;
import fk2.x1;
import j42.g0;
import j42.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import pp2.f5;
import sf2.j5;
import wq4.rb2;
import wq4.tb2;
import wq4.xe2;

/* loaded from: classes2.dex */
public final class b implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNativeDramaDetailEpisodeUIC f99456d;

    public b(FinderNativeDramaDetailEpisodeUIC finderNativeDramaDetailEpisodeUIC) {
        this.f99456d = finderNativeDramaDetailEpisodeUIC;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws Resources.NotFoundException {
        tb2 tb2Var;
        int i17;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL2;
        RecyclerView recyclerView;
        ArrayList dataList;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 >= 0) {
            FinderNativeDramaDetailEpisodeUIC finderNativeDramaDetailEpisodeUIC = this.f99456d;
            if (i16 < finderNativeDramaDetailEpisodeUIC.f99441e.size()) {
                AppCompatActivity activity = finderNativeDramaDetailEpisodeUIC.getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.vas.VASActivity");
                Activity parentActivity = ((VASActivity) activity).getParentActivity();
                Object obj = finderNativeDramaDetailEpisodeUIC.f99441e.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                c42.b bVar = (c42.b) obj;
                xe2 xe2Var = (xe2) bVar.f19515d.getCustom(1);
                if (xe2Var == null) {
                    return;
                }
                View itemView = holder.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                x1 x1Var = x1.f230685a;
                Context context = holder.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                Map mapC = x1Var.c(context);
                mapC.put("native_drama_id", ah0.v.t(finderNativeDramaDetailEpisodeUIC.f99443g));
                rb2 rb2Var = bVar.f19515d;
                mapC.put("feed_id", ah0.v.t(rb2Var.getLong(0)));
                mapC.put("native_drama_item_num", Integer.valueOf(xe2Var.getInteger(2)));
                o0.b(itemView, "native_drama_item", "view_clk", 0, mapC, null, 20, null);
                if (parentActivity == null || !(parentActivity instanceof FinderNativeDramaTimelineUI)) {
                    Activity context2 = finderNativeDramaDetailEpisodeUIC.getContext();
                    kotlin.jvm.internal.o.g(context2, "context");
                    z zVar = z.f207384a;
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    LinkedList linkedList = ((FinderNativeDramaDetailTabUIC) zVar.a((AppCompatActivity) context2).a(FinderNativeDramaDetailTabUIC.class)).f99453z;
                    j0 j0Var = (j0) n0.c(j0.class);
                    long j16 = finderNativeDramaDetailEpisodeUIC.f99443g;
                    long j17 = rb2Var.getLong(0);
                    int i18 = finderNativeDramaDetailEpisodeUIC.f99444h;
                    xe2 xe2Var2 = (xe2) rb2Var.getCustom(1);
                    j0Var.Md(context, null, j16, j17, i18, (xe2Var2 == null || (tb2Var = (tb2) xe2Var2.getCustom(0)) == null) ? null : tb2Var.getString(1), linkedList != null ? g0.a(linkedList, xe2Var.getInteger(2)) : null, finderNativeDramaDetailEpisodeUIC.f99445i, finderNativeDramaDetailEpisodeUIC.f99446m);
                    return;
                }
                e42.e eVar = ((FinderNativeDramaTimelineUI) parentActivity).f99532v;
                if (eVar == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                BaseFeedLoader baseFeedLoader = eVar.f101244s;
                if (baseFeedLoader == null || (dataList = baseFeedLoader.getDataList()) == null) {
                    i17 = -1;
                } else {
                    Iterator it = dataList.iterator();
                    i17 = 0;
                    while (it.hasNext()) {
                        if (((j5) it.next()).getItemId() == rb2Var.getLong(0)) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                    i17 = -1;
                }
                eVar.f218458u = rb2Var.getLong(0);
                eVar.o0();
                MMActivity activity2 = eVar.f101370d;
                String str = eVar.f101243r;
                if (i17 != -1) {
                    m2.j(str, "onEpisodeSelect scroll", null);
                    r0 r0Var = eVar.f101373g;
                    if (r0Var != null && (refreshLoadMoreLayoutL2 = r0Var.l()) != null && (recyclerView = refreshLoadMoreLayoutL2.getRecyclerView()) != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i17));
                        Collections.reverse(arrayList);
                        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$Presenter", "onEpisodeSelect", "(Lcom/tencent/mm/plugin/finder/drama/NativeDramaEpisodeData;)V", "Undefined", "scrollToPosition", "(I)V");
                        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineContract$Presenter", "onEpisodeSelect", "(Lcom/tencent/mm/plugin/finder/drama/NativeDramaEpisodeData;)V", "Undefined", "scrollToPosition", "(I)V");
                    }
                } else {
                    BaseFeedLoader baseFeedLoader2 = eVar.f101244s;
                    kotlin.jvm.internal.o.e(baseFeedLoader2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineFeedLoader");
                    FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader = (FinderNativeDramaTimelineFeedLoader) baseFeedLoader2;
                    finderNativeDramaTimelineFeedLoader.f99528o = null;
                    finderNativeDramaTimelineFeedLoader.f99529p = null;
                    finderNativeDramaTimelineFeedLoader.getDataList().clear();
                    finderNativeDramaTimelineFeedLoader.f99522f = rb2Var.getLong(0);
                    finderNativeDramaTimelineFeedLoader.f99523g = null;
                    r0 r0Var2 = eVar.f101373g;
                    if (r0Var2 != null && (refreshLoadMoreLayoutL = r0Var2.l()) != null) {
                        c2 adapter2 = refreshLoadMoreLayoutL.getRecyclerView().getAdapter();
                        if (adapter2 != null) {
                            adapter2.notifyDataSetChanged();
                        }
                        refreshLoadMoreLayoutL.setEnableRefresh(true);
                        refreshLoadMoreLayoutL.setEnableLoadMore(true);
                    }
                    ((FinderVideoRecycler) ((ia0) d05.u.f207372a.e(f5.class).c(ia0.class))).P3(activity2);
                    r0 r0Var3 = eVar.f101373g;
                    kotlin.jvm.internal.o.e(r0Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineContract.ViewCallback");
                    e42.i iVar = (e42.i) r0Var3;
                    iVar.y();
                    iVar.w();
                    m2.j(str, "onEpisodeSelect refresh", null);
                    eVar.k0();
                }
                kotlin.jvm.internal.o.g(activity2, "activity");
                bo2.q qVar = ((s) z.f207384a.a(activity2).a(s.class)).f99497g;
                if (qVar != null) {
                    FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
                }
            }
        }
    }
}
