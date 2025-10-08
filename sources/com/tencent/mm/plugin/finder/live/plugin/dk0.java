package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dk0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f106392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mk0 f106393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk0(mk0 mk0Var, Continuation continuation) {
        super(2, continuation);
        this.f106393e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new dk0(this.f106393e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((dk0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106392d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f106392d = 1;
            if (mk0.s1(this.f106393e, this) == aVar) {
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
