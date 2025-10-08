package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.o02;

/* loaded from: classes3.dex */
public final class yk0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f109153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cl0 f109154e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o02 f109155f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk0(m82.h hVar, Continuation continuation, cl0 cl0Var, o02 o02Var) {
        super(2, continuation);
        this.f109153d = hVar;
        this.f109154e = cl0Var;
        this.f109155f = o02Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yk0(this.f109153d, continuation, this.f109154e, this.f109155f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yk0 yk0Var = (yk0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yk0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f109153d).f303333b;
        String str = this.f109154e.f106252b;
        StringBuilder sb6 = new StringBuilder("req:");
        sb6.append(this.f109155f.hashCode());
        sb6.append(" failed. errType:");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23797e) : null);
        sb6.append(", errCode:");
        ch0.j jVar2 = aVar2.f303331a;
        sb6.append(jVar2 != null ? new Integer(jVar2.f23798f) : null);
        sb6.append(",errMsg:");
        sb6.append(jVar2 != null ? jVar2.f23799g : null);
        sb6.append(",cancel?:");
        sb6.append(aVar2.f303332b);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
