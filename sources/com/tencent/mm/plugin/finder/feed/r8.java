package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class r8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s8 f103054d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(s8 s8Var) {
        super(0);
        this.f103054d = s8Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        s8 s8Var = this.f103054d;
        if (s8Var.H && s8Var.B && (r0Var = s8Var.f101373g) != null && (refreshLoadMoreLayoutL = r0Var.l()) != null) {
            refreshLoadMoreLayoutL.P(0);
        }
        fk2.g0.f230330a.e(s8Var.f101370d.hashCode());
        if (s8Var.B) {
            BaseFeedLoader baseFeedLoader = s8Var.f101244s;
            FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = baseFeedLoader instanceof FinderFeedShareRelativeListLoader ? (FinderFeedShareRelativeListLoader) baseFeedLoader : null;
            if (finderFeedShareRelativeListLoader != null) {
                finderFeedShareRelativeListLoader.f101566d = s8Var.f103126x;
                finderFeedShareRelativeListLoader.f101582w = s8Var.M;
                finderFeedShareRelativeListLoader.f101583x = s8Var.N;
            }
            if (baseFeedLoader != null) {
                baseFeedLoader.requestRefresh();
            }
        } else {
            fk2.p1.o(fk2.p1.f230543a, s8Var.f101376m, false, null, false, 0L, false, 60, null);
            r0 r0Var2 = s8Var.f101373g;
            RefreshLoadMoreLayout refreshLoadMoreLayoutL2 = r0Var2 != null ? r0Var2.l() : null;
            if (refreshLoadMoreLayoutL2 != null) {
                refreshLoadMoreLayoutL2.setEnableLoadMore(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
