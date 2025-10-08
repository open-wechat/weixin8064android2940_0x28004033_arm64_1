package ld2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.af1;

/* loaded from: classes9.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f297704d;

    /* renamed from: e */
    public final /* synthetic */ v0 f297705e;

    /* renamed from: f */
    public final /* synthetic */ int f297706f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f297707g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(m82.h hVar, Continuation continuation, v0 v0Var, int i16, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f297704d = hVar;
        this.f297705e = v0Var;
        this.f297706f = i16;
        this.f297707g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f297704d, continuation, this.f297705e, this.f297706f, this.f297707g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        af1 af1Var = (af1) ((m82.i) this.f297704d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f297705e.f297817m, "checkFanClub with opCode " + this.f297706f + " success", null);
        this.f297707g.f292782d = af1Var;
        return oh5.f0.f319900a;
    }
}
