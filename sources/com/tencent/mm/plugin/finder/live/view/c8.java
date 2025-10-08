package com.tencent.mm.plugin.finder.live.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f109829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMiniView f109830e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(FinderLiveMiniView finderLiveMiniView, Continuation continuation) {
        super(2, continuation);
        this.f109830e = finderLiveMiniView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c8(this.f109830e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((c8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109829d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderLiveMiniView finderLiveMiniView = this.f109830e;
            kotlinx.coroutines.flow.i2 i2Var = finderLiveMiniView.f109677u;
            b8 b8Var = new b8(finderLiveMiniView);
            this.f109829d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(b8Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
