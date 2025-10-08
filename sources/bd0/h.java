package bd0;

import io.flutter.Log;
import io.flutter.embedding.engine.MMFlutterEngineGroup;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f14275e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f14275e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f14275e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14274d;
        q qVar = this.f14275e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = qVar.f14396c;
            if (q2Var != null) {
                this.f14274d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Log.i("MicroMsg.CachedFlutterEngineGroup", "init job done");
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        Log.i("MicroMsg.CachedFlutterEngineGroup", "external init end");
        qVar.f14397d = new MMFlutterEngineGroup(qVar.f14394a, qVar.f14395b);
        Log.i("MicroMsg.CachedFlutterEngineGroup", "group init end");
        this.f14274d = 2;
        qVar.getClass();
        Log.i("MicroMsg.CachedFlutterEngineGroup", "start create router");
        long jCurrentTimeMillis = System.currentTimeMillis();
        q1 q1Var = new q1("root", "home", "root", new HashMap());
        r.f14420a.b(q1Var);
        Log.i("MicroMsg.FlutterRouteCreator", "setupRouteInfo, cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        q1Var.f14419h = true;
        Log.i("MicroMsg.CachedFlutterEngineGroup", "create route finished");
        if (qVar.i(q1Var, (14 & 2) != 0, (14 & 4) != 0, (14 & 8) != 0, (14 & 16) != 0 ? null : null, this) == aVar) {
            return aVar;
        }
        Log.i("MicroMsg.CachedFlutterEngineGroup", "init job done");
        return oh5.f0.f319900a;
    }
}
