package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import dl.ka;
import java.util.List;

/* loaded from: classes2.dex */
public final class v8 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f102535a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f102536b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(FinderTimelineFeedLoader finderTimelineFeedLoader) {
        super(finderTimelineFeedLoader, false, 1, null);
        this.f102536b = finderTimelineFeedLoader;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f102535a = vs4.c.a();
    }

    public final void a(int i16, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213392d = 0;
        kaVar.f213396h = i16;
        kaVar.f213395g = str;
        kaVar.f213390b = 9;
        feedUpdateEvent.e();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h
    public void cleanDataList(DataBuffer dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        super.cleanDataList(dataList);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a7  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeDataAndNotify(int r26, java.util.List r27, boolean r28, java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 1209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.v8.mergeDataAndNotify(int, java.util.List, boolean, java.lang.Object):com.tencent.mm.plugin.finder.feed.model.internal.x0");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeLoadMore(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        boolean z16 = response instanceof q8;
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102536b;
        if (z16) {
            finderTimelineFeedLoader.getDataListJustForAdapter().setBuffer(((q8) response).f102423b);
        }
        s65.q3 q3Var = new s65.q3(response.getPullType());
        q3Var.f352593f = response.getHasMore();
        q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f88);
        q3Var.f352589b = 2;
        q3Var.f352594g = !response.getHasMore();
        com.tencent.mm.sdk.platformtools.m2.j(finderTimelineFeedLoader.getF116508d(), "[onFetchLoadMoreDone] tabtype=" + finderTimelineFeedLoader.f101777d.f102173d + " reason=" + q3Var, null);
        ah0.v.V(new t8(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(response.getHasMore() ? 1 : 5, response.getIncrementList(), false, null, 12, null), q3Var, this.f102536b, lVar, response));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102536b;
        finderTimelineFeedLoader.f101785o = true;
        int pullType = response.getPullType();
        s65.q3 q3Var = new s65.q3(pullType);
        if (response.getErrType() == 0 && response.getErrCode() == 0) {
            q3Var.f352589b = 1;
        } else {
            q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.nte);
            q3Var.f352589b = -1;
        }
        q3Var.f352592e = response;
        di5.l lVar2 = finderTimelineFeedLoader.f101796z;
        if (lVar2 != null) {
            lVar2.invoke(response);
        }
        q3Var.f352594g = response.getPullType() != 0;
        q3Var.f352593f = response.getHasMore();
        int i16 = 4;
        if (response.getErrType() == 0 && response.getErrCode() == 0 && (pullType == 0 || pullType == 4 || pullType == 1)) {
            if (q3Var.f352595h > 0 || finderTimelineFeedLoader.getDataListJustForAdapter().size() <= 0) {
                q3Var.f352590c = null;
            } else {
                q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.erb);
            }
        }
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(bj2.k.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h32.c0 c0Var = finderTimelineFeedLoader.f101779f;
        int i17 = c0Var.f258715h;
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = finderTimelineFeedLoader.f101777d;
        boolean z16 = i17 == 1 && m0Var.f102173d == 4 && !finderTimelineFeedLoader.f101784n;
        boolean z17 = cl2.k.f24702a.h(c0Var.f258711d) != null;
        if (finderTimelineFeedLoader.f101790t != 0) {
            finderTimelineFeedLoader.f101790t = 0L;
            q3Var.f352597j = false;
            i16 = 13;
        } else {
            if (z16 && z17) {
                q3Var.f352597j = true;
            } else {
                sf2.j5 j5Var = (sf2.j5) ph5.n0.X(finderTimelineFeedLoader.getDataListJustForAdapter());
                if (j5Var != null && j5Var.getItemId() == finderTimelineFeedLoader.f101791u) {
                    finderTimelineFeedLoader.f101791u = 0L;
                    q3Var.f352597j = true;
                } else if (response.getHasMore()) {
                    q3Var.f352597j = false;
                    if (response.getPullType() == 0) {
                        if (!c0Var.f258718k || !c0Var.f258719l.contains(Integer.valueOf(m0Var.f102173d)) || !j42.e.a()) {
                            i16 = 10;
                        }
                    } else if (response.getPullType() == 1 && finderTimelineFeedLoader.f101786p) {
                        finderTimelineFeedLoader.f101786p = false;
                    }
                } else {
                    q3Var.f352597j = false;
                    i16 = 6;
                }
                i16 = 11;
            }
            i16 = 9;
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderTimelineFeedLoader.getF116508d(), "[onFetchRefreshDone] tabType=" + m0Var.f102173d + " opType:" + i16 + " isNeedClear:" + response.getIsNeedClear() + " reason=" + q3Var, null);
        ah0.v.V(new u8(this, response, z16, new com.tencent.mm.plugin.finder.feed.model.internal.b1(i16, response.getIncrementList(), response.getIsNeedClear(), response.getRequest()), q3Var, this.f102536b, lVar));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public boolean needCleanWhenRefresh(List newList) {
        kotlin.jvm.internal.o.g(newList, "newList");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onDataReplace(com.tencent.mm.plugin.finder.feed.model.internal.r0 r9, int r10) {
        /*
            r8 = this;
            sf2.j5 r9 = (sf2.j5) r9
            java.lang.String r0 = "feed"
            kotlin.jvm.internal.o.g(r9, r0)
            com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader r0 = r8.f102536b
            java.lang.Object r1 = r0.safeGet(r10)
            sf2.j5 r1 = (sf2.j5) r1
            boolean r2 = r9 instanceof sf2.g1
            r3 = 0
            if (r2 == 0) goto La4
            boolean r2 = r1 instanceof sf2.g1
            if (r2 == 0) goto La4
            sf2.l r2 = sf2.m.f355457e
            r4 = r1
            sf2.g1 r4 = (sf2.g1) r4
            java.util.ArrayList r4 = r4.f()
            r5 = r9
            sf2.g1 r5 = (sf2.g1) r5
            java.util.ArrayList r5 = r5.f()
            sf2.m r2 = r2.a(r4, r5)
            java.util.ArrayList r4 = r2.f355458a
            r5 = 1
            if (r4 == 0) goto L3a
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L38
            goto L3a
        L38:
            r4 = r3
            goto L3b
        L3a:
            r4 = r5
        L3b:
            if (r4 == 0) goto L4d
            java.util.ArrayList r4 = r2.f355459b
            if (r4 == 0) goto L4a
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L48
            goto L4a
        L48:
            r4 = r3
            goto L4b
        L4a:
            r4 = r5
        L4b:
            if (r4 != 0) goto L4e
        L4d:
            r3 = r5
        L4e:
            java.lang.String r4 = r2.f355460c
            r8.a(r5, r4)
            java.lang.String r4 = r2.f355461d
            r6 = 2
            r8.a(r6, r4)
            java.lang.String r4 = r0.getF116508d()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "[updateLiveList] onDataReplace oriData:"
            r6.<init>(r7)
            r6.append(r1)
            java.lang.String r1 = " newData:"
            r6.append(r1)
            r6.append(r9)
            java.lang.String r9 = ", update:"
            r6.append(r9)
            r6.append(r3)
            java.lang.String r9 = ", increment username:"
            r6.append(r9)
            java.lang.String r9 = r2.f355460c
            r6.append(r9)
            java.lang.String r9 = ", remove username:"
            r6.append(r9)
            java.lang.String r9 = r2.f355461d
            r6.append(r9)
            java.lang.String r9 = r6.toString()
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r1)
            com.tencent.mm.plugin.finder.feed.model.internal.j0 r9 = r0.getDispatcher()
            if (r3 == 0) goto L9d
            r9.b(r10, r5)
            goto La4
        L9d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r9.c(r10, r5, r0)
        La4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.v8.onDataReplace(com.tencent.mm.plugin.finder.feed.model.internal.r0, int):boolean");
    }
}
