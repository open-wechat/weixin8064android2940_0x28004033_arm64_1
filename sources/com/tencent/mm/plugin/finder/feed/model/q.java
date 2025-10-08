package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import wq4.ss0;
import wq4.sz0;

/* loaded from: classes2.dex */
public final class q extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public final /* synthetic */ FinderAudioCollectionLoader f102404d;

    public q(FinderAudioCollectionLoader finderAudioCollectionLoader) {
        this.f102404d = finderAudioCollectionLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        r rVar = new r(0, 0, "");
        s9 cache = this.f102404d.getCache();
        if (cache != null) {
            rVar.setIncrementList(cache.f102466a);
            rVar.setLastBuffer(cache.f102467b);
        }
        return rVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        boolean z16;
        ss0 ss0Var;
        if (!(iVar instanceof g32.i0) || !(fVar instanceof sz0)) {
            return null;
        }
        boolean z17 = (i16 == 0 && i17 == 0 && ((sz0) fVar).getInteger(3) == 0) ? false : true;
        r rVar = new r(i16, i17, str);
        rVar.setHasMore(z17);
        g32.i0 i0Var = (g32.i0) iVar;
        rVar.setPullType(i0Var.f235496t);
        if (i16 == 0 && i17 == 0) {
            sz0 sz0Var = (sz0) fVar;
            rVar.setLastBuffer(sz0Var.getByteString(4));
            if (i0Var.f235496t == 0) {
                ArrayList arrayList = new ArrayList();
                LinkedList<ss0> list = sz0Var.getList(1);
                kotlin.jvm.internal.o.f(list, "getCollection_info(...)");
                for (ss0 ss0Var2 : list) {
                    AbstractCollection<sf2.j5> dataList = this.f102404d.getDataList();
                    if ((dataList instanceof Collection) && dataList.isEmpty()) {
                        z16 = false;
                    } else {
                        for (sf2.j5 j5Var : dataList) {
                            nj2.b bVar = j5Var instanceof nj2.b ? (nj2.b) j5Var : null;
                            if ((bVar == null || (ss0Var = bVar.f311858d) == null || ss0Var.getLong(0) != ss0Var2.getLong(0)) ? false : true) {
                                z16 = true;
                                break;
                            }
                        }
                        z16 = false;
                    }
                    if (!z16) {
                        kotlin.jvm.internal.o.d(ss0Var2);
                        arrayList.add(new nj2.b(ss0Var2));
                    }
                }
                rVar.setIncrementList(arrayList);
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "enter, audio collection incrementList size=" + arrayList.size() + ", cgiDataSize=" + sz0Var.getList(1).size() + ", hasMore=" + z17, null);
            } else {
                LinkedList<ss0> list2 = sz0Var.getList(1);
                kotlin.jvm.internal.o.f(list2, "getCollection_info(...)");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
                for (ss0 ss0Var3 : list2) {
                    kotlin.jvm.internal.o.d(ss0Var3);
                    arrayList2.add(new nj2.b(ss0Var3));
                }
                rVar.setIncrementList(arrayList2);
                String tag = getTAG();
                StringBuilder sb6 = new StringBuilder("bottom, audio collection incrementList size=");
                List incrementList = rVar.getIncrementList();
                sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
                sb6.append(", hasMore=");
                sb6.append(z17);
                com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
            }
        }
        return rVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderAudioCollectionLoader finderAudioCollectionLoader = this.f102404d;
        g32.i0 i0Var = new g32.i0(finderAudioCollectionLoader.f101526d, finderAudioCollectionLoader.getLastBuffer(), finderAudioCollectionLoader.getContextObj(), 1, 0, 16, null);
        i0Var.f235496t = 2;
        return i0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderAudioCollectionLoader finderAudioCollectionLoader = this.f102404d;
        g32.i0 i0Var = new g32.i0(finderAudioCollectionLoader.f101526d, null, finderAudioCollectionLoader.getContextObj(), 1, 0, 16, null);
        i0Var.f235496t = 0;
        return i0Var;
    }
}
