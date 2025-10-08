package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class ja extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f104446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveHistoryUI f104447e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(m82.h hVar, Continuation continuation, FinderLiveHistoryUI finderLiveHistoryUI) {
        super(2, continuation);
        this.f104446d = hVar;
        this.f104447e = finderLiveHistoryUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ja(this.f104446d, continuation, this.f104447e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ja jaVar = (ja) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jaVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveHistoryUI", "#refreshData fail cgiException=" + ((m82.a) ((m82.b) this.f104446d).f303333b).f303331a, null);
        FinderRefreshLayout finderRefreshLayout = this.f104447e.f103586w;
        if (finderRefreshLayout != null) {
            finderRefreshLayout.k(true);
        }
        return oh5.f0.f319900a;
    }
}
