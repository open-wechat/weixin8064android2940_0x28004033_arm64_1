package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f334465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e4 f334466e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(m82.h hVar, Continuation continuation, e4 e4Var) {
        super(2, continuation);
        this.f334465d = hVar;
        this.f334466e = e4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f334465d, continuation, this.f334466e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i1 i1Var = (i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ch0.j jVar;
        ch0.j jVar2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f334465d).f303333b;
        Integer num = (aVar2 == null || (jVar2 = aVar2.f303331a) == null) ? null : new Integer(jVar2.f23797e);
        Integer num2 = (aVar2 == null || (jVar = aVar2.f303331a) == null) ? null : new Integer(jVar.f23798f);
        com.tencent.mm.sdk.platformtools.m2.j(this.f334466e.f334293d, "onSceneEnd errType:" + num + " errCode:" + num2, null);
        return oh5.f0.f319900a;
    }
}
