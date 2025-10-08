package po0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ c0 f329188d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f329189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c0 c0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f329188d = c0Var;
        this.f329189e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f329188d, this.f329189e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c0 c0Var = this.f329188d;
        b bVar = c0Var.f329122b;
        y64.h hVar = bVar != null ? bVar.f432463f : null;
        if (hVar != null) {
            hVar.f432432m = new y(c0Var, this.f329189e);
        }
        if (bVar != null) {
            bVar.L();
        }
        return oh5.f0.f319900a;
    }
}
