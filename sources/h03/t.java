package h03;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.platform.PlatformViewRegistry;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class t implements FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public FlutterPlugin.FlutterPluginBinding f257264d;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.LiteAppMapViewPlugin", "onAttachedToActivity", null);
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding = this.f257264d;
        if (flutterPluginBinding == null) {
            m2.e("MicroMsg.LiteAppMapViewPlugin", "onAttachedToActivity flutterPluginBinding is null", null);
            return;
        }
        kotlin.jvm.internal.o.d(flutterPluginBinding);
        PlatformViewRegistry platformViewRegistry = flutterPluginBinding.getPlatformViewRegistry();
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding2 = this.f257264d;
        kotlin.jvm.internal.o.d(flutterPluginBinding2);
        BinaryMessenger binaryMessenger = flutterPluginBinding2.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        platformViewRegistry.registerViewFactory("wxa_hybrid-map-view-type", new s(binaryMessenger, new WeakReference(binding)));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.LiteAppMapViewPlugin", "onAttachedToEngine", null);
        this.f257264d = binding;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f257264d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
    }
}
