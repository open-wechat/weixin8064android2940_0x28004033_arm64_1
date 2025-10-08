package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class od extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f107717d;

    /* renamed from: e */
    public final /* synthetic */ pd f107718e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(pd pdVar, Continuation continuation) {
        super(2, continuation);
        this.f107718e = pdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new od(this.f107718e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((od) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107717d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pd pdVar = this.f107718e;
            zd2.b2 b2Var = (zd2.b2) pdVar.P0(zd2.b2.class);
            nd ndVar = new nd(pdVar);
            this.f107717d = 1;
            zd2.o1 o1Var = zd2.b2.G;
            if (b2Var.O3(ndVar, false, this) == aVar) {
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
