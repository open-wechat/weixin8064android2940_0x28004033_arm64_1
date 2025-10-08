package bd0;

import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f14441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f14442e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(kotlin.jvm.internal.h0 h0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f14441d = h0Var;
        this.f14442e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f14441d, this.f14442e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FlutterEngineCache flutterEngineCache = FlutterEngineCache.getInstance();
        String str = this.f14442e;
        FlutterEngine flutterEngine = flutterEngineCache.get(str);
        kotlin.jvm.internal.h0 h0Var = this.f14441d;
        h0Var.f292782d = flutterEngine;
        FlutterEngineCache.getInstance().remove(str);
        Log.i("MicroMsg.MMFlutterEngine", "clear: before other thread engineId=" + str + ", engine=" + h0Var.f292782d);
        FlutterEngine flutterEngine2 = (FlutterEngine) h0Var.f292782d;
        if (flutterEngine2 == null) {
            return null;
        }
        flutterEngine2.beforeDestroyInAnyThread();
        return oh5.f0.f319900a;
    }
}
