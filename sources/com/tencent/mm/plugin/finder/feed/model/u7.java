package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class u7 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f102518d = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f102519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderRingtoneTimelineLoader f102520f;

    public u7(FinderRingtoneTimelineLoader finderRingtoneTimelineLoader) {
        this.f102520f = finderRingtoneTimelineLoader;
        this.f102519e = oh5.h.a(new t7(finderRingtoneTimelineLoader, this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "fetchInit", null);
        v7 v7Var = new v7(0, 0, "");
        FinderRingtoneTimelineLoader finderRingtoneTimelineLoader = this.f102520f;
        s9 cache = finderRingtoneTimelineLoader.getCache();
        v7Var.setIncrementList(cache != null ? cache.f102466a : null);
        s9 cache2 = finderRingtoneTimelineLoader.getCache();
        v7Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        return v7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        kotlinx.coroutines.y0.e(this.f102518d, null, 1, null);
        super.dead();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(fVar instanceof wz0)) {
            return null;
        }
        v7 v7Var = new v7(i16, i17, str);
        ArrayList arrayList = new ArrayList();
        wz0 wz0Var = (wz0) fVar;
        FinderObject finderObject = (FinderObject) wz0Var.getCustom(2);
        if (finderObject != null) {
            arrayList.add(finderObject);
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(dl2.t.f214868a.p(FinderItem.Companion.a((FinderObject) it.next(), 256)));
        }
        v7Var.setIncrementList(arrayList2);
        dl2.t.f214868a.j(arrayList, 256, this.f102520f.getContextObj());
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList = v7Var.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        v7Var.setPullType(0);
        v7Var.setLastBuffer(wz0Var.getByteString(3));
        v7Var.setHasMore(false);
        return v7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f102518d, null, null, new s7(this, callback, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderRingtoneTimelineLoader finderRingtoneTimelineLoader = this.f102520f;
        return new g32.w3(finderRingtoneTimelineLoader.f101768d, finderRingtoneTimelineLoader.f101769e, 2, 2, "", false, null, null, 0L, null, false, false, null, finderRingtoneTimelineLoader.getContextObj(), 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100640, null);
    }
}
