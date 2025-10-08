package ls0;

import com.tencent.maas.instamovie.MJResourcePreloader;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e4 extends vh5.l implements di5.p {
    public e4(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e4(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e4 e4Var = new e4((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJResourcePreloader mJResourcePreloader = g5.f299631r;
        if (mJResourcePreloader != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "release: teardown resource preloader", null);
            mJResourcePreloader.c();
        }
        g5 g5Var = g5.f299614a;
        g5.f299631r = null;
        g5.f299614a.q().b();
        return oh5.f0.f319900a;
    }
}
