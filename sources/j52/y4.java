package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class y4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f277313d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f277313d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y4(this.f277313d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y4 y4Var = (y4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRemindRestric", "getLiveExtraInfo fail: " + ((m82.a) ((m82.b) this.f277313d).f303333b), null);
        return oh5.f0.f319900a;
    }
}
