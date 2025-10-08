package com.tencent.mm.plugin.fav.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f95531d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f95531d = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j8(this.f95531d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j8 j8Var = (j8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f95531d.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
