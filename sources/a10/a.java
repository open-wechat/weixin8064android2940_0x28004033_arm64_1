package a10;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;

@cv4.b
/* loaded from: classes12.dex */
public final class a extends bv4.w implements b10.x {
    public void aa(String engineId) {
        kotlin.jvm.internal.o.g(engineId, "engineId");
        rq2.x xVar = rq2.x.f348616a;
        FlutterEngine flutterEngine = FlutterEngineCache.getInstance().get(engineId);
        FlutterEngineCache.getInstance().remove(engineId);
        m2.j("MicroMsg.CachedFlutterEngines", "clear: engineId=" + engineId + ", engine=" + flutterEngine, null);
        if (flutterEngine != null) {
            flutterEngine.destroy();
        }
    }
}
