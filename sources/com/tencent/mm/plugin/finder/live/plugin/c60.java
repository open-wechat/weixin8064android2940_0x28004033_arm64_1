package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c60 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f106191d;

    /* renamed from: e */
    public final /* synthetic */ i60 f106192e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c60(i60 i60Var, Continuation continuation) {
        super(2, continuation);
        this.f106192e = i60Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c60(this.f106192e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c60) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106191d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f106191d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ah0.v.V(new b60(this.f106192e));
        return oh5.f0.f319900a;
    }
}
