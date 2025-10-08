package hu0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f265086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dm.l f265087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h2 f265088f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, dm.l lVar, kotlinx.coroutines.flow.h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f265086d = vVar;
        this.f265087e = lVar;
        this.f265088f = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f265086d, this.f265087e, this.f265088f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f265086d;
        v.I3(vVar, vVar.O3(), this.f265087e, this.f265088f);
        return oh5.f0.f319900a;
    }
}
