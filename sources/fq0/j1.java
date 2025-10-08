package fq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f232747d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(s1 s1Var, Continuation continuation) {
        super(2, continuation);
        this.f232747d = s1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f232747d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j1 j1Var = (j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        zp0.v0.p4((zp0.v0) ((oh5.n) this.f232747d.G).getValue(), null, null, null, 7, null);
        return oh5.f0.f319900a;
    }
}
