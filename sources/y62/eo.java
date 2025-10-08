package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class eo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f430546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ to f430547e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo(m82.h hVar, Continuation continuation, to toVar) {
        super(2, continuation);
        this.f430546d = hVar;
        this.f430547e = toVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new eo(this.f430546d, continuation, this.f430547e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        eo eoVar = (eo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        eoVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f430547e.f431830m, "getGiftInfo fail", null);
        return oh5.f0.f319900a;
    }
}
