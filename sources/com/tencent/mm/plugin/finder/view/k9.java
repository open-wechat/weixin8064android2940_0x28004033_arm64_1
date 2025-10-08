package com.tencent.mm.plugin.finder.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f124483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLiveNoticeView f124484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(FinderFeedLiveNoticeView finderFeedLiveNoticeView, Continuation continuation) {
        super(2, continuation);
        this.f124484e = finderFeedLiveNoticeView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k9(this.f124484e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f124483d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f124483d = 1;
            if (kotlinx.coroutines.j1.b(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f124484e.setVisibility(8);
        return oh5.f0.f319900a;
    }
}
