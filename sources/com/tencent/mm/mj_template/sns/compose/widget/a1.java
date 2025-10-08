package com.tencent.mm.mj_template.sns.compose.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f65731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f65732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f65733f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, d5 d5Var, Continuation continuation) {
        super(2, continuation);
        this.f65732e = c1Var;
        this.f65733f = d5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f65732e, this.f65733f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f65731d;
        d5 d5Var = this.f65733f;
        c1 c1Var = this.f65732e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.p pVar = c1Var.f65774g;
            this.f65731d = 1;
            obj = pVar.invoke(d5Var, this);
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
            c1Var.f65782o = d5Var;
            ((j1.p4) c1Var.f65780m).setValue(Boolean.TRUE);
        } else {
            l5 l5Var = c1Var.f65782o;
            r rVar = l5Var != null ? l5Var.f65956b : null;
            if (rVar != null) {
                rVar.b(true);
            }
            d5Var.f65956b.b(false);
            ((j1.p4) c1Var.f65780m).setValue(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
