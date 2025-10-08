package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import wq4.al2;

/* loaded from: classes2.dex */
public final class nk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ il f117181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk(il ilVar) {
        super(0);
        this.f117181d = ilVar;
    }

    @Override // di5.a
    public Object invoke() {
        final int i16 = 0;
        final com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102163q;
        il ilVar = this.f117181d;
        final String username = ilVar.getUsername();
        kotlin.jvm.internal.o.d(username);
        final al2 contextObj = ilVar.getContextObj();
        final il ilVar2 = this.f117181d;
        return new FinderProfileFeedLoader(i16, m0Var, username, contextObj) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileUnlimitedFlowUIC$feedLoader$2$1
            @Override // com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
            public boolean isObservePostEvent() {
                return false;
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
            public int remove(long j16, boolean z16) {
                ph5.h0.A(getDataList(), new jk(j16));
                il ilVar3 = ilVar2;
                ph5.h0.A(ilVar3.B3(), new kk(j16));
                ah0.v.V(new dl(ilVar3));
                return -1;
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
            public int removeByLocalId(long j16, boolean z16) {
                ph5.h0.A(getDataList(), new lk(j16));
                il ilVar3 = ilVar2;
                ph5.h0.A(ilVar3.B3(), new mk(j16));
                ah0.v.V(new dl(ilVar3));
                return -1;
            }
        };
    }
}
