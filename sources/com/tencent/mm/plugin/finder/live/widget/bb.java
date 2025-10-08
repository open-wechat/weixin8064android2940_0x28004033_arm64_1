package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bb extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f111321d;

    /* renamed from: e */
    public final /* synthetic */ jb f111322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(m82.h hVar, Continuation continuation, jb jbVar) {
        super(2, continuation);
        this.f111321d = hVar;
        this.f111322e = jbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bb(this.f111321d, continuation, this.f111322e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bb bbVar = (bb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        bbVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f111321d).f303333b;
        ch0.j jVar = aVar2.f303331a;
        Integer num = jVar != null ? new Integer(jVar.f23797e) : null;
        ch0.j jVar2 = aVar2.f303331a;
        Integer num2 = jVar2 != null ? new Integer(jVar2.f23798f) : null;
        String str = jVar2 != null ? jVar2.f23799g : null;
        jb jbVar = this.f111322e;
        com.tencent.mm.sdk.platformtools.m2.j(jbVar.K, "[requestChangeRole] errType:" + num + ", errCode:" + num2, null);
        ah0.v.V(new gb(str, jbVar));
        return oh5.f0.f319900a;
    }
}
