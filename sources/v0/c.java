package v0;

import j1.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f377396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f377397e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Object obj, Continuation continuation) {
        super(1, continuation);
        this.f377396d = dVar;
        this.f377397e = obj;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new c(this.f377396d, this.f377397e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c cVar = (c) create((Continuation) obj);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        d dVar = this.f377396d;
        q qVar = dVar.f377403c;
        qVar.f377583f.d();
        qVar.f377584g = Long.MIN_VALUE;
        ((p4) dVar.f377404d).setValue(Boolean.FALSE);
        Object objA = d.a(dVar, this.f377397e);
        ((p4) dVar.f377403c.f377582e).setValue(objA);
        ((p4) dVar.f377405e).setValue(objA);
        return oh5.f0.f319900a;
    }
}
