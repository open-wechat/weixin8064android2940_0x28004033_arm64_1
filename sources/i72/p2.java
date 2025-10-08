package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f267889e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(m82.h hVar, Continuation continuation, di5.l lVar) {
        super(2, continuation);
        this.f267888d = hVar;
        this.f267889e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p2(this.f267888d, continuation, this.f267889e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p2 p2Var = (p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicVisitorBattlePkController", "modifyBattleInfo success ", null);
        di5.l lVar = this.f267889e;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
