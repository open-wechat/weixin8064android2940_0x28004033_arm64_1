package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f267773d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f267773d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "acceptMicReport fail, " + ((m82.a) ((m82.b) this.f267773d).f303333b), null);
        return oh5.f0.f319900a;
    }
}
