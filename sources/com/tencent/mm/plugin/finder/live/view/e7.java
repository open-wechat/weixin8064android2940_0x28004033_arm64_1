package com.tencent.mm.plugin.finder.live.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f109910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGameWelfareTaskProgressView f109911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView, Continuation continuation) {
        super(2, continuation);
        this.f109911e = finderLiveGameWelfareTaskProgressView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e7(this.f109911e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109910d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f109910d = 1;
            if (kotlinx.coroutines.j1.b(5000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int i17 = FinderLiveGameWelfareTaskProgressView.f109558r;
        this.f109911e.a();
        return oh5.f0.f319900a;
    }
}
