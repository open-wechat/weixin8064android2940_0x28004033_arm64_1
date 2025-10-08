package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x6 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f105189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f105190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f105191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(b7 b7Var, long j16, Continuation continuation) {
        super(1, continuation);
        this.f105190e = b7Var;
        this.f105191f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new x6(this.f105190e, this.f105191f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((x6) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f105189d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            w6 w6Var = new w6(this.f105190e, this.f105191f, null);
            this.f105189d = 1;
            obj = kotlinx.coroutines.l.g(f3Var, w6Var, this);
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
