package p7;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes9.dex */
public class a implements FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f325542d;

    /* renamed from: e, reason: collision with root package name */
    public c f325543e;

    /* renamed from: f, reason: collision with root package name */
    public ActivityPluginBinding f325544f;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f325544f = activityPluginBinding;
        activityPluginBinding.addActivityResultListener(this.f325543e);
        this.f325543e.f325549e = this.f325544f.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        c cVar = new c(flutterPluginBinding.getApplicationContext(), null);
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_mailer");
        this.f325542d = methodChannel;
        this.f325543e = cVar;
        methodChannel.setMethodCallHandler(cVar);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f325543e.f325549e = null;
        this.f325544f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f325542d.setMethodCallHandler(null);
        ActivityPluginBinding activityPluginBinding = this.f325544f;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(this.f325543e);
        }
        this.f325542d = null;
        this.f325543e = null;
        this.f325544f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
