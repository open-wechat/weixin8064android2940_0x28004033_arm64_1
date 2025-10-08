package bd0;

import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes12.dex */
public final class d implements FlutterEngine.EngineLifecycleListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlutterEngine f14238a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f14239b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f14240c;

    public d(FlutterEngine flutterEngine, q qVar, u uVar) {
        this.f14238a = flutterEngine;
        this.f14239b = qVar;
        this.f14240c = uVar;
    }

    @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
    public void onEngineWillDestroy() {
        StringBuilder sb6 = new StringBuilder("destroy engine ");
        FlutterEngine flutterEngine = this.f14238a;
        sb6.append(flutterEngine);
        Log.i("MicroMsg.CachedFlutterEngineGroup", sb6.toString());
        q qVar = this.f14239b;
        qVar.f14401h.remove(this.f14240c);
        qVar.h(flutterEngine);
    }

    @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
    public void onPreEngineRestart() {
    }
}
