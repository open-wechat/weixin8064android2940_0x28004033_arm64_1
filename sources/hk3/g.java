package hk3;

import di5.p;
import gk.g0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import nt0.p2;
import oh5.f0;
import qq4.n;
import qq4.q;
import vh5.l;

/* loaded from: classes13.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f262443d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f262443d = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f262443d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qq4.p pVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p2 p2Var = p2.f314411x;
        int i16 = g0.W;
        g0 g0Var = this.f262443d;
        g0Var.getClass();
        q qVar = g0Var.f247721a;
        if (qVar != null && (pVar = ((n) qVar).f339144p) != null) {
            ((e) pVar).a(p2Var, null);
        }
        return f0.f319900a;
    }
}
