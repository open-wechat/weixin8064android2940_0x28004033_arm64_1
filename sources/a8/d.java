package a8;

import android.app.Activity;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes12.dex */
public class d implements FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public FlutterPlugin.FlutterPluginBinding f1532d;

    /* renamed from: e, reason: collision with root package name */
    public c f1533e;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        c cVar = new c();
        this.f1533e = cVar;
        Activity activity = activityPluginBinding.getActivity();
        BinaryMessenger binaryMessenger = this.f1532d.getBinaryMessenger();
        cVar.f1527d = activity;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "sososdk.github.com/orientation");
        cVar.f1528e = methodChannel;
        methodChannel.setMethodCallHandler(cVar);
        EventChannel eventChannel = new EventChannel(binaryMessenger, "sososdk.github.com/orientationEvent");
        cVar.f1529f = eventChannel;
        eventChannel.setStreamHandler(new b(cVar, activity));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f1532d = flutterPluginBinding;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        c cVar = this.f1533e;
        if (cVar == null) {
            return;
        }
        cVar.f1527d = null;
        MethodChannel methodChannel = cVar.f1528e;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
            cVar.f1528e = null;
        }
        EventChannel eventChannel = cVar.f1529f;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
            cVar.f1529f = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f1532d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
