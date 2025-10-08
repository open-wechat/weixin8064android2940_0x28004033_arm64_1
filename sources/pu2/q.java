package pu2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f330761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f330762e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f330761d = xVar;
        this.f330762e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f330761d, this.f330762e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((hu2.h) this.f330761d.f330784h.getValue()).Ya(this.f330762e);
        return f0.f319900a;
    }
}
