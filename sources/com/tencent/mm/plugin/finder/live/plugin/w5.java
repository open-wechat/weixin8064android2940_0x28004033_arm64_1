package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f108799d;

    /* renamed from: e */
    public final /* synthetic */ int f108800e;

    /* renamed from: f */
    public final /* synthetic */ b6 f108801f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(int i16, b6 b6Var, Continuation continuation) {
        super(2, continuation);
        this.f108800e = i16;
        this.f108801f = b6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w5(this.f108800e, this.f108801f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108799d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f108800e * 1000;
            this.f108799d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f108801f.a();
        return oh5.f0.f319900a;
    }
}
