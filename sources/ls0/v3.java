package ls0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.camstudio.MJCamoSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v3 extends vh5.l implements di5.p {
    public v3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v3(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new v3((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "new camo session on thread: " + Thread.currentThread().getName(), null);
        g5 g5Var = g5.f299614a;
        MJCamoSession mJCamoSessionH = g5Var.q().h(new Handler(Looper.getMainLooper()), g5.a(g5Var));
        if (mJCamoSessionH != null) {
            return new vb(mJCamoSessionH);
        }
        return null;
    }
}
