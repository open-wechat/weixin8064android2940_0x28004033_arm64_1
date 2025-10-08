package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class lv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f101464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f101465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f101466f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv(yx yxVar, FinderTimelineFeedLoader finderTimelineFeedLoader, int i16) {
        super(0);
        this.f101464d = yxVar;
        this.f101465e = finderTimelineFeedLoader;
        this.f101466f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderHomeTabFragment finderHomeTabFragment;
        long j16;
        or orVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        ym2.b0 b0Var;
        RecyclerView recyclerView4;
        yx yxVar = this.f101464d;
        or orVar2 = yxVar.f105318m;
        RecyclerView.LayoutManager layoutManager = (orVar2 == null || (recyclerView4 = ((gz) orVar2).getRecyclerView()) == null) ? null : recyclerView4.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f101465e;
        h32.c0 c0Var = finderTimelineFeedLoader.f101779f;
        boolean z16 = false;
        boolean z17 = (c0Var != null && c0Var.f258718k) && (finderTimelineFeedLoader.getDataList().isEmpty() ^ true);
        int i16 = yxVar.f105321p;
        boolean z18 = ((z17 || yxVar.M0()) && !finderTimelineFeedLoader.f101784n && i16 == 4) || ((Number) ((o32.g) ((oh5.n) a20.f119274w5).getValue()).p()).intValue() == 1;
        boolean z19 = yxVar.f105324q;
        FinderHomeTabFragment finderHomeTabFragment2 = yxVar.f105315h;
        if (z19 && !z18 && (b0Var = yxVar.F.f424997n) != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(finderHomeTabFragment2 != null ? finderHomeTabFragment2.getClass().getSimpleName() : null);
            sb6.append("#onAttach");
            ym2.b0.M(b0Var, sb6.toString(), true, false, 4, null);
        }
        to2.g0 g0Var = yxVar.f105320o;
        if (g0Var != null) {
            or orVar3 = yxVar.f105318m;
            androidx.recyclerview.widget.c2 adapter = (orVar3 == null || (recyclerView3 = ((gz) orVar3).getRecyclerView()) == null) ? null : recyclerView3.getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
            int iX = g0Var.f366222e + ((c75.n0) adapter).X();
            int i17 = g0Var.f366223f;
            String f116508d = finderTimelineFeedLoader.getF116508d();
            StringBuilder sb7 = new StringBuilder("TimelineInit initdone: canTimelineRefresh=");
            sb7.append(yxVar.f105324q);
            sb7.append(", isUnLock=");
            sb7.append(z18);
            sb7.append("enableExitFeedReplaceFirst=");
            oh5.g gVar = finderTimelineFeedLoader.f101789s;
            sb7.append(((Boolean) ((oh5.n) gVar).getValue()).booleanValue());
            sb7.append(", tabType=");
            sb7.append(i16);
            sb7.append("  lastPos=");
            sb7.append(iX);
            sb7.append(" fromTopPixel=");
            sb7.append(i17);
            sb7.append(" incrementCount:");
            sb7.append(this.f101466f);
            com.tencent.mm.sdk.platformtools.m2.j(f116508d, sb7.toString(), null);
            if (iX <= 0 || g0Var.f366222e >= finderTimelineFeedLoader.getDataList().size() || (((Boolean) ((oh5.n) gVar).getValue()).booleanValue() && yxVar.f105324q)) {
                finderHomeTabFragment = finderHomeTabFragment2;
                j16 = 0;
                yxVar.K0(0L, false);
            } else {
                Object obj = finderTimelineFeedLoader.getDataList().get(g0Var.f366222e);
                BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
                if (baseFinderFeed != null) {
                    baseFinderFeed.s1(1);
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(Integer.valueOf(iX));
                Collections.reverse(arrayList);
                finderHomeTabFragment = finderHomeTabFragment2;
                ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$feedLoader$2$2$call$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$feedLoader$2$2$call$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                or orVar4 = yxVar.f105318m;
                if (orVar4 != null && (recyclerView2 = ((gz) orVar4).getRecyclerView()) != null) {
                    recyclerView2.post(new iv(linearLayoutManager, iX, i17));
                }
                j16 = 0;
            }
            s65.q3 q3Var = (s65.q3) yx.F1.get(yxVar.B0());
            if (q3Var != null && !q3Var.f352593f) {
                yxVar.z0(q3Var, false);
            }
            yxVar.x0(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
        } else {
            finderHomeTabFragment = finderHomeTabFragment2;
            j16 = 0;
        }
        if (i16 == com.tencent.mm.plugin.finder.convert.qt.f98699d && (orVar = yxVar.f105318m) != null && (recyclerView = ((gz) orVar).getRecyclerView()) != null) {
            androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
            int itemCount = adapter2 != null ? adapter2.getItemCount() : 0;
            int i18 = com.tencent.mm.plugin.finder.convert.qt.f98700e;
            if (i18 >= 0 && i18 < itemCount) {
                z16 = true;
            }
            if (z16) {
                recyclerView.post(new jv(recyclerView, i18, yxVar));
            }
        }
        FinderHomeTabFragment finderHomeTabFragment3 = finderHomeTabFragment;
        if (finderHomeTabFragment3 != null) {
            ah0.v.T(j16, new kv(finderHomeTabFragment3, yxVar));
        }
        return oh5.f0.f319900a;
    }
}
