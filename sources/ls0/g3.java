package ls0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.material.MJMaterialManager;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g3 extends vh5.l implements di5.p {
    public g3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g3(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new g3((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "new material manager on thread: " + Thread.currentThread().getName(), null);
        MJMaterialManager mJMaterialManagerI = g5.f299614a.q().i(new Handler(Looper.getMainLooper()));
        kotlin.jvm.internal.o.f(mJMaterialManagerI, "newMaterialManager(...)");
        return new i5(mJMaterialManagerI);
    }
}
