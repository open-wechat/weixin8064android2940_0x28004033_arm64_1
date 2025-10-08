package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.ip0;

/* loaded from: classes2.dex */
public final class a2 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f101824d;

    public a2(FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader) {
        this.f101824d = finderFeedShareRelativeListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        z1 z1Var = new z1(0, 0, "", "", null, null, 0, null, null, 480, null);
        z1Var.setPullType(1000);
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f101824d;
        s9 cache = finderFeedShareRelativeListLoader.getCache();
        if (cache != null) {
            ArrayList arrayList = cache.f102466a;
            if (!(true ^ (arrayList == null || arrayList.isEmpty()))) {
                cache = null;
            }
            if (cache != null) {
                String tag = getTAG();
                StringBuilder sb6 = new StringBuilder("UserPageDataFetcher callInit: use old data list, size: ");
                ArrayList arrayList2 = cache.f102466a;
                sb6.append(arrayList2.size());
                com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
                z1Var.setIncrementList(arrayList2);
                s9 cache2 = finderFeedShareRelativeListLoader.getCache();
                z1Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
            }
        }
        return z1Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        if (scene instanceof g32.r4) {
            g32.r4 r4Var = (g32.r4) scene;
            com.tencent.mm.modelbase.o oVar = r4Var.f235669g;
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAdUserPageResponse");
            if (!(((ip0) fVar).getInteger(16) == 1)) {
                z1 z1Var = new z1(i16, i17, str, "", null, null, 0, null, null, com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, null);
                boolean z16 = (i16 == 0 && i17 == 0) ? r4Var.f235671i : true;
                int i18 = r4Var.f235672m;
                z1Var.setPullType(i18);
                com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAdUserPageResponse");
                z1Var.setLastBuffer(((ip0) fVar2).getByteString(9));
                z1Var.setHasMore(z16);
                com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAdUserPageResponse");
                String string = ((ip0) fVar3).getString(17);
                if (string == null) {
                    string = "";
                }
                z1Var.f102626a = string;
                com.tencent.mm.protobuf.f fVar4 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAdUserPageResponse");
                LinkedList<FinderObject> list = ((ip0) fVar4).getList(1);
                if (list == null) {
                    list = new LinkedList();
                }
                FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f101824d;
                al2 contextObj = finderFeedShareRelativeListLoader.getContextObj();
                if (contextObj != null) {
                    for (FinderObject finderObject : list) {
                        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        ((fk2.f3) mVarC).se(finderObject, contextObj.getInteger(5), null);
                    }
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(dl2.t.f214868a.p(FinderItem.Companion.a((FinderObject) it.next(), 256)));
                }
                arrayList.addAll(arrayList2);
                if (i18 == 0 && finderFeedShareRelativeListLoader.getDataList().size() == 1 && (finderFeedShareRelativeListLoader.getDataList().get(0) instanceof BaseFinderFeed) && list.size() > 0) {
                    Object obj = finderFeedShareRelativeListLoader.getDataList().get(0);
                    BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
                    FinderObject finderObject2 = (FinderObject) list.get(0);
                    if (baseFinderFeed != null && finderObject2 != null && baseFinderFeed.getFeedObject().getId() == finderObject2.getId()) {
                        FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
                        if (feedObject.getAdFlag() != finderObject2.getAdFlag()) {
                            com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "replace adFlag " + feedObject.getAdFlag(), null);
                            finderObject2.setAdFlag(feedObject.getAdFlag());
                        }
                        if (finderObject2.getHotWordInfo() == null && feedObject.getHotWordInfo() != null) {
                            finderObject2.setHotWordInfo(feedObject.getHotWordInfo());
                            com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "replace hotWordInfo " + feedObject.getHotWordInfo(), null);
                        }
                    }
                }
                z1Var.setIncrementList(arrayList);
                return z1Var;
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        long id6;
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f101824d;
        int size = finderFeedShareRelativeListLoader.getDataList().size() - 1;
        while (true) {
            id6 = 0;
            if (-1 >= size) {
                break;
            }
            sf2.j5 j5Var = (sf2.j5) finderFeedShareRelativeListLoader.getDataList().get(size);
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.getFeedObject().getId() != 0) {
                    id6 = baseFinderFeed.getFeedObject().getId();
                    break;
                }
            }
            size--;
        }
        return new g32.r4(finderFeedShareRelativeListLoader.K, finderFeedShareRelativeListLoader.f101566d, finderFeedShareRelativeListLoader.f101567e, id6, finderFeedShareRelativeListLoader.getLastBuffer(), 2, finderFeedShareRelativeListLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f101824d;
        return new g32.r4(finderFeedShareRelativeListLoader.K, finderFeedShareRelativeListLoader.f101566d, finderFeedShareRelativeListLoader.f101567e, 0L, finderFeedShareRelativeListLoader.getLastBuffer(), 0, finderFeedShareRelativeListLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(6692);
    }
}
