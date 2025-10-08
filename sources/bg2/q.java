package bg2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import s65.q3;
import sf2.e4;
import sf2.j5;

/* loaded from: classes2.dex */
public final class q extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public final /* synthetic */ NearbyLiveFeedLoader f15593a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(NearbyLiveFeedLoader nearbyLiveFeedLoader) {
        super(nearbyLiveFeedLoader, false);
        this.f15593a = nearbyLiveFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h
    public int calculateIndex(com.tencent.mm.plugin.finder.feed.model.internal.w0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15593a;
        String f116508d = nearbyLiveFeedLoader.getF116508d();
        StringBuilder sb6 = new StringBuilder("calculateIndex : ");
        boolean z16 = data.f102197b;
        sb6.append(z16);
        m2.j(f116508d, sb6.toString(), null);
        if (!z16) {
            return super.calculateIndex(data);
        }
        Iterator it = nearbyLiveFeedLoader.getDataList().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            j5 j5Var = (j5) it.next();
            if ((j5Var instanceof e4) && kotlin.jvm.internal.o.b(((e4) j5Var).f355331d.getString(1), a3.f181964e.getString(R.string.h6n))) {
                break;
            }
            i16++;
        }
        Integer numValueOf = Integer.valueOf(i16);
        Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
        return (num != null ? num.intValue() : 0) + 1;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeLoadMore(IResponse response, di5.l lVar) {
        LinkedList linkedList;
        int i16;
        kotlin.jvm.internal.o.g(response, "response");
        Object request = response.getRequest();
        kotlin.jvm.internal.o.e(request, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader.FinderLiveFriendsRequest");
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15593a;
        int i17 = ((l) request).f15555h;
        if (i17 == 0) {
            NearbyLiveFeedLoader.c(nearbyLiveFeedLoader, false, response.getHasMore(), "mergeLoadMore0");
            super.mergeLoadMore(response, lVar);
            ah0.v.V(new n(nearbyLiveFeedLoader));
            return;
        }
        if (i17 == 1) {
            NearbyLiveFeedLoader.c(nearbyLiveFeedLoader, true, response.getHasMore(), "mergeLoadMore1");
            q3 q3Var = new q3(1);
            List incrementList = response.getIncrementList();
            q3Var.f352594g = incrementList != null ? incrementList.isEmpty() : true;
            q3Var.f352593f = true;
            q3Var.f352589b = 1;
            List incrementList2 = response.getIncrementList();
            if (incrementList2 == null) {
                incrementList2 = new LinkedList();
            }
            Iterator it = nearbyLiveFeedLoader.getDataList().iterator();
            int i18 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                }
                j5 j5Var = (j5) it.next();
                if ((j5Var instanceof kr) && ((kr) j5Var).f101353e == 4) {
                    break;
                } else {
                    i18++;
                }
            }
            LinkedList linkedList2 = i18 > 0 ? new LinkedList(nearbyLiveFeedLoader.getDataList().subList(0, i18)) : new LinkedList(nearbyLiveFeedLoader.getDataList());
            if (i18 <= 0 || (i16 = i18 + 1) >= nearbyLiveFeedLoader.getDataList().size()) {
                boolean hasMore = response.getHasMore();
                String f116508d = nearbyLiveFeedLoader.getF116508d();
                StringBuilder sb6 = new StringBuilder("checkIfAddOldRecommendList isFetchFollowMoreResp:true hasMoreFollowList:");
                sb6.append(hasMore);
                sb6.append(" recommendFeedList:");
                LinkedList linkedList3 = nearbyLiveFeedLoader.f114563u;
                sb6.append(linkedList3.size());
                m2.j(f116508d, sb6.toString(), null);
                linkedList = !hasMore ? linkedList3 : new LinkedList();
            } else {
                boolean hasMore2 = response.getHasMore();
                LinkedList linkedList4 = new LinkedList(nearbyLiveFeedLoader.getDataList().subList(i16, nearbyLiveFeedLoader.getDataList().size()));
                m2.j(nearbyLiveFeedLoader.getF116508d(), "checkIfSaveRecommendList isFetchFollowMoreResp:true hasMoreFollowList:" + hasMore2 + " recommendList:" + linkedList4.size(), null);
                linkedList = nearbyLiveFeedLoader.f114563u;
                linkedList.clear();
                linkedList.addAll(linkedList4);
            }
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            kotlin.jvm.internal.f0 f0Var3 = new kotlin.jvm.internal.f0();
            kotlin.jvm.internal.f0 f0Var4 = new kotlin.jvm.internal.f0();
            LinkedList linkedList5 = new LinkedList(nearbyLiveFeedLoader.getDataList());
            LinkedList linkedList6 = new LinkedList();
            linkedList6.addAll(linkedList2);
            linkedList6.addAll(incrementList2);
            if (!response.getHasMore()) {
                linkedList6.addAll(linkedList);
                if (i18 > 0) {
                    f0Var3.f292775d = i18;
                    f0Var4.f292775d = 1;
                    f0Var.f292775d = i18;
                    f0Var2.f292775d = incrementList2.size() + linkedList.size();
                } else {
                    f0Var3.f292775d = -1;
                    f0Var4.f292775d = 0;
                    f0Var.f292775d = linkedList5.size();
                    f0Var2.f292775d = incrementList2.size() + linkedList.size();
                }
            } else if (i18 > 0) {
                f0Var3.f292775d = i18;
                f0Var4.f292775d = linkedList.size() + 1;
                f0Var.f292775d = i18;
                f0Var2.f292775d = incrementList2.size();
            } else {
                f0Var3.f292775d = -1;
                f0Var4.f292775d = 0;
                f0Var.f292775d = linkedList5.size();
                f0Var2.f292775d = incrementList2.size();
            }
            String strO = j42.i0.o(linkedList6);
            String strO2 = j42.i0.o(linkedList5);
            String strO3 = j42.i0.o(linkedList);
            m2.j(nearbyLiveFeedLoader.getF116508d(), "mergeLoadMore() hasMore:" + response.getHasMore() + " moreFollowCardIndex:" + i18 + " removeIndex:" + f0Var3.f292775d + "  removeSize:" + f0Var4.f292775d + " insertIndex:" + f0Var.f292775d + "  insertSize:" + f0Var2.f292775d + " newList:" + strO + " oldList:" + strO2 + " oldRecommendList:" + strO3, null);
            ah0.v.V(new o(this.f15593a, linkedList6, f0Var3, f0Var4, f0Var, f0Var2, q3Var, lVar, response));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f2  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mergeRefresh(com.tencent.mm.plugin.finder.feed.model.internal.IResponse r20, di5.l r21) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.q.mergeRefresh(com.tencent.mm.plugin.finder.feed.model.internal.IResponse, di5.l):void");
    }
}
