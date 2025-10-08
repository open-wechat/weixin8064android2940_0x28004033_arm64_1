package rg2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f345750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t2 f345751e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(m82.h hVar, Continuation continuation, t2 t2Var) {
        super(2, continuation);
        this.f345750d = hVar;
        this.f345751e = t2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f345750d, continuation, this.f345751e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m2 m2Var = (m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f345750d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.e(this.f345751e.f345818d, "requestCgi error " + aVar2, null);
        return oh5.f0.f319900a;
    }
}
