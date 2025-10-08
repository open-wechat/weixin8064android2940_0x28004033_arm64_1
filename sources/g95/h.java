package g95;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h95.e f236913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f236914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(h95.e eVar, n nVar, Continuation continuation) {
        super(2, continuation);
        this.f236913d = eVar;
        this.f236914e = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f236913d, this.f236914e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m95.d dVar = this.f236914e.f236922e.f260209n;
        this.f236913d.B(dVar != null ? dVar.f303667c : null);
        return f0.f319900a;
    }
}
