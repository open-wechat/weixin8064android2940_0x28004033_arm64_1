package com.tencent.mm.plugin.finder.live.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class uc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yc f110319e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(yc ycVar, Continuation continuation) {
        super(2, continuation);
        this.f110319e = ycVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new uc(this.f110319e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((uc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110318d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            yc ycVar = this.f110319e;
            kotlinx.coroutines.flow.i2 i2Var = ycVar.f110426b.f431836s;
            tc tcVar = new tc(ycVar);
            this.f110318d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(tcVar, this) == aVar) {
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
