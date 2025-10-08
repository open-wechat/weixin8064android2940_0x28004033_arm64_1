package wm4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f393791d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(int i16, Continuation continuation) {
        super(2, continuation);
        this.f393791d = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f393791d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i2 i2Var = (i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WaveVideoModelResMgr", "mainScope launch is MainProcess. CheckResUpdate doCheck.", null);
            ((rd5.t0) rd5.t0.f344539d).j(new h2(this.f393791d), 5000L);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WaveVideoModelResMgr", "mainScope launch is not MainProcess!", null);
        }
        return oh5.f0.f319900a;
    }
}
