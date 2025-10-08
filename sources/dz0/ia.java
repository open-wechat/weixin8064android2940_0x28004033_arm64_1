package dz0;

import com.tencent.pigeon.mm_foundation.FlutterHostAssetHost;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class ia implements FlutterPlugin, FlutterHostAssetHost {
    @Override // com.tencent.pigeon.mm_foundation.FlutterHostAssetHost
    public byte[] load(String key) {
        qq2.f fVar;
        kotlin.jvm.internal.o.g(key, "key");
        HashMap map = qq2.g.f339051a;
        HashMap map2 = qq2.g.f339051a;
        synchronized (map2) {
            fVar = (qq2.f) map2.get(key);
            if (fVar == null) {
                fVar = qq2.g.f339052b;
            }
        }
        if (fVar == null) {
            return null;
        }
        String strSubstring = key.substring(10);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return com.tencent.mm.vfs.w6.O("assets:///".concat(strSubstring), 0, -1);
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterHostAssetHost
    public String loadString(String key, boolean z16) {
        qq2.f fVar;
        kotlin.jvm.internal.o.g(key, "key");
        HashMap map = qq2.g.f339051a;
        HashMap map2 = qq2.g.f339051a;
        synchronized (map2) {
            fVar = (qq2.f) map2.get(key);
            if (fVar == null) {
                fVar = qq2.g.f339052b;
            }
        }
        if (fVar == null) {
            return null;
        }
        String strSubstring = key.substring(10);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return com.tencent.mm.vfs.w6.N("assets:///".concat(strSubstring));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FlutterHostAssetHost.Companion companion = FlutterHostAssetHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterHostAssetHost.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FlutterHostAssetHost.Companion companion = FlutterHostAssetHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterHostAssetHost.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }
}
