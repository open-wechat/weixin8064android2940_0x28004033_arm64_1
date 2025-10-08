package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109307e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, Continuation continuation) {
        super(2, continuation);
        this.f109306d = h0Var;
        this.f109307e = h0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zk(this.f109306d, this.f109307e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) this.f109306d.f292782d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlin.jvm.internal.h0 h0Var = this.f109307e;
        kc2.c cVar = (kc2.c) h0Var.f292782d;
        if (cVar != null) {
            cVar.c();
        }
        kc2.c cVar2 = (kc2.c) h0Var.f292782d;
        if (cVar2 == null) {
            return null;
        }
        cVar2.b();
        return oh5.f0.f319900a;
    }
}
