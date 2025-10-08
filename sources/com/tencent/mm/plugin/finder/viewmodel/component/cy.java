package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cy extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f126040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f126040d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cy(this.f126040d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        cy cyVar = (cy) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cyVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f126040d).f303333b;
        StringBuilder sb6 = new StringBuilder("requestFeedUrl: fail, errType=");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23797e) : null);
        sb6.append(", errCode=");
        ch0.j jVar2 = aVar2.f303331a;
        sb6.append(jVar2 != null ? new Integer(jVar2.f23798f) : null);
        com.tencent.mm.sdk.platformtools.m2.e("FinderProjectionScreenUIC", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
