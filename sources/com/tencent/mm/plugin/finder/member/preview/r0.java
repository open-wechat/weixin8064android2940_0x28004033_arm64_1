package com.tencent.mm.plugin.finder.member.preview;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.hn0;
import wq4.um0;

/* loaded from: classes2.dex */
public final class r0 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPreviewFeedListLoader f114351d;

    public r0(FinderPreviewFeedListLoader finderPreviewFeedListLoader) {
        this.f114351d = finderPreviewFeedListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof if2.a) || !(fVar instanceof hn0)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0 && ((hn0) fVar).f400912f == 0) ? false : true;
        o0 o0Var = new o0(i16, i17, str);
        hn0 hn0Var = (hn0) fVar;
        LinkedList<um0> object = hn0Var.f400910d;
        kotlin.jvm.internal.o.f(object, "object");
        ArrayList arrayList = new ArrayList(ph5.d0.q(object, 10));
        for (um0 um0Var : object) {
            kotlin.jvm.internal.o.d(um0Var);
            arrayList.add(new kf2.b(um0Var, false, ((if2.a) iVar).f269756o == 1, this.f114351d.f114236e));
        }
        o0Var.setIncrementList(ph5.n0.T0(arrayList));
        if2.a aVar = (if2.a) iVar;
        if (aVar.f269757p != 2) {
            List incrementList = o0Var.getIncrementList();
            if (!(incrementList instanceof List)) {
                incrementList = null;
            }
            if (incrementList != null) {
                dl2.t.f214868a.m(incrementList, 33040, "", true);
            }
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList2 = o0Var.getIncrementList();
        sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
        m2.j(tag, sb6.toString(), null);
        o0Var.setPullType(aVar.f269757p);
        o0Var.setLastBuffer(hn0Var.f400911e);
        o0Var.setHasMore(z16);
        return o0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114351d;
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
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114351d;
        return new if2.a(finderPreviewFeedListLoader.getContextObj(), finderPreviewFeedListLoader.f114236e, finderPreviewFeedListLoader.f114235d, finderPreviewFeedListLoader.f114237f, finderPreviewFeedListLoader.getLastBuffer(), 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = this.f114351d;
        return new if2.a(finderPreviewFeedListLoader.getContextObj(), finderPreviewFeedListLoader.f114236e, finderPreviewFeedListLoader.f114235d, finderPreviewFeedListLoader.f114237f, finderPreviewFeedListLoader.getLastBuffer(), 0);
    }
}
