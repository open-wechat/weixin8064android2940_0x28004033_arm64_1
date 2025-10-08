package eh5;

import android.app.Activity;
import android.provider.Settings;
import android.view.WindowManager;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes9.dex */
public class a implements FlutterPlugin, ActivityAware, MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f221359d;

    /* renamed from: e, reason: collision with root package name */
    public Activity f221360e;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f221360e = activityPluginBinding.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "github.com/clovisnicolas/flutter_screen");
        this.f221359d = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f221360e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f221360e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.f221359d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (this.f221360e == null) {
        }
        String str = methodCall.method;
        str.getClass();
        switch (str) {
            case "keepOn":
                if (((Boolean) methodCall.argument("on")).booleanValue()) {
                    System.out.println("Keeping screen on ");
                    this.f221360e.getWindow().addFlags(128);
                } else {
                    System.out.println("Not keeping screen on");
                    this.f221360e.getWindow().clearFlags(128);
                }
                result.success(null);
                break;
            case "isKeptOn":
                result.success(Boolean.valueOf((this.f221360e.getWindow().getAttributes().flags & 128) != 0));
                break;
            case "brightness":
                Activity activity = this.f221360e;
                float f16 = 0.0f;
                if (activity != null) {
                    float f17 = activity.getWindow().getAttributes().screenBrightness;
                    if (f17 < 0.0f) {
                        try {
                            f17 = Settings.System.getInt(this.f221360e.getContentResolver(), "screen_brightness") / 255.0f;
                        } catch (Settings.SettingNotFoundException unused) {
                            f17 = 1.0f;
                        }
                    }
                    f16 = f17;
                }
                result.success(Float.valueOf(f16));
                break;
            case "setBrightness":
                double dDoubleValue = ((Double) methodCall.argument("brightness")).doubleValue();
                WindowManager.LayoutParams attributes = this.f221360e.getWindow().getAttributes();
                attributes.screenBrightness = (float) dDoubleValue;
                this.f221360e.getWindow().setAttributes(attributes);
                result.success(null);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f221360e = activityPluginBinding.getActivity();
    }
}
