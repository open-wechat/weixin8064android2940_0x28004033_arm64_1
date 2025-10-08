package f12;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f225605d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(m82.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f225605d = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f225605d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v0 v0Var = (v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("requestWxGiftInfoAndJump", "getJumpInfo fail", null);
        return oh5.f0.f319900a;
    }
}
