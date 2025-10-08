package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class p6 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public final /* synthetic */ FinderProfileLiveUserPageTimeLineLoader f102395a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(FinderProfileLiveUserPageTimeLineLoader finderProfileLiveUserPageTimeLineLoader) {
        super(finderProfileLiveUserPageTimeLineLoader, false, 1, null);
        this.f102395a = finderProfileLiveUserPageTimeLineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        super.mergeRefresh(response, lVar);
        FinderProfileLiveUserPageTimeLineLoader finderProfileLiveUserPageTimeLineLoader = this.f102395a;
        finderProfileLiveUserPageTimeLineLoader.getDataList().clear();
        AbstractCollection dataList = finderProfileLiveUserPageTimeLineLoader.getDataList();
        List incrementList = response.getIncrementList();
        dataList.addAll(incrementList != null ? ph5.n0.Q0(incrementList) : new ArrayList());
    }
}
