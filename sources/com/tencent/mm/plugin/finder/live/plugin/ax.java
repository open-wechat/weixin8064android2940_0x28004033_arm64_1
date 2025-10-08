package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ax extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f106029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fx f106030e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax(fx fxVar, Continuation continuation) {
        super(2, continuation);
        this.f106030e = fxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ax(this.f106030e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ax) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106029d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f106029d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ah0.v.V(new zw(this.f106030e));
        return oh5.f0.f319900a;
    }
}
