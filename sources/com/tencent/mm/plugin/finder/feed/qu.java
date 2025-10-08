package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class qu implements s65.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f103004d;

    public qu(yx yxVar) {
        this.f103004d = yxVar;
    }

    @Override // s65.m1
    public void onChanged() {
        or orVar = this.f103004d.f105318m;
        if (orVar != null) {
            ((gz) orVar).g().onChanged();
        }
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        yx yxVar = this.f103004d;
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = ((gz) orVar).g();
            c75.n0 n0VarC0 = yxVar.C0();
            refreshLoadMoreLayoutG.onItemRangeChanged(i16 + (n0VarC0 != null ? n0VarC0.X() : 0), i17);
        }
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        yx yxVar = this.f103004d;
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = ((gz) orVar).g();
            c75.n0 n0VarC0 = yxVar.C0();
            refreshLoadMoreLayoutG.onItemRangeInserted(i16 + (n0VarC0 != null ? n0VarC0.X() : 0), i17);
        }
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        yx yxVar = this.f103004d;
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = ((gz) orVar).g();
            c75.n0 n0VarC0 = yxVar.C0();
            int iX = i16 + (n0VarC0 != null ? n0VarC0.X() : 0);
            c75.n0 n0VarC02 = yxVar.C0();
            refreshLoadMoreLayoutG.onItemRangeMoved(iX, i17 + (n0VarC02 != null ? n0VarC02.X() : 0), i18);
        }
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        yx yxVar = this.f103004d;
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = ((gz) orVar).g();
            c75.n0 n0VarC0 = yxVar.C0();
            refreshLoadMoreLayoutG.onItemRangeRemoved(i16 + (n0VarC0 != null ? n0VarC0.X() : 0), i17);
        }
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        yx yxVar = this.f103004d;
        FinderTimelineFeedLoader finderTimelineFeedLoader = yxVar.C;
        if (!(finderTimelineFeedLoader instanceof FinderTimelineFeedLoader)) {
            finderTimelineFeedLoader = null;
        }
        if (finderTimelineFeedLoader != null) {
            finderTimelineFeedLoader.f101787q = 0;
        }
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            ((gz) orVar).g().O(reason);
        }
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        yx yxVar = this.f103004d;
        FinderTimelineFeedLoader finderTimelineFeedLoader = yxVar.C;
        if (!(finderTimelineFeedLoader instanceof FinderTimelineFeedLoader)) {
            finderTimelineFeedLoader = null;
        }
        if (finderTimelineFeedLoader != null) {
            finderTimelineFeedLoader.f101787q = 0;
        }
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            ((gz) orVar).g().onPreFinishLoadMoreSmooth(reason);
        }
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.Y1).getValue()).p()).intValue();
        yx yxVar = this.f103004d;
        if (iIntValue == 1) {
            ArrayList dataList = yxVar.C.getDataList();
            ArrayList arrayList = new ArrayList();
            Iterator it = dataList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                sf2.j5 j5Var = (sf2.j5) next;
                if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getShowCommentEdu()) {
                    arrayList.add(next);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                sf2.j5 j5Var2 = (sf2.j5) it5.next();
                kotlin.jvm.internal.o.e(j5Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                long j16 = ((BaseFinderFeed) j5Var2).getFeedObject().field_id;
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
        }
        if (yxVar.f105321p == 3 && reason.f352595h <= 0) {
            Object obj = reason.f352591d;
            com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var = obj instanceof com.tencent.mm.plugin.finder.feed.model.internal.x0 ? (com.tencent.mm.plugin.finder.feed.model.internal.x0) obj : null;
            if (x0Var != null && x0Var.f102202e) {
                com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "[checkDataReplace] data replace true", null);
                reason.f352595h++;
            }
        }
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            ((gz) orVar).g().onPreFinishRefresh(reason);
        }
        if (yxVar.f105328s) {
            yxVar.f105328s = false;
            ah0.v.T(150L, new pu(yxVar));
        }
        yxVar.v0();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        yx yxVar = this.f103004d;
        or orVar = yxVar.f105318m;
        if (orVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = ((gz) orVar).g();
            c75.n0 n0VarC0 = yxVar.C0();
            refreshLoadMoreLayoutG.onItemRangeChanged(i16 + (n0VarC0 != null ? n0VarC0.X() : 0), i17, obj);
        }
    }
}
