package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.LinkedList;
import java.util.List;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class y00 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public int f105248a;

    /* renamed from: b */
    public final /* synthetic */ FinderTopicTimelineUIContract$RelativeLoader f105249b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y00(FinderTopicTimelineUIContract$RelativeLoader finderTopicTimelineUIContract$RelativeLoader) {
        super(finderTopicTimelineUIContract$RelativeLoader, false, 1, null);
        this.f105249b = finderTopicTimelineUIContract$RelativeLoader;
        this.f105248a = 1000;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeDataAndNotify(int i16, List list, boolean z16, Object obj) {
        FinderTopicTimelineUIContract$RelativeLoader finderTopicTimelineUIContract$RelativeLoader = this.f105249b;
        ss0 ss0Var = finderTopicTimelineUIContract$RelativeLoader.f100344q;
        if (!(ss0Var != null && ss0Var.getInteger(10) == 2) || this.f105248a != 19) {
            return super.mergeDataAndNotify(i16, list, z16, obj);
        }
        this.f105248a = 1000;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, list.size(), new LinkedList(), false, false, 24, null);
        finderTopicTimelineUIContract$RelativeLoader.getDataList().addAll(0, list);
        finderTopicTimelineUIContract$RelativeLoader.getDispatcher().d(0, list.size());
        return x0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        this.f105248a = response.getPullType();
        s65.q3 q3Var = new s65.q3(0);
        if (response.getErrType() == 0 && response.getErrCode() == 0) {
            q3Var.f352589b = 1;
        } else {
            q3Var.f352589b = -1;
        }
        q3Var.f352592e = Integer.valueOf(response.getPullType());
        ah0.v.V(new x00(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(response.getHasMore() ? 2 : 6, response.getIncrementList(), false, null, 12, null), q3Var, this.f105249b, lVar, response));
    }
}
