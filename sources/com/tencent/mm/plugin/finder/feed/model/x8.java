package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class x8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f102595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f102597f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(FinderTimelineFeedLoader finderTimelineFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var) {
        super(0);
        this.f102595d = finderTimelineFeedLoader;
        this.f102596e = b1Var;
        this.f102597f = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102595d;
        finderTimelineFeedLoader.f101786p = true;
        com.tencent.mm.plugin.finder.feed.model.internal.a0 merger = finderTimelineFeedLoader.getMerger();
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102596e;
        com.tencent.mm.plugin.finder.feed.model.internal.x0 x0VarMergeDataAndNotify = merger.mergeDataAndNotify(b1Var.f102095a, b1Var.f102096b, b1Var.f102097c, b1Var.f102098d);
        s65.q3 q3Var = this.f102597f;
        q3Var.f352591d = x0VarMergeDataAndNotify;
        q3Var.f352595h = x0VarMergeDataAndNotify.f102199b;
        q3Var.f352599l = b1Var.f102095a;
        finderTimelineFeedLoader.getDispatcher().g(q3Var);
        return oh5.f0.f319900a;
    }
}
