package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class qc0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uc0 f107976e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc0(uc0 uc0Var, Continuation continuation) {
        super(2, continuation);
        this.f107976e = uc0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qc0(this.f107976e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107975d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.a1 a1Var = (s00.a1) bv4.n0.c(s00.a1.class);
            String str = this.f107976e.X().f355576a;
            this.f107975d = 1;
            obj = ((com.tencent.mm.feature.finder.live.z5) a1Var).sa(str, 1, this);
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
