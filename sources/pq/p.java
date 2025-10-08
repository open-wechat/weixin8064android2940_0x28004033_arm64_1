package pq;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;

/* loaded from: classes11.dex */
public final class p implements FlutterPlugin {
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.EmoticonBoardPlugin", "on attached to engine", null);
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        binding.getPlatformViewRegistry().registerViewFactory("com.tencent.xin.flutter.platformViewType.emoticonBoard", new o(binaryMessenger));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.EmoticonBoardPlugin", "on detached from engine", null);
    }
}
