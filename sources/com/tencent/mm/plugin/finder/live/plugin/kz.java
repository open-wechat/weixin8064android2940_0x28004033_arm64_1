package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class kz extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107243d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oz f107244e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz(oz ozVar, Continuation continuation) {
        super(2, continuation);
        this.f107244e = ozVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kz(this.f107244e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((kz) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107243d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            oz ozVar = this.f107244e;
            zd2.b2 b2Var = (zd2.b2) ozVar.P0(zd2.b2.class);
            jz jzVar = new jz(ozVar);
            this.f107243d = 1;
            zd2.o1 o1Var = zd2.b2.G;
            if (b2Var.O3(jzVar, false, this) == aVar) {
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
