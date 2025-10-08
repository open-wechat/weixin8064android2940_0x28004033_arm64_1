package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class nl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ul f107580e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl(ul ulVar, Continuation continuation) {
        super(2, continuation);
        this.f107580e = ulVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new nl(this.f107580e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((nl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107579d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ul ulVar = this.f107580e;
            kotlinx.coroutines.flow.i2 i2Var = ((h62.t) ulVar.P0(h62.t.class)).f259305m;
            ml mlVar = new ml(ulVar);
            this.f107579d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(mlVar, this) == aVar) {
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
