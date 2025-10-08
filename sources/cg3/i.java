package cg3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f23675d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f23676e;

    public i(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        i iVar = new i((Continuation) obj3);
        iVar.f23675d = (zt0.a) obj;
        iVar.f23676e = (zt0.a) obj2;
        return iVar.invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return new oh5.l((zt0.a) this.f23675d, (zt0.a) this.f23676e);
    }
}
