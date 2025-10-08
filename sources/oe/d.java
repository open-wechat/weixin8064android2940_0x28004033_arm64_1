package oe;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class d implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f318871d;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        o.g(flutterPluginBinding, "flutterPluginBinding");
        m2.j("MicroMsg.SkylineCrashReportPlugin", "onAttachedToEngine SkylineCrashReportPlugin CHANNEL%s", "com.tencent.skyline.crashreport");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "com.tencent.skyline.crashreport");
        this.f318871d = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        o.g(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = this.f318871d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        o.g(methodCall, "methodCall");
        o.g(result, "result");
        m2.j("MicroMsg.SkylineCrashReportPlugin", "onMethodCall method", methodCall.method);
        if (o.b(methodCall.method, "crash_report")) {
            Map map = (Map) methodCall.argument("crashInfo");
            if (map == null) {
                map = new HashMap();
            }
            Boolean bool = (Boolean) methodCall.argument("killSelf");
            boolean zBooleanValue = bool == null ? false : bool.booleanValue();
            String strValueOf = String.valueOf(map.get("deviceParameters"));
            String strValueOf2 = String.valueOf(map.get("customParameters"));
            String strValueOf3 = String.valueOf(map.get("applicationParameters"));
            String strValueOf4 = String.valueOf(map.get("dateTime"));
            String strValueOf5 = String.valueOf(map.get("context"));
            StringBuilder sb6 = new StringBuilder();
            sb6.append(map.get("error"));
            sb6.append('\n');
            sb6.append(map.get("stackTrace"));
            String crashContent = sb6.toString();
            o.g(crashContent, "crashContent");
            c.f318870a.a(new b(strValueOf, strValueOf2, strValueOf3, strValueOf4, strValueOf5, crashContent, zBooleanValue ? 1 : 0));
        }
    }
}
