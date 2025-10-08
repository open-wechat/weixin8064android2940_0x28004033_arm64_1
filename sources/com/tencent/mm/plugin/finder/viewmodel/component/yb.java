package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yb extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f128385d;

    /* renamed from: e */
    public final /* synthetic */ ac f128386e;

    /* renamed from: f */
    public final /* synthetic */ String f128387f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(ac acVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f128386e = acVar;
        this.f128387f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yb(this.f128386e, this.f128387f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((yb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128385d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zk5.y0 y0Var = this.f128386e.f125739a;
            oh5.l lVar = new oh5.l(Boolean.FALSE, this.f128387f);
            this.f128385d = 1;
            if (((zk5.o) y0Var).p(lVar, this) == aVar) {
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
