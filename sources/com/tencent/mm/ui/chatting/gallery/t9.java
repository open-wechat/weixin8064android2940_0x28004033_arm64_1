package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f189367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189368e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(kotlin.jvm.internal.h0 h0Var, com.tencent.mm.storage.i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f189367d = h0Var;
        this.f189368e = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t9(this.f189367d, this.f189368e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t9 t9Var = (t9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        bv4.m mVarC = bv4.n0.c(dp4.m.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        this.f189367d.f292782d = dp4.m.gd((dp4.m) mVarC, this.f189368e, false, 2, null);
        return oh5.f0.f319900a;
    }
}
