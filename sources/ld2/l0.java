package ld2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f297698d;

    /* renamed from: e */
    public final /* synthetic */ v0 f297699e;

    /* renamed from: f */
    public final /* synthetic */ int f297700f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m82.h hVar, Continuation continuation, v0 v0Var, int i16) {
        super(2, continuation);
        this.f297698d = hVar;
        this.f297699e = v0Var;
        this.f297700f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f297698d, continuation, this.f297699e, this.f297700f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l0 l0Var = (l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f297698d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.e(this.f297699e.f297817m, "checkFanClub with opCode " + this.f297700f + " failed, " + aVar2, null);
        return oh5.f0.f319900a;
    }
}
