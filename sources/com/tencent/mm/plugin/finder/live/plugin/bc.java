package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class bc extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f106075d;

    /* renamed from: e */
    public final /* synthetic */ dc f106076e;

    /* renamed from: f */
    public final /* synthetic */ boolean f106077f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(dc dcVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f106076e = dcVar;
        this.f106077f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bc(this.f106076e, this.f106077f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((bc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106075d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dc dcVar = this.f106076e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.e0) dcVar.P0(zd2.e0.class)).f443730f;
            ac acVar = new ac(this.f106077f, dcVar);
            this.f106075d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(acVar, this) == aVar) {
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
