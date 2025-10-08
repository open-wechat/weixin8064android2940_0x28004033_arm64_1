package wq2;

import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes12.dex */
public class a implements FlutterEngine.EngineLifecycleListener {

    /* renamed from: a */
    public final /* synthetic */ c f394293a;

    public a(c cVar) {
        this.f394293a = cVar;
    }

    @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
    public void onEngineWillDestroy() {
        c cVar = this.f394293a;
        cVar.getClass();
        cVar.f394294d.getRenderer().removeIsDisplayingFlutterUiListener(cVar.f394296f);
    }

    @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
    public void onPreEngineRestart() {
    }
}
