package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.y52;

/* loaded from: classes2.dex */
public final class n6 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileLiveUserPageTimeLineLoader f102344d;

    public n6(FinderProfileLiveUserPageTimeLineLoader finderProfileLiveUserPageTimeLineLoader) {
        this.f102344d = finderProfileLiveUserPageTimeLineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        FinderItem feedObject;
        o6 o6Var = new o6(0, 0, "");
        FinderProfileLiveUserPageTimeLineLoader finderProfileLiveUserPageTimeLineLoader = this.f102344d;
        s9 cache = finderProfileLiveUserPageTimeLineLoader.getCache();
        if (cache == null || (arrayList3 = cache.f102466a) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : arrayList3) {
                sf2.j5 j5Var = (sf2.j5) obj;
                BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                if ((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || feedObject.getMediaType() != 4) ? false : true) {
                    arrayList.add(obj);
                }
            }
        }
        o6Var.setIncrementList(arrayList);
        s9 cache2 = finderProfileLiveUserPageTimeLineLoader.getCache();
        o6Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        s9 cache3 = finderProfileLiveUserPageTimeLineLoader.getCache();
        if (cache3 != null && (arrayList2 = cache3.f102466a) != null) {
            finderProfileLiveUserPageTimeLineLoader.f101717g.addAll(arrayList2);
        }
        return o6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        com.tencent.mm.modelbase.o oVar;
        kotlin.jvm.internal.o.g(scene, "scene");
        if (!(scene instanceof i62.t0)) {
            return null;
        }
        o6 o6Var = new o6(i16, i17, str);
        i62.t0 t0Var = (i62.t0) scene;
        com.tencent.mm.protobuf.f fVar = t0Var.f267355h.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveUserPageResponse");
        o6Var.setHasMore(((y52) fVar).getInteger(4) == 1);
        List listQ = t0Var.Q();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listQ, 10));
        Iterator it = listQ.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            oVar = t0Var.f267355h;
            if (!zHasNext) {
                break;
            }
            sf2.o2 o2Var = new sf2.o2((FinderObject) it.next(), 2);
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveUserPageResponse");
            FinderContact finderContact = (FinderContact) ((y52) fVar2).getCustom(5);
            o2Var.P0(finderContact != null ? b32.d.h(finderContact, null, false, 3, null) : null);
            arrayList.add(o2Var);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (((sf2.o2) next).S1() == 4) {
                arrayList2.add(next);
            }
        }
        o6Var.setIncrementList(arrayList2);
        int pullType = o6Var.getPullType();
        FinderProfileLiveUserPageTimeLineLoader finderProfileLiveUserPageTimeLineLoader = this.f102344d;
        if (pullType == 0) {
            finderProfileLiveUserPageTimeLineLoader.f101717g.clear();
        }
        finderProfileLiveUserPageTimeLineLoader.f101717g.addAll(arrayList);
        com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveUserPageResponse");
        o6Var.setLastBuffer(((y52) fVar3).getByteString(3));
        o6Var.setPullType(t0Var.f267354g);
        return o6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderProfileLiveUserPageTimeLineLoader finderProfileLiveUserPageTimeLineLoader = this.f102344d;
        i62.t0 t0Var = new i62.t0(finderProfileLiveUserPageTimeLineLoader.f101714d, finderProfileLiveUserPageTimeLineLoader.f101715e, finderProfileLiveUserPageTimeLineLoader.getLastBuffer(), finderProfileLiveUserPageTimeLineLoader.getContextObj());
        t0Var.f267354g = 2;
        return t0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderProfileLiveUserPageTimeLineLoader finderProfileLiveUserPageTimeLineLoader = this.f102344d;
        i62.t0 t0Var = new i62.t0(finderProfileLiveUserPageTimeLineLoader.f101714d, finderProfileLiveUserPageTimeLineLoader.f101715e, null, finderProfileLiveUserPageTimeLineLoader.getContextObj());
        t0Var.f267354g = 0;
        return t0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(5870);
    }
}
