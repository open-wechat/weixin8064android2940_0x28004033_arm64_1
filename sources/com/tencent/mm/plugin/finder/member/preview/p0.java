package com.tencent.mm.plugin.finder.member.preview;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.ss0;
import wq4.sz0;

/* loaded from: classes2.dex */
public final class p0 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPreviewFeedListLoader f114346d;

    public p0(FinderPreviewFeedListLoader finderPreviewFeedListLoader) {
        this.f114346d = finderPreviewFeedListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof zo.f0) || !(fVar instanceof sz0)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0 && ((sz0) fVar).getInteger(3) == 0) ? false : true;
        o0 o0Var = new o0(i16, i17, str);
        sz0 sz0Var = (sz0) fVar;
        LinkedList<ss0> list = sz0Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getCollection_info(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (ss0 ss0Var : list) {
            kotlin.jvm.internal.o.d(ss0Var);
            arrayList.add(new com.tencent.mm.plugin.finder.playlist.e(ss0Var));
        }
        o0Var.setIncrementList(ph5.n0.T0(arrayList));
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList = o0Var.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        m2.j(tag, sb6.toString(), null);
        o0Var.setPullType(((zo.f0) iVar).f446421o);
        o0Var.setLastBuffer(sz0Var.getByteString(4));
        o0Var.setHasMore(z16);
        return o0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114346d;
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
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114346d;
        return new zo.f0(finderPreviewFeedListLoader.f114236e, finderPreviewFeedListLoader.getLastBuffer(), finderPreviewFeedListLoader.getContextObj(), 0, 1, 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114346d;
        return new zo.f0(finderPreviewFeedListLoader.f114236e, finderPreviewFeedListLoader.getLastBuffer(), finderPreviewFeedListLoader.getContextObj(), 0, 1, 0);
    }
}
