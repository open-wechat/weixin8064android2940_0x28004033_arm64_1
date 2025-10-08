package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f66073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f66074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1.f1 f66075f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(l7 l7Var, a1.f1 f1Var, Continuation continuation) {
        super(2, continuation);
        this.f66074e = l7Var;
        this.f66075f = f1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p6(this.f66074e, this.f66075f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f66073d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l7 l7Var = this.f66074e;
            if (l7Var.f65981u) {
                l7Var.f65981u = false;
                a1.f1 f1Var = this.f66075f;
                int size = l7Var.b().size() - 1;
                this.f66073d = 1;
                if (a1.f1.g(f1Var, size, 0, this, 2, null) == aVar) {
                    return aVar;
                }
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
