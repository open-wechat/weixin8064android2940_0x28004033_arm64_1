package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.ui.FinderTopicFeedUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.bb2;
import wq4.c51;
import wq4.d51;
import wq4.sr2;
import wq4.vb5;
import wq4.vr2;
import wq4.xx4;

/* loaded from: classes2.dex */
public final class b9 extends com.tencent.mm.plugin.finder.feed.model.internal.p0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.model.internal.n0 f101861d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f101862e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public pj0.t f101863f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderTopicFeedLoader f101864g;

    public b9(FinderTopicFeedLoader finderTopicFeedLoader) {
        this.f101864g = finderTopicFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.f101864g.f101807q = false;
        pj0.t tVar = new pj0.t("FinderTopicFeedSingleTaskExecutor");
        tVar.e();
        this.f101863f = tVar;
        rg0.j1.d().a(817, this);
    }

    public final void b(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        List incrementList;
        sf2.j5 j5Var;
        if (n1Var instanceof g32.r5) {
            boolean zRemove = this.f101862e.remove(n1Var);
            com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "isRemoved :" + zRemove, null);
            if (zRemove) {
                FinderTopicFeedLoader finderTopicFeedLoader = this.f101864g;
                int i18 = finderTopicFeedLoader.f101797d;
                if (i18 == 7 || i18 == 12) {
                    g32.r5 r5Var = (g32.r5) n1Var;
                    if (r5Var.U() == 7 && r5Var.V() != finderTopicFeedLoader.f101811u) {
                        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "activity request ignore not my tab innerTabType:" + finderTopicFeedLoader.f101811u + "  tabType: " + r5Var.V(), null);
                        return;
                    }
                    if (r5Var.U() == 12) {
                        com.tencent.mm.protobuf.f fVar = r5Var.f235673g.f66620a.f66594a;
                        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListRequest");
                        if (((c51) fVar).getLong(13) != finderTopicFeedLoader.f101809s) {
                            com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "activity request ignore not my tab innerTabType:" + finderTopicFeedLoader.f101811u + " eventTopicId:" + finderTopicFeedLoader.f101809s + " tabType: " + r5Var.V(), null);
                            return;
                        }
                    }
                    if (r5Var.U() != 7 && r5Var.U() != 12) {
                        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "other type request if current is activity ignore!! innerTabType:" + finderTopicFeedLoader.f101811u + "  tabType: " + r5Var.V(), null);
                        return;
                    }
                }
                g32.r5 r5Var2 = (g32.r5) n1Var;
                com.tencent.mm.protobuf.f fVar2 = r5Var2.f235673g.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
                g9 g9Var = new g9(i16, i17, (vr2) ((d51) fVar2).getCustom(5), str);
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "handleScene errType:" + i16 + " errCode:" + i17, null);
                if (i16 == 0 && i17 == 0) {
                    com.tencent.mm.modelbase.o oVar = r5Var2.f235673g;
                    com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
                    g9Var.setLastBuffer(((d51) fVar3).getByteString(2));
                    com.tencent.mm.protobuf.f fVar4 = oVar.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
                    g9Var.f102028b = ((d51) fVar4).getLong(4);
                    LinkedList linkedListT = r5Var2.T();
                    ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListT, 10));
                    Iterator it = linkedListT.iterator();
                    while (it.hasNext()) {
                        FinderItem finderItemA = FinderItem.Companion.a((FinderObject) it.next(), 64);
                        FinderTopicFeedUI.F.put(Long.valueOf(finderItemA.getId()), finderItemA);
                        arrayList.add(dl2.t.f214868a.p(finderItemA));
                    }
                    g9Var.setIncrementList(arrayList);
                    String tag = getTAG();
                    StringBuilder sb6 = new StringBuilder("handleScene incrementList :");
                    List incrementList2 = g9Var.getIncrementList();
                    sb6.append(incrementList2 != null ? incrementList2.size() : 0);
                    sb6.append(", pullType: ");
                    sb6.append(r5Var2.f235676m);
                    sb6.append(", hasMore: ");
                    sb6.append(r5Var2.S() != 0);
                    com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
                    if (r5Var2.f235678o == 4) {
                        List incrementList3 = g9Var.getIncrementList();
                        if ((incrementList3 != null ? incrementList3.size() : 0) > 0 && (incrementList = g9Var.getIncrementList()) != null && (j5Var = (sf2.j5) incrementList.get(0)) != null) {
                            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                            String strT = ah0.v.t(baseFinderFeed.getFeedObject().field_id);
                            sr2 sr2VarR = r5Var2.R();
                            Object string = sr2VarR != null ? sr2VarR.getString(3) : null;
                            if (string == null) {
                                string = 0;
                            }
                            baseFinderFeed.q1(kotlin.jvm.internal.o.b(strT, string));
                        }
                    }
                    g9Var.setPullType(r5Var2.f235676m);
                    g9Var.setHasMore(r5Var2.S() != 0);
                    com.tencent.mm.protobuf.f fVar5 = oVar.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar5, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
                    g9Var.f102029c = (vb5) ((d51) fVar5).getCustom(7);
                    com.tencent.mm.protobuf.f fVar6 = oVar.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar6, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
                    xx4 xx4Var = (xx4) ((d51) fVar6).getCustom(8);
                    g9Var.f102030d = xx4Var != null ? xx4Var.getString(0) : null;
                    com.tencent.mm.protobuf.f fVar7 = oVar.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar7, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
                    vr2 vr2Var = (vr2) ((d51) fVar7).getCustom(5);
                    g9Var.f102032f = vr2Var != null ? (bb2) vr2Var.getCustom(10) : null;
                    g9Var.setBgmInfo(r5Var2.R());
                    com.tencent.mm.protobuf.f fVar8 = oVar.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar8, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
                    vr2 vr2Var2 = (vr2) ((d51) fVar8).getCustom(5);
                    g9Var.f102033g = vr2Var2 != null ? vr2Var2.getInteger(13) : 0;
                    com.tencent.mm.protobuf.f fVar9 = oVar.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar9, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetTopicListResponse");
                    vr2 vr2Var3 = (vr2) ((d51) fVar9).getCustom(5);
                    g9Var.f102034h = vr2Var3 != null ? vr2Var3.getInteger(15) : 0;
                    getTAG();
                    g9Var.f102031e = r5Var2.f235677n;
                }
                com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var = this.f101861d;
                if (n0Var != null) {
                    n0Var.onFetchDone(g9Var);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        pj0.t tVar = this.f101863f;
        if (tVar != null) {
            tVar.reset();
        }
        this.f101863f = null;
        rg0.j1.d().s(817, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        pj0.t tVar = this.f101863f;
        if (tVar != null) {
            tVar.b(new pj0.r(new a9(obj, this, callback), null, 2, null));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderTopicFeedLoader finderTopicFeedLoader = this.f101864g;
        oh5.f0 f0Var = null;
        if (finderTopicFeedLoader.f101813w) {
            s9 cache = finderTopicFeedLoader.getCache();
            if (cache != null) {
                String tag = getTAG();
                StringBuilder sb6 = new StringBuilder("topic fetchInit size:");
                ArrayList arrayList = cache.f102466a;
                sb6.append(arrayList.size());
                com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
                g9 g9Var = new g9(0, 0, null, "");
                g9Var.setIncrementList(arrayList);
                g9Var.setPullType(1000);
                g9Var.setLastBuffer(cache.f102467b);
                callback.onFetchDone(g9Var);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                callback.onFetchDone(new com.tencent.mm.plugin.finder.feed.model.internal.b0());
                return;
            }
            return;
        }
        to2.b2 b2VarA3 = finderTopicFeedLoader.f101815y.A3(to2.d2.f366195g.a(finderTopicFeedLoader.f101809s, finderTopicFeedLoader.f101810t, finderTopicFeedLoader.f101798e, finderTopicFeedLoader.f101800g, finderTopicFeedLoader.f101811u), false);
        String tag2 = getTAG();
        StringBuilder sb7 = new StringBuilder("[fetchInit] topic:");
        vr2 vr2Var = b2VarA3.f366174c;
        sb7.append(vr2Var != null ? vr2Var.getString(0) : null);
        sb7.append(" size:");
        sb7.append(b2VarA3.f366173b.size());
        com.tencent.mm.sdk.platformtools.m2.j(tag2, sb7.toString(), null);
        if (b2VarA3.f366174c == null || !(!b2VarA3.f366173b.isEmpty())) {
            callback.onFetchDone(new com.tencent.mm.plugin.finder.feed.model.internal.b0());
            return;
        }
        g9 g9Var2 = new g9(0, 0, b2VarA3.f366174c, "");
        g9Var2.setIncrementList(b2VarA3.f366173b);
        g9Var2.setPullType(1000);
        callback.onFetchDone(g9Var2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("errType ");
        sb6.append(i16);
        sb6.append(", errCode ");
        sb6.append(i17);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(" activeTabType:");
        FinderTopicFeedLoader finderTopicFeedLoader = this.f101864g;
        sb6.append(finderTopicFeedLoader.f101812v);
        sb6.append(" innerTabType:");
        sb6.append(finderTopicFeedLoader.f101811u);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        int i18 = finderTopicFeedLoader.f101797d;
        if (i18 != 7 && i18 != 12) {
            if (n1Var != null) {
                b(i16, i17, str, n1Var);
            }
        } else {
            int i19 = finderTopicFeedLoader.f101812v;
            if ((i19 == -1 || i19 == finderTopicFeedLoader.f101811u) && n1Var != null) {
                b(i16, i17, str, n1Var);
            }
        }
    }
}
