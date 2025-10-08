package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f66225d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f66226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f66227f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f66228g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f66229h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(d5 d5Var, Context context, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f66227f = d5Var;
        this.f66228g = context;
        this.f66229h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y3 y3Var = new y3(this.f66227f, this.f66228g, this.f66229h, continuation);
        y3Var.f66226e = obj;
        return y3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y3) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f66225d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f66226e;
            x3 x3Var = new x3(this.f66227f, this.f66228g, this.f66229h);
            this.f66225d = 1;
            if (x0.d4.d(a0Var, null, null, null, x3Var, this, 7, null) == aVar) {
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
