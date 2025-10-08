package com.tencent.mm.plugin.finder.assist;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f96534d;

    /* renamed from: e */
    public final /* synthetic */ StringBuilder f96535e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f96536f;

    /* renamed from: g */
    public final /* synthetic */ pp2.p f96537g;

    /* renamed from: h */
    public final /* synthetic */ Integer f96538h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(StringBuilder sb6, kotlin.jvm.internal.f0 f0Var, pp2.p pVar, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f96535e = sb6;
        this.f96536f = f0Var;
        this.f96537g = pVar;
        this.f96538h = num;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b4(this.f96535e, this.f96536f, this.f96537g, this.f96538h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f96534d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            a4 a4Var = new a4(this.f96535e, this.f96536f, this.f96537g, this.f96538h, null);
            this.f96534d = 1;
            if (kotlinx.coroutines.l.g(f3Var, a4Var, this) == aVar) {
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
