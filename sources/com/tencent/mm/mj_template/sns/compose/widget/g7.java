package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f65865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f65866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l5 f65867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(l7 l7Var, l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f65866e = l7Var;
        this.f65867f = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g7(this.f65866e, this.f65867f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f65865d;
        l5 l5Var = this.f65867f;
        l7 l7Var = this.f65866e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.p pVar = l7Var.f65971k;
            this.f65865d = 1;
            obj = pVar.invoke(l5Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            l7Var.e(l5Var.f65955a);
        }
        return oh5.f0.f319900a;
    }
}
