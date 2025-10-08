package dz0;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* loaded from: classes11.dex */
public final class ha implements FlutterPlugin {

    /* renamed from: g, reason: collision with root package name */
    public static final fa f217208g = new fa(null);

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f217209d;

    /* renamed from: e, reason: collision with root package name */
    public String f217210e;

    /* renamed from: f, reason: collision with root package name */
    public long f217211f;

    public final void a(Map map, boolean z16, String str, String str2, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterFoundationCrashPlugin", "reportStack: ", null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append("\n#deviceParameters=" + map.get("deviceParameters"));
        sb6.append("\n#customParameters=" + map.get("customParameters"));
        sb6.append("\n#applicationParameters=" + map.get("applicationParameters"));
        sb6.append("\n#dateTime=" + map.get("dateTime"));
        sb6.append("\n#context=" + map.get("context"));
        sb6.append("\n#library=" + map.get("library"));
        sb6.append("\n" + qq2.h.a());
        String string = sb6.toString();
        vs4.d dVar = vs4.c.f385907c;
        if (dVar != null) {
            dVar.a(string, str3, z16, str, str2);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MethodChannel methodChannel = new MethodChannel(binding.getBinaryMessenger(), "com.tencent.mm.flutter.foundation_crash");
        this.f217209d = methodChannel;
        methodChannel.setMethodCallHandler(new ga(this));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MethodChannel methodChannel = this.f217209d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }
}
