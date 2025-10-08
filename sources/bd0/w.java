package bd0;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.StringCodec;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class w implements FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public BasicMessageChannel f14443d;

    public final Object a(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        BasicMessageChannel basicMessageChannel = this.f14443d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (basicMessageChannel == null) {
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(f0Var));
        }
        BasicMessageChannel basicMessageChannel2 = this.f14443d;
        if (basicMessageChannel2 != null) {
            basicMessageChannel2.send("engine_exit", new v(nVar));
        }
        Object objA = nVar.a();
        return objA == uh5.a.f373049d ? objA : f0Var;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f14443d = new BasicMessageChannel(binding.getBinaryMessenger(), "mmflutter/host_event", StringCodec.INSTANCE);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f14443d = null;
    }
}
