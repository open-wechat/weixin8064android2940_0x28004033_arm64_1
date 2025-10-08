package com.tencent.mm.plugin.luckymoney.model;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class t2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f136906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f136907e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f136908f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.wallet_core.model.y1 f136909g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(String str, String str2, com.tencent.mm.wallet_core.model.y1 y1Var, Continuation continuation) {
        super(2, continuation);
        this.f136907e = str;
        this.f136908f = str2;
        this.f136909g = y1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t2(this.f136907e, this.f136908f, this.f136909g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f136906d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.wallet_core.model.z1 z1Var = com.tencent.mm.wallet_core.model.z1.f200684a;
            this.f136906d = 1;
            obj = z1Var.c(this.f136907e, this.f136908f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.wallet_core.model.s1 s1Var = (com.tencent.mm.wallet_core.model.s1) obj;
        com.tencent.mm.wallet_core.model.y1 y1Var = this.f136909g;
        if (y1Var != null) {
            y1Var.a(s1Var);
        }
        return oh5.f0.f319900a;
    }
}
