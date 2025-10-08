package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class i5 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final int f102078d;

    /* renamed from: e, reason: collision with root package name */
    public final int f102079e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMixAllFeedLoader f102080f;

    public i5(FinderMixAllFeedLoader finderMixAllFeedLoader, int i16, int i17) {
        this.f102080f = finderMixAllFeedLoader;
        this.f102078d = i16;
        this.f102079e = i17;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        ArrayList arrayList;
        j5 j5Var = new j5(0, 0, "");
        FinderMixAllFeedLoader finderMixAllFeedLoader = this.f102080f;
        if (finderMixAllFeedLoader.f101665d) {
            s9 cache = finderMixAllFeedLoader.getCache();
            j5Var.setIncrementList(cache != null ? cache.f102466a : null);
            s9 cache2 = finderMixAllFeedLoader.getCache();
            j5Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        } else {
            j5Var.setIncrementList(cl2.d0.i(cl2.e0.f24667a, finderMixAllFeedLoader.getPageName(), null, 2, null));
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("FinderMixAllFeedLoader_");
        sb6.append(this.f102078d);
        sb6.append('_');
        sb6.append(this.f102079e);
        sb6.append(" fetchInit incrementList size=");
        List incrementList = j5Var.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        sb6.append(' ');
        List<sf2.j5> incrementList2 = j5Var.getIncrementList();
        if (incrementList2 != null) {
            arrayList = new ArrayList(ph5.d0.q(incrementList2, 10));
            for (sf2.j5 j5Var2 : incrementList2) {
                arrayList.add("type=" + j5Var2.h() + ",id=" + j5Var2.getItemId());
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        return j5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r12, int r13, java.lang.String r14, com.tencent.mm.modelbase.n1 r15) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.i5.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderMixAllFeedLoader finderMixAllFeedLoader = this.f102080f;
        return new g32.e5(this.f102078d, finderMixAllFeedLoader.getLastBuffer(), finderMixAllFeedLoader.getContextObj(), this.f102079e);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderMixAllFeedLoader finderMixAllFeedLoader = this.f102080f;
        return new g32.e5(this.f102078d, finderMixAllFeedLoader.getLastBuffer(), finderMixAllFeedLoader.getContextObj(), this.f102079e);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(11934);
    }
}
