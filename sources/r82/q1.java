package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f343295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ae2.i f343296e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(m82.h hVar, Continuation continuation, ae2.i iVar) {
        super(2, continuation);
        this.f343295d = hVar;
        this.f343296e = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f343295d, continuation, this.f343296e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q1 q1Var = (q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "reportSingScore fail songUniqueId: " + this.f343296e.b() + " error: " + ((m82.a) ((m82.b) this.f343295d).f303333b), null);
        return oh5.f0.f319900a;
    }
}
