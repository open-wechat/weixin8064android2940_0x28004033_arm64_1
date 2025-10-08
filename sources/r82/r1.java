package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f343300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ae2.i f343301e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(m82.h hVar, Continuation continuation, ae2.i iVar) {
        super(2, continuation);
        this.f343300d = hVar;
        this.f343301e = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f343300d, continuation, this.f343301e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r1 r1Var = (r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "reportSingScore success songUniqueId: ".concat(this.f343301e.b()), null);
        return oh5.f0.f319900a;
    }
}
