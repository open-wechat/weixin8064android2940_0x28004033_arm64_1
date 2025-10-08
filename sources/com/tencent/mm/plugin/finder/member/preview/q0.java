package com.tencent.mm.plugin.finder.member.preview;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.dn0;
import wq4.p20;

/* loaded from: classes2.dex */
public final class q0 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPreviewFeedListLoader f114348d;

    public q0(FinderPreviewFeedListLoader finderPreviewFeedListLoader) {
        this.f114348d = finderPreviewFeedListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof zo.n) || !(fVar instanceof dn0)) {
            return null;
        }
        boolean z16 = true;
        if (i16 == 0 && i17 == 0 && ((dn0) fVar).f397446f == 0) {
            z16 = false;
        }
        o0 o0Var = new o0(i16, i17, str);
        LinkedList<p20> collection_feed_list = ((dn0) fVar).f397444d;
        kotlin.jvm.internal.o.f(collection_feed_list, "collection_feed_list");
        ArrayList arrayList = new ArrayList(ph5.d0.q(collection_feed_list, 10));
        for (p20 p20Var : collection_feed_list) {
            kotlin.jvm.internal.o.d(p20Var);
            arrayList.add(new kf2.a(p20Var, false, this.f114348d.f114236e));
        }
        o0Var.setIncrementList(ph5.n0.T0(arrayList));
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList = o0Var.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        m2.j(tag, sb6.toString(), null);
        o0Var.setPullType(((zo.n) iVar).f446430o);
        o0Var.setLastBuffer(o0Var.getLastBuffer());
        o0Var.setHasMore(z16);
        return o0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114348d;
        if (!(finderPreviewFeedListLoader.getLastBuffer() != null)) {
            super.fetchInit(callback);
            return;
        }
        com.tencent.mm.protobuf.g lastBuffer = finderPreviewFeedListLoader.getLastBuffer();
        IResponse iResponse = new IResponse(0, 0, "");
        iResponse.setLastBuffer(lastBuffer);
        iResponse.setIncrementList(null);
        iResponse.setPullType(1000);
        callback.onFetchDone(iResponse);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114348d;
        return new zo.n(finderPreviewFeedListLoader.getContextObj(), finderPreviewFeedListLoader.f114236e, finderPreviewFeedListLoader.f114235d, finderPreviewFeedListLoader.f114238g, finderPreviewFeedListLoader.getLastBuffer(), 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114348d;
        return new zo.n(finderPreviewFeedListLoader.getContextObj(), finderPreviewFeedListLoader.f114236e, finderPreviewFeedListLoader.f114235d, finderPreviewFeedListLoader.f114238g, finderPreviewFeedListLoader.getLastBuffer(), 0);
    }
}
