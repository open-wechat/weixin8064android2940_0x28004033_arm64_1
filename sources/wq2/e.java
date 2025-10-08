package wq2;

import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes9.dex */
public class e implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f394298d;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        m2.j("MicroMsg.Flutter.FlutterDataReportPlugin", "onAttachedToEngine FlutterDataReportPlugin CHANNEL%s", "com.tencent.mm.flutter.datareport");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "com.tencent.mm.flutter.datareport");
        this.f394298d = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.f394298d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        if (str.equals("android_idkey_report")) {
            ql3.f.INSTANCE.idkeyStat(((Integer) methodCall.argument(d4.COL_ID)).intValue(), ((Integer) methodCall.argument("key")).intValue(), ((Integer) methodCall.argument("value")).intValue(), false);
            result.success(null);
            return;
        }
        if (str.equals("android_kv_report")) {
            ql3.f.INSTANCE.kvStat(((Integer) methodCall.argument(d4.COL_ID)).intValue(), (String) methodCall.argument("value"));
            result.success(null);
        }
    }
}
