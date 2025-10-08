package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class db extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f126088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(FinderEmojiListUIC finderEmojiListUIC, Continuation continuation) {
        super(2, continuation);
        this.f126088d = finderEmojiListUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new db(this.f126088d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        db dbVar = (db) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dbVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderEmojiListUIC finderEmojiListUIC = this.f126088d;
        finderEmojiListUIC.D3().c(null, finderEmojiListUIC.B);
        BaseFeedLoader.requestInit$default(finderEmojiListUIC.D3(), false, 1, null);
        finderEmojiListUIC.D3().requestRefresh();
        return oh5.f0.f319900a;
    }
}
