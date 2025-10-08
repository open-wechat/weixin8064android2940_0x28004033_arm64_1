package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f267784e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(m82.h hVar, Continuation continuation, di5.l lVar) {
        super(2, continuation);
        this.f267783d = hVar;
        this.f267784e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i3(this.f267783d, continuation, this.f267784e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i3 i3Var = (i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePayMicControl", "requestPurchaseInfo fail: " + ((m82.a) ((m82.b) this.f267783d).f303333b), null);
        di5.l lVar = this.f267784e;
        if (lVar != null) {
            lVar.invoke(null);
        }
        return oh5.f0.f319900a;
    }
}
