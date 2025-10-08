package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileFeedLoader$createDataMerger$1$mergeLoadMore$1 extends kotlin.jvm.internal.q implements di5.a {
    final /* synthetic */ boolean $isPullTopOp;
    final /* synthetic */ di5.l $next;
    final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 $op;
    final /* synthetic */ s65.q3 $reason;
    final /* synthetic */ IResponse<sf2.j5> $response;
    final /* synthetic */ FinderProfileFeedLoader.AnonymousClass1 this$0;
    final /* synthetic */ FinderProfileFeedLoader this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileFeedLoader$createDataMerger$1$mergeLoadMore$1(FinderProfileFeedLoader.AnonymousClass1 anonymousClass1, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, boolean z16, FinderProfileFeedLoader finderProfileFeedLoader, di5.l lVar, IResponse<sf2.j5> iResponse) {
        super(0);
        this.this$0 = anonymousClass1;
        this.$op = b1Var;
        this.$reason = q3Var;
        this.$isPullTopOp = z16;
        this.this$1 = finderProfileFeedLoader;
        this.$next = lVar;
        this.$response = iResponse;
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m110invoke();
        return oh5.f0.f319900a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m110invoke() {
        convertOpToReason(this.$op, this.$reason);
        if (this.$isPullTopOp) {
            this.this$1.getDispatcher().g(this.$reason);
        } else {
            com.tencent.mm.plugin.finder.feed.model.internal.j0.f(this.this$1.getDispatcher(), this.$reason, false, 2, null);
        }
        di5.l lVar = this.$next;
        if (lVar != null) {
            lVar.invoke(this.$response);
        }
    }
}
