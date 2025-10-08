package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class sl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f431719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xl f431720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl(m82.h hVar, Continuation continuation, xl xlVar) {
        super(2, continuation);
        this.f431719d = hVar;
        this.f431720e = xlVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sl(this.f431719d, continuation, this.f431720e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        sl slVar = (sl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        slVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f431719d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f431720e.f432177m, "getLiveNotice: cgi fail, exception=" + aVar2, null);
        return oh5.f0.f319900a;
    }
}
