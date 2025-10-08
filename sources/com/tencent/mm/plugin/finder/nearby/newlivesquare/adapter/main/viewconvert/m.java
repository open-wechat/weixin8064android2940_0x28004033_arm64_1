package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f114867d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f114868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f114869f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f114869f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m mVar = new m(this.f114869f, continuation);
        mVar.f114868e = obj;
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f114867d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f114868e;
            this.f114867d = 1;
            if (this.f114869f.invoke(x0Var, this) == aVar) {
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
