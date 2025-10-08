package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class da extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f104179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveHistoryUI f104180e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(m82.h hVar, Continuation continuation, FinderLiveHistoryUI finderLiveHistoryUI) {
        super(2, continuation);
        this.f104179d = hVar;
        this.f104180e = finderLiveHistoryUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new da(this.f104179d, continuation, this.f104180e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        da daVar = (da) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        daVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveHistoryUI", "#loadMoreData fail cgiException=" + ((m82.a) ((m82.b) this.f104179d).f303333b).f303331a, null);
        FinderRefreshLayout finderRefreshLayout = this.f104180e.f103586w;
        if (finderRefreshLayout != null) {
            finderRefreshLayout.f(true);
        }
        return oh5.f0.f319900a;
    }
}
