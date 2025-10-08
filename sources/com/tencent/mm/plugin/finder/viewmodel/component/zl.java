package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cm f128504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f128505e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl(cm cmVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f128504d = cmVar;
        this.f128505e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zl(this.f128504d, this.f128505e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zl zlVar = (zl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zlVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        cm.C3(this.f128504d, this.f128505e);
        return oh5.f0.f319900a;
    }
}
