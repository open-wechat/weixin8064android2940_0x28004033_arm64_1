package ah5;

import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes9.dex */
public class a implements FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f3573d;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        this.f3573d = new MethodChannel(binaryMessenger, "dev.fluttercommunity.plus/device_info");
        this.f3573d.setMethodCallHandler(new b(applicationContext.getContentResolver(), applicationContext.getPackageManager()));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f3573d.setMethodCallHandler(null);
        this.f3573d = null;
    }
}
