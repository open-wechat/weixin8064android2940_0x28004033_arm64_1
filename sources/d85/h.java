package d85;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e85.e f209091d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f209092e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(e85.e eVar, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f209091d = eVar;
        this.f209092e = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f209091d, this.f209092e, continuation);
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
        l85.d dVar = this.f209092e.f209096e.f219807n;
        this.f209091d.A(dVar != null ? dVar.f296750c : null);
        return f0.f319900a;
    }
}
