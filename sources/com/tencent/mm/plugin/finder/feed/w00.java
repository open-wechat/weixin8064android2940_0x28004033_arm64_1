package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class w00 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicTimelineUIContract$RelativeLoader f105081d;

    public w00(FinderTopicTimelineUIContract$RelativeLoader finderTopicTimelineUIContract$RelativeLoader) {
        this.f105081d = finderTopicTimelineUIContract$RelativeLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        com.tencent.mm.plugin.finder.feed.model.s9 cache = this.f105081d.getCache();
        if (cache == null) {
            return new v00(0, 0, "");
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("fetchInit size:");
        ArrayList arrayList = cache.f102466a;
        sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        v00 v00Var = new v00(0, 0, "");
        v00Var.setIncrementList(arrayList);
        com.tencent.mm.plugin.finder.feed.model.d dVar = cache.f102469d;
        if (!(dVar instanceof n10)) {
            return v00Var;
        }
        kotlin.jvm.internal.o.e(dVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.TopicCustomData");
        v00Var.setLastBuffer(((n10) dVar).f102689b);
        return v00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0030  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r9, int r10, java.lang.String r11, com.tencent.mm.modelbase.i r12, com.tencent.mm.protobuf.f r13) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.w00.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.i, com.tencent.mm.protobuf.f):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderTopicTimelineUIContract$RelativeLoader finderTopicTimelineUIContract$RelativeLoader = this.f105081d;
        return new g32.n0(finderTopicTimelineUIContract$RelativeLoader.f100342o, finderTopicTimelineUIContract$RelativeLoader.f100343p, finderTopicTimelineUIContract$RelativeLoader.f100346s, finderTopicTimelineUIContract$RelativeLoader.getLastBuffer(), null, finderTopicTimelineUIContract$RelativeLoader.f100345r, finderTopicTimelineUIContract$RelativeLoader.f100347t, finderTopicTimelineUIContract$RelativeLoader.f100348u, finderTopicTimelineUIContract$RelativeLoader.f100349v, null, finderTopicTimelineUIContract$RelativeLoader.getContextObj(), 0.0f, 0.0f, 0, 0, 2, null, null, finderTopicTimelineUIContract$RelativeLoader.f100344q, 0, null, null, null, finderTopicTimelineUIContract$RelativeLoader.f100350w, null, null, null, 125532672, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderTopicTimelineUIContract$RelativeLoader finderTopicTimelineUIContract$RelativeLoader = this.f105081d;
        if (finderTopicTimelineUIContract$RelativeLoader.getCache() == null) {
            return new g32.n0(finderTopicTimelineUIContract$RelativeLoader.f100342o, finderTopicTimelineUIContract$RelativeLoader.f100343p, finderTopicTimelineUIContract$RelativeLoader.f100346s, null, null, finderTopicTimelineUIContract$RelativeLoader.f100345r, finderTopicTimelineUIContract$RelativeLoader.f100347t, finderTopicTimelineUIContract$RelativeLoader.f100348u, finderTopicTimelineUIContract$RelativeLoader.f100349v, null, finderTopicTimelineUIContract$RelativeLoader.getContextObj(), 0.0f, 0.0f, 0, 0, 4, null, null, finderTopicTimelineUIContract$RelativeLoader.f100344q, 0, null, null, null, finderTopicTimelineUIContract$RelativeLoader.f100350w, null, null, null, 125532672, null);
        }
        return null;
    }
}
