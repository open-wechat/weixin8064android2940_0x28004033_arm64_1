package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.al2;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class c2 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public final /* synthetic */ FinderFloatBallDetailLoader f101879d;

    public c2(FinderFloatBallDetailLoader finderFloatBallDetailLoader) {
        this.f101879d = finderFloatBallDetailLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        ArrayList arrayList;
        FinderFloatBallDetailLoader finderFloatBallDetailLoader = this.f101879d;
        d2 d2Var = new d2(finderFloatBallDetailLoader, 0, 0, "");
        d2Var.setPullType(1000);
        s9 cache = finderFloatBallDetailLoader.getCache();
        if (cache != null && (arrayList = cache.f102466a) != null) {
            com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "fetchInit: use old data list, size: " + arrayList.size(), null);
            d2Var.setIncrementList(arrayList);
            s9 cache2 = finderFloatBallDetailLoader.getCache();
            d2Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
            Object objY = ph5.n0.Y(arrayList, 0);
            BaseFinderFeed baseFinderFeed = objY instanceof BaseFinderFeed ? (BaseFinderFeed) objY : null;
            if (baseFinderFeed != null) {
                finderFloatBallDetailLoader.f101586d = baseFinderFeed.getItemId();
                String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
                kotlin.jvm.internal.o.g(objectNonceId, "<set-?>");
                finderFloatBallDetailLoader.f101587e = objectNonceId;
            }
        }
        return d2Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        di5.p pVar;
        FinderObject finderObject;
        FinderFloatBallDetailLoader finderFloatBallDetailLoader = this.f101879d;
        if (i16 == 0 && i17 == 0) {
            wz0 wz0Var = fVar instanceof wz0 ? (wz0) fVar : null;
            if (wz0Var != null && (finderObject = (FinderObject) wz0Var.getCustom(2)) != null) {
                BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(FinderItem.Companion.a(finderObject, 1));
                baseFinderFeedP.g1(true);
                d2 d2Var = new d2(finderFloatBallDetailLoader, i16, i17, str);
                d2Var.setIncrementList(ph5.b0.c(baseFinderFeedP));
                d2Var.setPullType(0);
                return d2Var;
            }
        } else if (!j42.o.b(i16, i17) && (pVar = finderFloatBallDetailLoader.f101588f) != null) {
            pVar.invoke(Integer.valueOf(i17), str);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public /* bridge */ /* synthetic */ com.tencent.mm.modelbase.i genLoadMoreCgi() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderFloatBallDetailLoader finderFloatBallDetailLoader = this.f101879d;
        long j16 = finderFloatBallDetailLoader.f101586d;
        String str = finderFloatBallDetailLoader.f101587e;
        al2 contextObj = finderFloatBallDetailLoader.getContextObj();
        return new g32.w3(j16, str, contextObj != null ? contextObj.getInteger(5) : 0, 2, "", true, null, null, 0L, null, false, false, null, finderFloatBallDetailLoader.getContextObj(), 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null);
    }
}
