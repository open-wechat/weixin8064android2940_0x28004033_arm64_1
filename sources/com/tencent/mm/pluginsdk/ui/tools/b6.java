package com.tencent.mm.pluginsdk.ui.tools;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f181084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f181085e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f181085e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f181085e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f181084d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a6 a6Var = a6.f181067d;
            this.f181084d = 1;
            if (this.f181085e.a(a6Var, this) == aVar) {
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
