package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class lc0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uc0 f107305e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc0(uc0 uc0Var, Continuation continuation) {
        super(2, continuation);
        this.f107305e = uc0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lc0(this.f107305e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((lc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107304d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f107304d = 1;
            obj = uc0.t1(this.f107305e, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
