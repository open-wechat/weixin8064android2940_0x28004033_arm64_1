package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.bp1;

/* loaded from: classes3.dex */
public final class z1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f113743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f2 f113744f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(m82.h hVar, Continuation continuation, f2 f2Var) {
        super(2, continuation);
        this.f113743e = hVar;
        this.f113744f = f2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z1(this.f113743e, continuation, this.f113744f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113742d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bp1 bp1Var = (bp1) ((m82.i) this.f113743e).f303345b;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            x1 x1Var = new x1(bp1Var, this.f113744f, null);
            this.f113742d = 1;
            if (kotlinx.coroutines.l.g(f3Var, x1Var, this) == aVar) {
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
