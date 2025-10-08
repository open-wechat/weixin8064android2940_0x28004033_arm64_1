package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.kv0;

/* loaded from: classes9.dex */
public final class q5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f127479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f127480e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(s5 s5Var, Throwable th6, Continuation continuation) {
        super(2, continuation);
        this.f127479d = s5Var;
        this.f127480e = th6;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q5(this.f127479d, this.f127480e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        q5 q5Var = (q5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.protobuf.f fVar = ((ch0.j) this.f127480e).f23800h;
        this.f127479d.J3(fVar instanceof kv0 ? (kv0) fVar : null);
        return oh5.f0.f319900a;
    }
}
