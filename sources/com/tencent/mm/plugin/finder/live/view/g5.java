package com.tencent.mm.plugin.finder.live.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f109965d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveCameraOptMakeupSubDetailsView f109966e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView, Continuation continuation) {
        super(2, continuation);
        this.f109966e = finderLiveCameraOptMakeupSubDetailsView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g5(this.f109966e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109965d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f109965d = 1;
            if (kotlinx.coroutines.j1.b(5000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f109966e.f109472x.setVisibility(4);
        return oh5.f0.f319900a;
    }
}
