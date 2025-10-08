package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110955d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z2 f110956e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(z2 z2Var, Continuation continuation) {
        super(2, continuation);
        this.f110956e = z2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(this.f110956e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110955d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f110955d = 1;
            if (this.f110956e.C3(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
