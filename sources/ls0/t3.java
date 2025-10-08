package ls0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.camstudio.MJCamResourceManager;
import com.tencent.maas.camstudio.MJCamSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t3 extends vh5.l implements di5.p {
    public t3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t3(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new t3((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "new cam session on thread: " + Thread.currentThread().getName(), null);
        g5 g5Var = g5.f299614a;
        MJCamSession mJCamSessionG = g5Var.q().g(new Handler(Looper.getMainLooper()), g5.a(g5Var));
        MJCamResourceManager mJCamResourceManagerF = g5Var.q().f(new Handler(Looper.getMainLooper()));
        if (mJCamSessionG == null || mJCamResourceManagerF == null) {
            return null;
        }
        return new q9(mJCamSessionG, mJCamResourceManagerF);
    }
}
