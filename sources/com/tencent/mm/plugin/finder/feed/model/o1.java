package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.gh;
import wq4.j43;
import wq4.p41;
import wq4.u06;
import wq4.w74;
import wq4.xj6;
import wq4.yq4;

/* loaded from: classes2.dex */
public class o1 extends m1 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedRelTimelineLoader f102368e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(FinderFeedRelTimelineLoader finderFeedRelTimelineLoader) {
        super(finderFeedRelTimelineLoader);
        this.f102368e = finderFeedRelTimelineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        ((to2.s1) d05.u.f207372a.e(dz0.w6.class).a(to2.s1.class)).A3(true);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.m1, com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        List incrementList;
        IResponse iResponseDealOnSceneEnd = super.dealOnSceneEnd(i16, i17, str, iVar, fVar);
        if ((fVar instanceof p41) && (iVar instanceof g32.n0)) {
            if (i16 == 0 && i17 == 0) {
                androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.s1.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ((to2.s1) c1VarA).A3(false);
            }
            String tag = getTAG();
            StringBuilder sb6 = new StringBuilder("[dealOnSceneEnd] errType=");
            sb6.append(i16);
            sb6.append(" errCode=");
            sb6.append(str);
            sb6.append(" pullType=");
            sb6.append(((g32.n0) iVar).f235580y);
            sb6.append(" lastBuffer=");
            FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f102368e;
            sb6.append(finderFeedRelTimelineLoader.getLastBuffer() != null);
            sb6.append(" cardBuffer=");
            sb6.append(finderFeedRelTimelineLoader.f101556n != null);
            sb6.append(" stats=");
            u06 u06Var = finderFeedRelTimelineLoader.f101557o;
            sb6.append(ah0.v.t(u06Var != null ? u06Var.getLong(0) : 0L));
            sb6.append(" get_column_feed_info=");
            j43 j43Var = finderFeedRelTimelineLoader.f101555m;
            sb6.append(ah0.v.t(j43Var != null ? j43Var.getLong(0) : 0L));
            sb6.append(" hasMore=");
            sb6.append(iResponseDealOnSceneEnd != null ? Boolean.valueOf(iResponseDealOnSceneEnd.getHasMore()) : null);
            sb6.append(" size=");
            sb6.append((iResponseDealOnSceneEnd == null || (incrementList = iResponseDealOnSceneEnd.getIncrementList()) == null) ? null : Integer.valueOf(incrementList.size()));
            com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        }
        return iResponseDealOnSceneEnd;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.m1, com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        to2.s1 s1Var = (to2.s1) d05.u.f207372a.e(dz0.w6.class).a(to2.s1.class);
        s1Var.getClass();
        LinkedList<w74> linkedList = new LinkedList();
        synchronized (s1Var.f366375g) {
            linkedList.addAll(s1Var.f366375g);
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        for (w74 w74Var : linkedList) {
            u06 u06Var = new u06();
            u06Var.set(2, new xj6());
            u06Var.set(1, new gh());
            u06Var.set(3, new yq4());
            u06Var.set(0, Long.valueOf(w74Var.getLong(0)));
            u06Var.set(10, Integer.valueOf(w74Var.getInteger(3)));
            u06Var.set(8, w74Var.getString(4));
            u06Var.set(5, np2.c.f(this.f102368e.getContextObj()));
            u06Var.set(6, Long.valueOf(kc.c()));
            u06Var.set(13, 11);
            arrayList.add(u06Var);
        }
        com.tencent.mm.protobuf.g lastBuffer = this.f102368e.getLastBuffer();
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f102368e;
        g32.n0 n0Var = new g32.n0(lastBuffer, finderFeedRelTimelineLoader.f101558p, arrayList, finderFeedRelTimelineLoader.f101555m, finderFeedRelTimelineLoader.getContextObj(), null, null, 96, null);
        n0Var.f235580y = 2;
        return n0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.m1, com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f102368e;
        com.tencent.mm.protobuf.g gVar = finderFeedRelTimelineLoader.f101556n;
        int i16 = finderFeedRelTimelineLoader.f101558p;
        u06 u06Var = finderFeedRelTimelineLoader.f101557o;
        g32.n0 n0Var = new g32.n0(gVar, i16, u06Var != null ? ph5.b0.c(u06Var) : null, finderFeedRelTimelineLoader.f101555m, finderFeedRelTimelineLoader.getContextObj(), null, null, 96, null);
        n0Var.f235580y = 0;
        return n0Var;
    }
}
