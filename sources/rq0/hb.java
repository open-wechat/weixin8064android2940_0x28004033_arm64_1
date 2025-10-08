package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class hb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f348014d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(pb pbVar, Continuation continuation) {
        super(2, continuation);
        this.f348014d = pbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hb(this.f348014d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        hb hbVar = (hb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hbVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f348014d.f348262w = null;
        return oh5.f0.f319900a;
    }
}
