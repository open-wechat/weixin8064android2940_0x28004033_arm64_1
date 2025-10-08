package com.tencent.mm.storage;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f183779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(String str, Continuation continuation) {
        super(2, continuation);
        this.f183779d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s7(this.f183779d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s7 s7Var = (s7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ug0.i iVar = ug0.k.f372754h;
        l2 l2Var = (l2) ((q7) iVar.a(q7.class)).C3(l2.class);
        String str = this.f183779d;
        l2Var.L3(str);
        ((y3) ((q7) iVar.a(q7.class)).C3(y3.class)).L3(str);
        ((n8) ((q7) iVar.a(q7.class)).C3(n8.class)).L3(str);
        return oh5.f0.f319900a;
    }
}
