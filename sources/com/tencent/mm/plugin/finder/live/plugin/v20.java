package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v20 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f108616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d30 f108617e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(m82.h hVar, Continuation continuation, d30 d30Var) {
        super(2, continuation);
        this.f108616d = hVar;
        this.f108617e = d30Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v20(this.f108616d, continuation, this.f108617e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v20 v20Var = (v20) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v20Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f108616d).f303333b;
        String str = this.f108617e.f106318h;
        StringBuilder sb6 = new StringBuilder("FinderSubscribeProgrammeRequest failed,errCode:");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23798f) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
