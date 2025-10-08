package oc4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rr4.e f317895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sr4.a f317896e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(rr4.e eVar, sr4.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f317895d = eVar;
        this.f317896e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f317895d, this.f317896e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p pVar = (p) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        pVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f317895d.a(this.f317896e);
        return f0.f319900a;
    }
}
