package bd0;

import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes12.dex */
public final class l implements FlutterEngine.EngineLifecycleListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f14328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f14329b;

    public l(q qVar, z0 z0Var) {
        this.f14328a = qVar;
        this.f14329b = z0Var;
    }

    @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
    public void onEngineWillDestroy() {
        q qVar = this.f14328a;
        qVar.f14400g.remove(this.f14329b);
        qVar.getClass();
    }

    @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
    public void onPreEngineRestart() {
    }
}
