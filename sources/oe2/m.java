package oe2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;

/* loaded from: classes2.dex */
public final class m extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedLoader f319003a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FinderAtFeedLoader finderAtFeedLoader) {
        super(finderAtFeedLoader, false, 1, null);
        this.f319003a = finderAtFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        if (k.f318977a[this.f319003a.f113901d.ordinal()] != 1) {
            super.mergeRefresh(response, lVar);
        } else {
            ah0.v.V(new l(this, new com.tencent.mm.plugin.finder.feed.model.internal.b1(7, response.getIncrementList(), false, null, 12, null), new s65.q3(0), lVar, response, this.f319003a));
        }
    }
}
