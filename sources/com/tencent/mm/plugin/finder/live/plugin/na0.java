package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class na0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ za0 f107540e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na0(za0 za0Var, Continuation continuation) {
        super(2, continuation);
        this.f107540e = za0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new na0(this.f107540e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((na0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107539d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            za0 za0Var = this.f107540e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.v0) za0Var.P0(zd2.v0.class)).f444189n5;
            ma0 ma0Var = new ma0(za0Var);
            this.f107539d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(ma0Var, this) == aVar) {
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
